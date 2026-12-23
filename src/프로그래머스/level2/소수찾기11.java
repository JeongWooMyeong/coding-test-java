package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 소수찾기11 {

    static char[] arr;
    static Set<Integer> set;
    static boolean[] visited;

    public static int solution(String numbers){
        set = new HashSet<>();
        arr = new char[numbers.length()];

        for(int i=0;i<numbers.length();i++){
            arr[i] = numbers.charAt(i);
        }

        visited = new boolean[arr.length];

        dfs("");

        return set.size();
    }

    static void dfs(String num){
        if(num.length() > arr.length) return;

        if(!num.isEmpty()) {
            if (isPrime(Integer.parseInt(num))) {
                set.add(Integer.parseInt(num));
            }
        }

        for(int i=0;i<arr.length;i++){
            if(!visited[i]){
                visited[i] = true;
                dfs(num + arr[i]);
                visited[i] = false;
            }
        }

    }

    static boolean isPrime(int number){
        if(number < 2) return false;

        for(int i=2;i<=Math.sqrt(number);i++){
            if(number % i == 0) return false;
        }

        return true;
    }

    public static void main(String[] args) throws Exception{
        String numbers = "17";
        System.out.println(solution(numbers));
    }

}
