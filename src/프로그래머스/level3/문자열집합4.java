package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 문자열집합4 {

    static int N,M;
    static int answer;
    static List<String> list;

    public static void main(String[] args) throws Exception{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        answer = 0;

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        list = new ArrayList<>();

        for(int i=0;i<N;i++){
            list.add(br.readLine());
        }

        Collections.sort(list);

        for(int i=0;i<M;i++){
            String value = br.readLine();
            if(check(value, list)){
               answer++;
            }
        }

        System.out.println(answer);
    }

    static boolean check(String target, List<String> list){
        int left = 0;
        int right = list.size()-1;

        while(left <= right){
            int mid = (left + right) / 2;

            if(list.get(mid).equals(target)){
                return true;
            }

            if(list.get(mid).compareTo(target) < 0){
                left = mid + 1;
            }else{
                right = mid - 1;
            }

        }

        return false;
    }

}
