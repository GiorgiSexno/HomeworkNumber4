package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestDataFromFile {
    String fileName = "names.txt";
    public void printNames(){
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))){
            String line;
            while ((line = br.readLine()) != null){
                line= line.trim();
                if(!line.isEmpty() && startsWith(line)){
                    System.out.println(line);
                }
            }
        } catch (IOException e){
            System.out.println("Error Message " + e.getMessage());
        }

    }
    public Boolean startsWith(String name) {
        char ch = name.charAt(0);
        return ch == 'ა' || ch == 'ე' || ch == 'ი' || ch == 'ო' || ch == 'უ';

    }

}
