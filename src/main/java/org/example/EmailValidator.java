package org.example;

public class EmailValidator {
    public void  isValid(String email){
        int emailSymbol = email.indexOf("@");
        int dotSymbol = email.lastIndexOf(".");
        if (emailSymbol > 0 && dotSymbol > emailSymbol){
            System.out.println("სწორი იმეილის ფორმატია");
        } else {
            System.out.println("არასწორი ფორმატია");
        }
    }

}


