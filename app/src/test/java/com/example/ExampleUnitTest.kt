package com.example

import com.example.data.CurriculumRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun curriculum_units_and_exercises_are_valid() {
    assertEquals(8, CurriculumRepository.units.size)
    assertFalse(CurriculumRepository.allLessons.isEmpty())
    assertFalse(CurriculumRepository.allWords.isEmpty())
    assertEquals(9, CurriculumRepository.pronunciationRules.size)

    CurriculumRepository.allLessons.forEach { lesson ->
      lesson.wordIds.forEach { wordId ->
        assertNotNull("Missing word $wordId in lesson ${lesson.id}", CurriculumRepository.wordsById[wordId])
      }
      val exercises = CurriculumRepository.generateExercisesForLesson(lesson)
      assertTrue("Lesson ${lesson.id} generated no exercises", exercises.isNotEmpty())
    }
  }
}
