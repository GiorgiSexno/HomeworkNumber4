package org.example;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SchoolSchedule {
    Map<String, List<String>> schedule = new HashMap<>();
    public SchoolSchedule() {
        schedule.put("ორშაბათი", Arrays.asList("მათემატიკა", "ფიზიკა", "ქიმია", "ბიოლოგია"));
        schedule.put("სამშაბათი", Arrays.asList("ისტორია", "ქართული", "ინგლისური", "ბიოლოგია"));
        schedule.put("ოთხშაბათი", Arrays.asList("მათემატიკა", "რუსული", "ქიმია", "სპორტი"));
        schedule.put("ხუთშაბათი", Arrays.asList("გეოგრაფია", "ისტორია", "სპორტი", "გეოგრაფია"));
        schedule.put("პარასკევი", Arrays.asList("ინგლისური", "ქართული", "ინგლისური", "სპორტი"));
    }

    public void printScheduleForDay(String day) {
        List<String> subjects = schedule.get(day);
        System.out.println(day + " დღის საგნები: " + (subjects != null ? subjects : "განრიგი არ არსებობს"));
    }

}


