package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 인간컴퓨터상호작용6 {

    static String S;
    static int q;
    static int[][] prefix;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        S = br.readLine();
        q = Integer.parseInt(br.readLine());

        prefix = new int[S.length()+1][26];

        for(int i=1;i<=S.length();i++){
            int idx = S.charAt(i-1) - 'a';
            for(int j=0;j<26;j++){
                int beforeValue = prefix[i-1][j];

                prefix[i][j] = idx == j ? beforeValue + 1 : beforeValue;

            }
        }

        StringBuilder sb = new StringBuilder();

        for(int i=0;i<q;i++){
            st = new StringTokenizer(br.readLine());
            int idx = st.nextToken().charAt(0) - 'a';
            int l = Integer.parseInt(st.nextToken()) + 1;
            int r = Integer.parseInt(st.nextToken()) + 1;

            sb.append(prefix[r][idx] - prefix[l-1][idx]).append("\n");
        }

        System.out.println(sb);
    }

}
