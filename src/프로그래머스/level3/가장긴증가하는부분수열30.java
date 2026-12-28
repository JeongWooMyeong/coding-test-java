package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 가장긴증가하는부분수열30 {

    static int N;
    static int[] arr;
    static int[] index;
    static int[] prev;
    static int[] tail;
    static List<Integer> result;
    static StringBuilder sb;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        arr = new int[N];
        index = new int[N];
        prev = new int[N];
        tail = new int[N];

        Arrays.fill(prev, -1);

        st = new StringTokenizer(br.readLine());
        for(int i=0;i<N;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        //tail의 size
        int size = 0;

        for(int i=0;i<N;i++){
            int target = arr[i];

            int left = 0;
            int right = size;

            while(left < right){
                int mid = (left + right) / 2;

                if(tail[mid] < target){
                    left = mid + 1;
                }else{
                    right = mid;
                }

            }

            tail[left] = target;

            if(left > 0) prev[i] = index[left - 1];

            index[left] = i;

            if(left == size){
                size++;
            }

        }

        result = new ArrayList<>();
        int cur = index[size-1];

        while(cur != -1){
            result.add(arr[cur]);
            cur = prev[cur];
        }

        Collections.reverse(result);

        sb = new StringBuilder();

        sb.append(result.size()).append("\n");

        for(int x : result){
            sb.append(x).append(" ");
        }

        System.out.println(sb);
    }

}
