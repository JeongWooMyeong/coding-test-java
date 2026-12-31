package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class 찾기22 {

    static String T;
    static String P;
    static int L;
    static int[] pi;
    static List<Integer> result;
    static StringBuilder sb;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        T = br.readLine();
        P = br.readLine();

        L = P.length();
        pi = new int[L];

        for(int i=1,j=0;i<L;i++){
            while(j > 0 && P.charAt(i) != P.charAt(j)){
                j = pi[j-1];
            }

            if(P.charAt(i) == P.charAt(j)){
                j++;
            }

            pi[i] = j;
        }

        result = new ArrayList<>();

        for(int i=0,j=0;i<T.length();i++){
            while(j > 0 && T.charAt(i) != P.charAt(j)){
                j = pi[j-1];
            }

            if(T.charAt(i) == P.charAt(j)){
                j++;
            }

            if(j == L){
                result.add(i - P.length() + 2);
                j = pi[j-1];
            }

        }

        sb = new StringBuilder();

        sb.append(result.size()).append("\n");

        for(int x : result){
            sb.append(x).append(" ");
        }

        System.out.println(sb);
    }

}
