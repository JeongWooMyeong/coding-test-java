package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class LCA15 {

    static int N,M;
    static List<List<Integer>> edges;
    static int[] parent;
    static int[] depth;
    static boolean[] visited;
    static StringBuilder sb;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        edges = new ArrayList<>();

        for(int i=0;i<=N;i++) edges.add(new ArrayList<>());

        for(int i=0;i<N-1;i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            edges.get(a).add(b);
            edges.get(b).add(a);
        }

        parent = new int[N+1];
        depth = new int[N+1];
        visited = new boolean[N+1];

        dfs(1,1,0);

        M = Integer.parseInt(br.readLine());
        sb = new StringBuilder();

        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int lca = LCA(a, b);

            sb.append(lca).append("\n");
        }

        System.out.println(sb);

    }

    static void dfs(int v, int p, int d){
        parent[v] = p;
        visited[v] = true;
        depth[v] = d;

        for(int i=0;i<edges.get(v).size();i++){
            int next = edges.get(v).get(i);

            if(!visited[next]){
                dfs(next,v,d+1);
            }

        }

    }

    static int LCA(int u, int v){
        while(depth[u] > depth[v]){
            u = parent[u];
        }

        while(depth[v] > depth[u]){
            v = parent[v];
        }

        while(u != v){
            u = parent[u];
            v = parent[v];
        }

        return u;
    }

}
