package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class LCA16 {

    static int N,M,LOG;
    static List<List<Integer>> edges;
    static boolean[] visited;
    static int[] depth;
    static int[][] parent;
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

        LOG = 1;
        while((1<<LOG) < N){
            LOG++;
        }

        parent = new int[LOG][N+1];
        visited = new boolean[N+1];
        depth = new int[N+1];
        sb = new StringBuilder();

        dfs(1,1,0);

        for(int k=1;k<LOG;k++){
            for(int v=1;v<=N;v++){
                parent[k][v] = parent[k-1][parent[k-1][v]];
            }
        }

        M = Integer.parseInt(br.readLine());

        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int lca = LCA(a,b);

            sb.append(lca).append("\n");
        }


        System.out.println(sb);
    }

    static void dfs(int v, int p, int d){
        parent[0][v] = p;
        depth[v] = d;
        visited[v] = true;

        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{v, d});

        while(!stack.isEmpty()){
            int[] cur = stack.pop();
            int now = cur[0];
            int dep = cur[1];

            for(int i=0;i<edges.get(now).size();i++){
                int next = edges.get(now).get(i);

                if(!visited[next]){
                    visited[next] = true;
                    parent[0][next] = now;
                    depth[next] = dep+1;
                    stack.push(new int[]{next, dep+1});
                }

            }

        }

    }

    static int LCA(int u, int v){
        if(depth[u] < depth[v]){
            int temp = v;
            v = u;
            u = temp;
        }

        for(int k=LOG-1;k>=0;k--){
            if(depth[u] - (1<<k) >= depth[v]){
                u = parent[k][u];
            }
        }

        if(u == v) return u;

        for(int k=LOG-1;k>=0;k--){
            if(parent[k][u] != parent[k][v]){
                u = parent[k][u];
                v = parent[k][v];
            }
        }

        return parent[0][u];
    }

}
