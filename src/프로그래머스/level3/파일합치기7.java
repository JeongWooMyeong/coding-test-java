package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 파일합치기7 {

    static int T;
    static int N;
    static long[] file;
    static long[] prefix;
    static long[][] dp;
    static StringBuilder sb;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        T = Integer.parseInt(br.readLine());
        sb = new StringBuilder();

        while(T-- > 0){
            N = Integer.parseInt(br.readLine());

            file = new long[N+1];
            dp = new long[N+1][N+1];
            prefix = new long[N+1];

            st = new StringTokenizer(br.readLine());
            for(int i=1;i<=N;i++){
                file[i] = Integer.parseInt(st.nextToken());
            }

            for(int i=1;i<=N;i++){
                prefix[i] = prefix[i-1] + file[i];
            }

            for(int i=1;i<=N;i++){
                dp[i][i] = 0;
            }

            for(int len=2;len<=N;len++){
                for(int i=1;i+len-1<=N;i++){
                    int j = i + len - 1;
                    dp[i][j] = Integer.MAX_VALUE;

                    long sum = prefix[j] - prefix[i-1];

                    for(int k=i;k<j;k++){
                        long cost = dp[i][k] + dp[k+1][j] + sum;
                        dp[i][j] = Math.min(dp[i][j], cost);
                    }

                }
            }

            sb.append(dp[1][N]).append("\n");

        }

        System.out.println(sb);
    }
    
}
