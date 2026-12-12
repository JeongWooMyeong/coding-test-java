package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 야근지수5 {

    public static long solution(int n, int[] works){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        for(int w : works){
            pq.offer(w);
        }

        if(pq.peek() == 0) return 0;

        while(n > 0){
            int s = pq.poll();

            if(s == 0){
                break;
            }

            pq.offer(s-1);
            n--;
        }

        long answer = 0;

        for(int s : pq){

            answer += (long) s * s;
        }

        return answer;
    }

    public static void main(String[] args) throws Exception{
        int[] works = {1,1};
        int n = 3;
        System.out.println(solution(n,works));
    }

}
