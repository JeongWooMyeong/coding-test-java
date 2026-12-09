package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 부대복귀8 {

    static List<List<Integer>> edges;
    static int[] d;
    static boolean[] visited;
    static int INF = (int) 1e9;

    public static int[] solution(int n, int[][] roads, int[] sources, int destination){
        edges = new ArrayList<>();
        for(int i=0;i<=n;i++) edges.add(new ArrayList<>());

        for(int[] r : roads){
            int a = r[0];
            int b = r[1];

            edges.get(a).add(b);
            edges.get(b).add(a);
        }

        d = new int[n+1];
        visited = new boolean[n+1];

        Arrays.fill(d, INF);

        bfs(destination);

        StringBuilder sb = new StringBuilder();
        int[] answer = new int[sources.length];

        int idx = 0;
        for(int s : sources){

            if(d[s] >= INF){
                answer[idx] = -1;
            }else{

                answer[idx] = d[s];
            }
            idx++;
        }

        return answer;
    }

    static void bfs(int start){
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{start,0});
        d[start] = 0;
        visited[start] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int now = cur[0];
            int count = cur[1];

            if(d[now] < count) continue;

            for(int i=0;i<edges.get(now).size();i++){
                int next = edges.get(now).get(i);
                int newCost = count + 1;

                if(!visited[next] && d[next] > newCost){
                    visited[next] = true;
                    d[next] = newCost;
                    q.offer(new int[]{next,newCost});
                }

            }

        }
    }

    public static void main(String[] args) throws Exception{
        int n = 3;
        int[][] roads = {{1,2},{2,3}};
        int[] sources = {2,3};
        int destination = 1;

        System.out.println(Arrays.toString(solution(n, roads, sources, destination)));
    }

}
