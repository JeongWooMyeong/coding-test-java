package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class 광고5 {

    static int L;
    static String pattern;
    static int[] pi;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        L = Integer.parseInt(br.readLine());
        pattern = br.readLine();

        pi = new int[L];

        for(int i=1,j=0;i<L;i++){
            while(j > 0 && pattern.charAt(i) != pattern.charAt(j)){
                j = pi[j-1];
            }

            System.out.println("i=" + i + ", j=" + j);

            if(pattern.charAt(i) == pattern.charAt(j)){
                j++;
            }

            pi[i] = j;

            System.out.println("pi" + i + "=" + pi[i]);
        }

        System.out.println(L - pi[L-1]);

    }

}
