
package com.quizapp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Quiz quiz = new Quiz();
        Scanner sc = new Scanner(System.in);

        String[] userAnswers = new String[quiz.getQuestionCount()];

        System.out.println("===== QUIZ APPLICATION =====");

        for (int i = 0; i < quiz.getQuestionCount(); i++) {
            System.out.println("\n" + quiz.getQuestion(i));
            System.out.print("Your answer: ");
            userAnswers[i] = sc.nextLine();
        }

        int score = quiz.calculateScore(userAnswers);

        System.out.println("\nYour Score: " + score +
                "/" + quiz.getQuestionCount());

        sc.close();
    }
}

