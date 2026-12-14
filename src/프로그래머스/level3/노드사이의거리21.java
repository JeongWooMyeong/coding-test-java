package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 노드사이의거리21 {

    static int N,M,LOG;
    static int[][] parent;
    static List<List<int[]>> edges;
    static StringBuilder sb;
    static int[] dist;
    static boolean[] visited;
    static int[] depth;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        LOG = 1;

        while((1<<LOG) <= N){
            LOG++;
        }

        edges = new ArrayList<>();
        for(int i=0;i<=N;i++) edges.add(new ArrayList<>());

        for(int i=0;i<N-1;i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            edges.get(a).add(new int[]{b,cost});
            edges.get(b).add(new int[]{a,cost});

        }

        parent = new int[LOG][N+1];
        visited = new boolean[N+1];
        dist = new int[N+1];
        depth = new int[N+1];

        dfs(1, 1, 0, 0);

        for(int k=1;k<LOG;k++){
            for(int v=1;v<=N;v++){
                parent[k][v] = parent[k-1][parent[k-1][v]];
            }
        }

        sb = new StringBuilder();

        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int lca = LCA(a,b);
            sb.append(dist[a] + dist[b] - 2 * dist[lca]).append("\n");

        }

        System.out.println(sb);
    }

    static void dfs(int v, int p, int d, int c){
        parent[0][v] = p;
        dist[v] = c;
        depth[v] = d;
        visited[v] = true;

        for(int i=0;i<edges.get(v).size();i++){
            int next = edges.get(v).get(i)[0];
            int cost = edges.get(v).get(i)[1];

            if(!visited[next]){
                dfs(next, v, d + 1, c + cost);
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
