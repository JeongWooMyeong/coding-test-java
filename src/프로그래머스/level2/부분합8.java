package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 부분합8 {

    static int N,S;
    static int[] prefix;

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

        int answer = Integer.MAX_VALUE;

        for(int i=1;i<=N;i++){
            int left = i;
            int right = N;

            int target = prefix[i-1] + S;

            while (left <= right) {

                int mid = (left + right) / 2;

                if(prefix[mid] >= target){
                    answer = Math.min(answer, mid - i + 1);
                    right = mid - 1;
                }else{
                    left = mid + 1;
                }

            }

        }

        System.out.println(answer == Integer.MAX_VALUE ? 0 : answer);

    }

}
