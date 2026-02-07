package org.example;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //პირველი
        SchoolSchedule schoolSchedule = new SchoolSchedule();
        schoolSchedule.printScheduleForDay("ოთხშაბათი");
        schoolSchedule.printScheduleForDay("პარასკევი");
        //მეორე
        GeorgianNameGenerator georgianNameGenerator = new GeorgianNameGenerator();
        georgianNameGenerator.getRandomName();
        //მესამე
        List<Integer> grades = Arrays.asList(56,88,90,100,97);
        GradeState gradeState = new GradeState(grades);
        gradeState.printState();
        //მეოთხე
        EmailValidator email = new EmailValidator();
        email.isValid("giorgi@gmail.com");
        email.isValid("giorgi.gmail@com");

        //მეხუთე
        RemoveNonGeorgianChars remove = new RemoveNonGeorgianChars();
        System.out.println(remove.removeNonGeorgianChars("gიორგი seხნიაშvილი"));
        //მეექვსე

        TestDataFromFile testDataFromFile = new TestDataFromFile();
        testDataFromFile.printNames();
        //მეშვიდე
        StudentSorter studentSorter = new StudentSorter();
        studentSorter.sortAndPrint();
    }
}
