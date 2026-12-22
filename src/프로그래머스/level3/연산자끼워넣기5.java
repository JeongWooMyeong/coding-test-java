package 프로그래머스.level3;


import java.util.*;
import java.io.*;

public class 연산자끼워넣기5 {

    static int N;
    static int[] arr;
    static int maxValue;
    static int minValue;
    static int sum,sub,multiply,divide;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        arr = new int[N];

        st = new StringTokenizer(br.readLine());
        for(int i=0;i<N;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        sum = Integer.parseInt(st.nextToken());
        sub = Integer.parseInt(st.nextToken());
        multiply = Integer.parseInt(st.nextToken());
        divide = Integer.parseInt(st.nextToken());

        maxValue = Integer.MIN_VALUE;
        minValue = Integer.MAX_VALUE;

        dfs(1,arr[0],sum,sub,multiply,divide);

        StringBuilder sb = new StringBuilder();
        sb.append(maxValue).append("\n");
        sb.append(minValue);

        System.out.println(sb);
    }

    static void dfs(int idx, int result, int sum, int sub, int multiply, int divide){
        if(idx == N){
            maxValue = Math.max(maxValue, result);
            minValue = Math.min(minValue, result);
            return;
        }

        if(sum > 0) dfs(idx+1, result + arr[idx], sum-1, sub, multiply, divide);
        if(sub > 0) dfs(idx+1, result-arr[idx], sum, sub-1, multiply, divide);
        if(multiply > 0) dfs(idx+1, result*arr[idx], sum, sub, multiply-1, divide);
        if(divide > 0) dfs(idx+1, result / arr[idx], sum, sub, multiply, divide-1);
    }

}
