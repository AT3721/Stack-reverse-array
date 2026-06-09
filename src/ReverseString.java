package src;

import java.util.Stack;

public class ReverseString {
    public static void main(String[] args) {
        String input = "one two three four five six";
        System.out.println("Original string: " + input);

        Stack<String> wStack = new Stack<>();

        String[] mWords = input.split("\\s+");

        for (String w : mWords) {
            wStack.push(w);
        }

        StringBuilder output = new StringBuilder();

        while (!wStack.isEmpty()) {
            String mWord = wStack.pop();
            output.append(mWord).append(" ");
        }
        System.out.println("Reversed String: " + output.toString().trim());
    }
}
