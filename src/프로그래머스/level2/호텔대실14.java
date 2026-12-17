package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 호텔대실14 {

    static int n;
    static int[] prefix;

    public static int solution(String[][] book_time){
        n = 0;

        for(String[] book : book_time){
            n = Math.max(n, toMin(book[1]) + 10);
        }

        prefix = new int[n+1];


        for(String[] book : book_time){
            int start_time = toMin(book[0]);
            int end_time = toMin(book[1]) + 10;

            prefix[start_time] += 1;
            prefix[end_time] -= 1;
        }

        for(int i=1;i<=n;i++){
            prefix[i] += prefix[i-1];
        }

        int answer = 0;

        for(int i=1;i<=n;i++){
            answer = Math.max(answer, prefix[i]);
        }

        return answer;
    }

    static int toMin(String time){
        String[] arr = time.split(":");
        int H = Integer.parseInt(arr[0]) * 60;
        int M = Integer.parseInt(arr[1]);

        return H + M;
    }

    public static void main(String[] args) throws Exception{
        String[][] book_time = {{"15:00","17:00"},{"16:40","18:20"},{"14:20","15:20"},{"14:10","19:20"},{"18:20","21:20"}};

        System.out.println(solution(book_time));
    }

}
