package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 야근지수4 {

    public static long solution(int n, int[] works){

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        long total = 0;

        for(int w : works){
            total += w;
            pq.offer(w);
        }

        //전체작업량이 남은 시간보다 작거나 같으면
        if(total <= n) return 0;

        while(n > 0){
            int w = pq.poll();

            if(w - 1 < 0){
                w = 0;
            }else{
                w -= 1;
            }

            pq.offer(w);
            n--;
        }

        long answer = 0;
        for(int x : pq){
            answer += (long) x * x;
        }

        return answer;
    }

    public static void main(String[] args) throws Exception{
        int[] works = {4,3,3};
        int n = 4;

        System.out.println(solution(n, works));
    }

}
