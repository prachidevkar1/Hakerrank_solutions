#1

import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        String B = sc.next();

        // 1. Sum of lengths
        int sum = A.length() + B.length();
        System.out.println(sum);

        // 2. Lexicographical comparison
        if (A.compareTo(B) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        // 3. Capitalize first letter of each string
        String capA = A.substring(0,1).toUpperCase() + A.substring(1);
        String capB = B.substring(0,1).toUpperCase() + B.substring(1);

        System.out.println(capA + " " + capB);
    }
}

#2 A string (sequence of letters).
Two numbers (start index and end index).
You need to print the substring from the string starting at start index and stopping at end - 1 (because Java’s substring method excludes the end).
    import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String S = in.next();
        int start = in.nextInt();
        int end = in.nextInt();
        
        // Print the substring from start (inclusive) to end (exclusive)
        System.out.println(S.substring(start, end));
    }
}



