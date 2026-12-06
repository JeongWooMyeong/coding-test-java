package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 알고스팟9 {

    static int M,N;
    static int[][] map;
    static List<List<Edge>> edges;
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
    static int[] d;
    static int INF = (int) 1e9;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        int V = N * M;

        edges= new ArrayList<>();
        for(int i=0;i<V;i++) edges.add(new ArrayList<>());
        d = new int[V];

        map = new int[N][M];
        Arrays.fill(d, INF);

        for(int i=0;i<N;i++){
            String line = br.readLine();
            for(int j=0;j<M;j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }


        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                int from = i * M + j;

                for(int d=0;d<4;d++){
                    int nx = i + dx[d];
                    int ny = j + dy[d];

                    if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;

                    int to = nx * M + ny;
                    int cost = map[nx][ny];

                    edges.get(from).add(new Edge(to, cost));
                }

            }
        }

        System.out.println(dijkstra(0, V-1));

    }

    static int dijkstra(int start, int end){
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.offer(new Edge(start, 0));
        d[start] = 0;

        while(!pq.isEmpty()){
            Edge cur = pq.poll();
            int now = cur.to;
            int dist = cur.cost;

            if(d[now] < dist) continue;
            if(now == end) return dist;

            for(int i=0;i<edges.get(now).size();i++){
                int next = edges.get(now).get(i).to;
                int cost = d[now] + edges.get(now).get(i).cost;

                if(d[next] > cost){
                    d[next] = cost;
                    pq.offer(new Edge(next, cost));
                }
            }

        }

        return d[end];
    }

}
