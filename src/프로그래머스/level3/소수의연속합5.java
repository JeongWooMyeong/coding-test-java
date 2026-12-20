package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 소수의연속합5 {

    static int N;
    static boolean[] prime;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        prime = new boolean[N+1];

        Arrays.fill(prime, true);
        prime[0] = false;
        if(N >= 1) prime[1] = false;


        for(int i=2;i*i<=N;i++){
            if(!prime[i]) continue;

            for(int j=i*i;j<=N;j += i){
                prime[j] = false;
            }
        }

        List<Integer> primeList = new ArrayList<>();

        for(int i=2;i<=N;i++){
            if(prime[i]){
                primeList.add(i);
            }
        }

        int left = 0;
        int right = 0;
        int answer = 0;
        int sum = 0;

        while(true){

            if(sum >= N){
                if(sum == N) answer++;
                sum -= primeList.get(left++);
            }else{
                if(primeList.size() == right) break;
                sum += primeList.get(right++);
            }

        }

        System.out.println(answer);

    }

}
