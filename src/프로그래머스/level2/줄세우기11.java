package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 줄세우기11 {

    static int n;
    static int[] dp;
    static int max;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(br.readLine());

        dp = new int[n+1];
        max = Integer.MIN_VALUE;

        st = new StringTokenizer(br.readLine());
        for(int i=0;i<n;i++){
            int idx = st.nextToken().charAt(0) - '0';

            dp[idx] = dp[idx-1] + 1;
            max = Math.max(max, dp[idx]);

        }

        System.out.println(n - max);
    }

}
