package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 파티8 {

    static int N,M,X;
    static List<List<Edge>> edges;
    static List<List<Edge>> reversedEdges;
    static class Edge implements Comparable<Edge>{
        int to;
        int cost;

        public Edge(int to, int cost){
            this.to = to;
            this.cost = cost;
        }

        public int compareTo(Edge other){
            return Integer.compare(this.cost, other.cost);
        }

    }
    static int INF = (int) 1e9;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        edges = new ArrayList<>();
        reversedEdges = new ArrayList<>();

        for(int i=0;i<=N;i++){
            edges.add(new ArrayList<>());
            reversedEdges.add(new ArrayList<>());
        }

        for(int i=0;i<M;i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            edges.get(a).add(new Edge(b,cost));
            reversedEdges.get(b).add(new Edge(a,cost));
        }

        int[] d1 = dijkstra(X, edges);
        int[] d2 = dijkstra(X, reversedEdges);

        int answer = Integer.MIN_VALUE;

        for(int i=1;i<=N;i++){
            answer = Math.max(answer, d1[i] + d2[i]);
        }

        System.out.println(answer);
    }

    static int[] dijkstra(int start, List<List<Edge>> edges){
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.offer(new Edge(start, 0));
        int[] d = new int[N+1];
        Arrays.fill(d, INF);
        d[start] = 0;

        while(!pq.isEmpty()){
            Edge cur = pq.poll();
            int now = cur.to;
            int dist = cur.cost;

            if(d[now] < dist) continue;

            for(Edge e : edges.get(now)){
                int next = e.to;
                int cost = d[now] + e.cost;

                if(d[next] > cost){
                    d[next] = cost;
                    pq.offer(new Edge(next, cost));
                }

            }
        }

        return d;
    }

}
