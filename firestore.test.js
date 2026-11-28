const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_student_1";
const BOB_UID = "bob_student_2";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validUserProgress(uid, createdAt, updatedAt) {
  return {
    userId: uid,
    displayName: "Elif Yilmaz",
    totalXp: 0,
    streakDays: 0,
    dailyXp: 0,
    dailyGoalXp: 50,
    hearts: 5,
    lastPracticeDate: "",
    completedLessons: [],
    masteredWordIds: [],
    favoriteWordIds: [],
    createdAt,
    updatedAt,
  };
}

function validCustomWord(uid, createdAt, updatedAt) {
  return {
    userId: uid,
    german: "Schmetterling",
    article: "der",
    turkish: "Kelebek",
    turkishPronunciation: "dea Şme-ta-ling",
    exampleGerman: "Der Schmetterling ist bunt.",
    unitNumber: 1,
    mastered: false,
    createdAt,
    updatedAt,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write profiles or custom words", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validUserProgress(ALICE_UID, now, now))
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .get()
  );
});

test("Owner can create, read, and partially update UserProgress with Kotlin-aligned payloads", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Create initial profile
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validUserProgress(ALICE_UID, created, created))
  );

  // Read own profile
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Complete lesson partial update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      totalXp: 25,
      streakDays: 1,
      dailyXp: 25,
      hearts: 5,
      lastPracticeDate: "2026-11-27",
      completedLessons: ["u1_l1"],
      masteredWordIds: ["u1_hallo", "u1_guten_morgen"],
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Toggle favorite word partial update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      favoriteWordIds: ["u1_hallo"],
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Update daily goal & display name
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyGoalXp: 100,
      displayName: "Elif A1",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Refill hearts
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      hearts: 5,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Listing /users root collection is always denied
  await assertFails(aliceDb.collection("users").get());
});

test("UserProgress rejects shadow updates, immutable mutation, future timestamps, and out-of-bounds values", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .set(validUserProgress(ALICE_UID, created, created))
  );

  // Shadow update with ghost field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      hearts: 5,
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Immutable createdAt change
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      hearts: 5,
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Out-of-bounds hearts (> 5)
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      hearts: 99,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      hearts: 5,
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Owner can CRUD custom_words subcollection; cross-user access and invalid payloads are denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Empty subcollection list succeeds for owner
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("custom_words").get()
  );

  // Create custom word (NO @DocumentId `id` field)
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_1")
      .set(validCustomWord(ALICE_UID, created, created))
  );

  // Reject create with redundant `id` field
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_bad_id")
      .set({
        ...validCustomWord(ALICE_UID, created, created),
        id: "cw_bad_id",
      })
  );

  // Reject invalid article enum
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_bad_art")
      .set({
        ...validCustomWord(ALICE_UID, created, created),
        article: "den",
      })
  );

  // Toggle mastered
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_1")
      .update({
        mastered: true,
        updatedAt: new Date(Date.now() - 1000),
      })
  );

  // Cross-user read/list/update/delete denied
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("custom_words").get()
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_1")
      .get()
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_1")
      .update({ mastered: false, updatedAt: new Date(Date.now() - 1000) })
  );
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_1")
      .delete()
  );

  // Owner can delete own custom word
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_words")
      .doc("cw_1")
      .delete()
  );
});
