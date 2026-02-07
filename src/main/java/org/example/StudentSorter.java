package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StudentSorter {
    public void sortAndPrint(){
        List<Student> students = new ArrayList<>(Arrays.asList(
                new Student("გიორგი", 85),
                new Student("საბა", 92),
                new Student("მარიამი", 78),
                new Student("მაგდა", 95)
        ));

        sortStudents(students);
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void sortStudents(List<Student> students) {
        students.sort(Comparator.comparing(Student::getScore).reversed());
    }
}
