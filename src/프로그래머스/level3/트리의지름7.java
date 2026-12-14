package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 트리의지름7 {

    static int n;
    static List<List<int[]>> edges;
    static int maxDist;
    static int maxNode;
    static boolean[] visited;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(br.readLine());
        edges = new ArrayList<>();
        for(int i=0;i<=n;i++) edges.add(new ArrayList<>());

        for(int i=0;i<n-1;i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            edges.get(a).add(new int[]{b,cost});
            edges.get(b).add(new int[]{a,cost});
        }

        maxNode = Integer.MIN_VALUE;
        maxDist = 0;
        visited = new boolean[n+1];

        dfs(1, 0);

        maxDist = 0;
        visited = new boolean[n+1];

        dfs(maxNode, 0);

        System.out.println(maxDist);
    }

    static void dfs(int node, int dist){

        visited[node] = true;

        if(maxDist < dist){
            maxDist = dist;
            maxNode = node;
        }

        for(int i=0;i<edges.get(node).size();i++){
            int next = edges.get(node).get(i)[0];
            int cost = edges.get(node).get(i)[1];

            if(!visited[next]) {
                dfs(next, dist + cost);
            }
        }
    }

}
