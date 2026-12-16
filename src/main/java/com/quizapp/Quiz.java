
package com.quizapp;

public class Quiz {

    private String[] questions = {
        "Which language is used for Android development?",
        "What is the capital of India?",
        "Which keyword creates a class in Java?"
    };

    private String[] answers = {
        "Java",
        "Delhi",
        "class"
    };

    public int getQuestionCount() {
        return questions.length;
    }

    public String getQuestion(int index) {
        return questions[index];
    }

    public boolean checkAnswer(int index, String answer) {
        return answers[index].equalsIgnoreCase(answer.trim());
    }

    public int calculateScore(String[] userAnswers) {
        int score = 0;

        for (int i = 0; i < answers.length; i++) {
            if (checkAnswer(i, userAnswers[i])) {
                score++;
            }
        }

        return score;
    }
}
