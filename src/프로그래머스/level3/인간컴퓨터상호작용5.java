package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 인간컴퓨터상호작용5 {

    static int[][] prefix;
    static String s;
    static int q;
    static StringBuilder sb;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        s = br.readLine();
        prefix = new int[s.length() + 1][26];

        for(int i=1;i<=s.length();i++){
           int idx = s.charAt(i-1) - 'a';
           for(int j=0;j<26;j++){
               int beforeValue = prefix[i-1][j];
               prefix[i][j] = idx == j ? beforeValue + 1 : beforeValue;
           }
        }

        q = Integer.parseInt(br.readLine());
        sb = new StringBuilder();

        for(int i=0;i<q;i++){
            st = new StringTokenizer(br.readLine());
            int idx = st.nextToken().charAt(0) - 'a';
            int start = Integer.parseInt(st.nextToken()) + 1;
            int end = Integer.parseInt(st.nextToken()) + 1;

            sb.append(prefix[end][idx] - prefix[start-1][idx]).append("\n");
        }

        System.out.println(sb);
    }

}
