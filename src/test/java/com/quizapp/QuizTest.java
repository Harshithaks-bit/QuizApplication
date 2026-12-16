package com.quizapp;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class QuizTest {

    Quiz quiz = new Quiz();

    @Test
    public void testQuestionCount() {
        assertEquals(3, quiz.getQuestionCount());
    }

    @Test
    public void testCorrectAnswer() {
        assertTrue(quiz.checkAnswer(0, "Java"));
    }

    @Test
    public void testWrongAnswer() {
        assertFalse(quiz.checkAnswer(0, "Python"));
    }

    @Test
    public void testScoreCalculation() {
        String[] answers = {"Java", "Delhi", "class"};
        assertEquals(3, quiz.calculateScore(answers));
    }

    @Test
    public void testPartialScore() {
        String[] answers = {"Java", "Mumbai", "class"};
        assertEquals(2, quiz.calculateScore(answers));
    }
}