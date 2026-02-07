package org.example;

public class RemoveNonGeorgianChars {
    public String removeNonGeorgianChars(String input) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if ((ch >= 'ა' && ch <= 'ჰ') || ch == ' ') {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
