package src;

import java.util.Arrays;
import java.util.Stack;

public class ReverseArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        System.out.println("Original array: " + Arrays.toString(a));

        Stack<Integer> stack = new Stack<>();

        for (int i : a) {
            stack.push(i);
        }

        for (int i = 0; i < a.length; i++) {
            a[i] = stack.pop();
        }

        System.out.println("Reversed array: " + Arrays.toString(a));
    }
}