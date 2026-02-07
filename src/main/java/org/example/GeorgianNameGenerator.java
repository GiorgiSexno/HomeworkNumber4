package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class GeorgianNameGenerator {
    List<String>  names = Arrays.asList("ლევანი", "გიორგი", "ლელა", "თეონა", "საბა");
    List<String> surNames = Arrays.asList("ქერდიკაშვილი", "სეხნიაშვილი", "გაბელაია","ოთარაშვილი", "მახარაძე");
    Random random = new Random();
    public void getRandomName(){
        String name = names.get(random.nextInt(names.size()));
        String surname = surNames.get(random.nextInt(surNames.size()));
        System.out.println(name + " " + surname);
    }
}
