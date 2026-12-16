package 프로그래머스.level2;

import java.util.*;
import java.io.*;

/*
이걸로 못품
투포인터 or 이분탐색으로 풀어야함
 */

public class 부분합6 {

    static int N,S;
    static int[] prefix;
    static int answer;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());

        prefix = new int[N+1];

        st = new StringTokenizer(br.readLine());
        for(int i=1;i<=N;i++){
            prefix[i] = prefix[i-1] + Integer.parseInt(st.nextToken());
        }

        answer= Integer.MAX_VALUE;

        for(int i=1;i<=N;i++){
            for(int j=1;j<=N;j++){
                if(prefix[j] - prefix[i-1] >= S){
                    answer = Math.min(answer, j - i + 1);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        if(answer == Integer.MAX_VALUE){
            sb.append(0).append("\n");
        }else{
            sb.append(answer);
        }

        System.out.println(answer);
    }

}
