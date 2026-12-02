// Problem: FIVECOIN
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/START263D/problems/FIVECOIN
// Solved on: 2026-12-02T14:52:06.310Z

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
            int x = sc.nextInt();

            if (x < 5) {
                System.out.println(x);
            }
            else {
                int a = x - 5;
                System.out.println(a + 1);
            }
    }
}
