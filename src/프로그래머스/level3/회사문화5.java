package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 회사문화5 {

    static int n,m;
    static List<List<Integer>> edges;
    static int[] dp;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
    
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        edges = new ArrayList<>();
        for(int i=0;i<=n;i++) edges.add(new ArrayList<>());

        st = new StringTokenizer(br.readLine());
        for(int i=1;i<=n;i++){
            int parent = Integer.parseInt(st.nextToken());
            if(parent == -1) continue;

            edges.get(parent).add(i);

        }

        dp = new int[n+1];

        for(int i=0;i<m;i++){
            st = new StringTokenizer(br.readLine());
            int num = Integer.parseInt(st.nextToken());
            int value = Integer.parseInt(st.nextToken());

            dp[num] += value;
        }

        dfs(1);

        StringBuilder sb = new StringBuilder();

        for(int i=1;i<=n;i++){
            sb.append(dp[i]).append(" ");
        }

        System.out.println(sb);
    }

    static void dfs(int node){
        for(int i=0;i<edges.get(node).size();i++){
            int next = edges.get(node).get(i);
            dp[next] += dp[node];
            dfs(next);
        }
    }

}
