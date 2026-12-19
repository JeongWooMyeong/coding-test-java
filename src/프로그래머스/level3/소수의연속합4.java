package 프로그래머스.level3;

import java.util.*;
import java.io.*;

/*

에라토스테네스의 체
1. 모든 숫자를 소수라고 가정한다.
2. 2부터 시작한다.
3. 해당 숫자의 배수를 제거한다.
4. 제거되지 않은 숫자는 소수다.

 */

public class 소수의연속합4 {

    static int N;
    static boolean[] prime;
    static int answer;
    static List<Integer> primeList;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        prime = new boolean[N+1];

        Arrays.fill(prime, true);

        prime[0] = false;

        if(N >= 1) prime[1] = false;

        //for(int i=2;i*i<=N;i++){
        /*for(int i=2;i<=N;i++){
            if(!prime[i]) continue;

            for(long j= (long) i*i;j<=N;j += i){
                prime[(int)j] = false;
            }

        }*/

        for(int i=2;i*i<=N;i++){
            if(!prime[i]) continue;

            for(int j= i*i;j<=N;j += i){
                prime[j] = false;
            }

        }

        primeList = new ArrayList<>();

        for(int i=2;i<=N;i++){
            if(prime[i]){
                primeList.add(i);
            }
        }

        int left = 0;
        int right = 0;
        answer = 0;
        int sum = 0;

        while(true){
            if(sum >= N){
                if(sum == N) answer++;

                sum -= primeList.get(left++);

            }else{
                if(right == primeList.size()) break;

                sum += primeList.get(right++);
            }
        }

        System.out.println(answer);

    }

}
