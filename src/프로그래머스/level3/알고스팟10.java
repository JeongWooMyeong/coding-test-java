package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 알고스팟10 {

    static int N,M;
    static int[][] map;
    static int[][] dist;
    static int INF = (int) 1e9;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N][M];
        dist = new int[N][M];
        for(int i=0;i<N;i++) Arrays.fill(dist[i], INF);

        for(int i=0;i<N;i++){
            String line = br.readLine();
            for(int j=0;j<line.length();j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }

        System.out.println(bfs(0,0));

    }

    static int bfs(int sx, int sy){
        Deque<int[]> q = new ArrayDeque<>();
        q.addFirst(new int[]{sx,sy,0});
        dist[sx][sy] = 0;

        while(!q.isEmpty()){
            int[] cur = q.pollFirst();
            int x = cur[0];
            int y = cur[1];
            int count = cur[2];

            if(dist[x][y] < count) continue;

            if(x == N-1 && y == M-1) return count;

            for(int i=0;i<4;i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;

                int cost = map[nx][ny];
                int newCost = dist[x][y] + cost;

                if(dist[nx][ny] > newCost){

                    dist[nx][ny] = newCost;

                    if(cost == 0){
                        q.addFirst(new int[]{nx,ny,count});
                    }else{
                        q.addLast(new int[]{nx,ny,count+1});
                    }
                }

            }

        }

        return dist[N-1][M-1];
    }

}
