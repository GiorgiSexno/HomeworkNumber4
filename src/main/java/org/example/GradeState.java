package org.example;

import java.util.List;

public class GradeState {
    List<Integer> grades;
    public GradeState(List<Integer> grades){
        this.grades = grades;
    }

    public void printState(){
        int max = grades.get(0);
        int min = grades.get(0);
        int sum = 0;
        for (int grade : grades){
            if (grade > max){
            max = grade;

            }
            if (grade < min){
                min = grade;
            }
            sum +=grade;
        }
        double average = (double) sum / grades.size();
        System.out.println("მაქსიმალური ქულა: " + max);
        System.out.println("მინიმალური ქულა: " + min);
        System.out.println("საშუალო ქულა: " + average);
    }

}
