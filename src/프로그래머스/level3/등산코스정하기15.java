package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 등산코스정하기15 {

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
    static List<List<Edge>> edges;
    static int[] d;
    static int[] answer;
    static int INF = (int) 1e9;
    static Set<Integer> gSet;
    static Set<Integer> sSet;

    public static int[] solution(int n, int[][] paths, int[] gates, int[] summits){
        edges = new ArrayList<>();

        gSet = new HashSet<>();
        sSet = new HashSet<>();

        for(int x : gates){
            gSet.add(x);
        }

        for(int x : summits){
            sSet.add(x);
        }

        for(int i=0;i<=n;i++){
            edges.add(new ArrayList<>());
        }

        for(int[] p : paths){
            int a = p[0];
            int b = p[1];
            int cost = p[2];

            edges.get(a).add(new Edge(b,cost));
            edges.get(b).add(new Edge(a,cost));

        }

        d = new int[n+1];
        Arrays.fill(d, INF);

        dijkstra();

        answer = new int[]{0, INF};

        Arrays.sort(summits);

        for(int s : summits){
            if(d[s] < answer[1]){
                answer[0] = s;
                answer[1] = d[s];
            }
        }

        return answer;
    }

    static void dijkstra(){
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        for(int x : gSet){
            pq.offer(new Edge(x, 0));
            d[x] = 0;
        }

        while(!pq.isEmpty()){
            Edge cur = pq.poll();
            int now = cur.to;
            int dist = cur.cost;

            if(d[now] < dist) continue;
            if(sSet.contains(now)) continue;

            for(int i=0;i<edges.get(now).size();i++){
                int next = edges.get(now).get(i).to;
                int cost = edges.get(now).get(i).cost;

                //gate는 문제에서 등산의 출발점이므로 거치면 안됌
                if(gSet.contains(next)) continue;

                int maxIntensity = Math.max(d[now], cost);

                if(d[next] > maxIntensity){
                    d[next] = maxIntensity;
                    pq.offer(new Edge(next, maxIntensity));
                }

            }

        }

    }

    public static void main(String[] args) throws Exception{
        int n = 6;
        int[][] paths = {{1,2,3},{2,3,5},{2,4,2},{2,5,4},{3,4,4},{4,5,3},{4,6,1},{5,6,1}};
        int[] gates = {1,3};
        int[] summits = {5};
        System.out.println(Arrays.toString(solution(n, paths, gates, summits)));
    }

}
