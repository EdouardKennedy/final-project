package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.Random;

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    @Getter private ArrayList<Integer> scores;
    private static int nextId = 1;

    /**
     * Returns the average score of the assignment
     * @return The average score of the assignment
     */
    public double calcAssignmentAvg() {
        double average = 0;

        for (int score : scores) {
            average += score;
        }

        return average / scores.size();
    }

    /**
     * Adds a random score in scores
     */
    public void generateRandomScore() {
        Random random = new Random();
        scores.add(switch (random.nextInt(0, 11)) {
            case 0 -> random.nextInt(0, 60);
            case 1, 2 -> random.nextInt(60, 70);
            case 3, 4 -> random.nextInt(70, 90);
            case 5, 6, 7, 8 -> random.nextInt(80, 90);
            case 9, 10 -> random.nextInt(90, 101);
            default -> 0;
        });
    }
}
