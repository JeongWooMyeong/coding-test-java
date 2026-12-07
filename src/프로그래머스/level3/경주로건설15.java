package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 경주로건설15 {

    static int n,m;
    static int[][][] d;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};
    static class Edge implements Comparable<Edge>{
        int x,y,dir,cost;

        public Edge(int x, int y, int dir, int cost){
            this.x = x;
            this.y = y;
            this.dir = dir;
            this.cost = cost;
        }

        public int compareTo(Edge other){
            return Integer.compare(this.cost, other.cost);
        }

    }

    static int INF = (int) 1e9;

    public static int solution(int[][] board){
        n = board.length;
        m = board[0].length;

        d = new int[n][m][4];

        for(int[][] d1 : d){
            for(int[] d2 : d1){
                Arrays.fill(d2, INF);
            }
        }

        dijkstra(0,0, board);

        int answer = Integer.MAX_VALUE;

        for(int di=0;di<4;di++){
            answer = Math.min(answer, d[n-1][m-1][di]);
        }

        return answer;
    }

    static void dijkstra(int sx, int sy, int[][] board){
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.offer(new Edge(sx,sy,-1,0));

        while(!pq.isEmpty()){
            Edge cur = pq.poll();
            int x = cur.x;
            int y = cur.y;
            int dir = cur.dir;
            int dist = cur.cost;

            if(dir != -1 && d[x][y][dir] < dist) continue;

            for(int i=0;i<4;i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
                if(board[nx][ny] == 1) continue;

                int newCost;

                if(dir == i || dir == -1){
                    newCost = dist + 100;
                }else{
                    newCost = dist + 600;
                }

                if(d[nx][ny][i] > newCost){
                    d[nx][ny][i] = newCost;
                    pq.offer(new Edge(nx,ny,i,newCost));
                }

            }

        }
    }

    public static void main(String[] args) throws Exception{
        //int[][] board = {{0,0,0},{0,0,0},{0,0,0}};
        int[][] board = {{0,0,1,0},{0,0,0,0},{0,1,0,1},{1,0,0,0}};
        System.out.println(solution(board));
    }

}
