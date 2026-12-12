package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 알고스팟11 {

    static int M,N;
    static int[][] map;
    static int[][] dist;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};
    static int INF = (int) 1e9;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        map = new int[N][M];
        dist = new int[N][M];
        for(int i=0;i<N;i++) Arrays.fill(dist[i], INF);

        for(int i=0;i<N;i++){
            String line = br.readLine();
            for(int j=0;j<M;j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }

        bfs(0,0);

        System.out.println(dist[N-1][M-1]);

    }

    static void bfs(int sx, int sy){
        Deque<int[]> q = new ArrayDeque<>();
        q.offerFirst(new int[]{sx,sy,0});
        dist[sx][sy] = 0;

        while(!q.isEmpty()){
            int[] cur = q.pollFirst();
            int x = cur[0];
            int y = cur[1];
            int count = cur[2];

            if(dist[x][y] < count) continue;

            for(int i=0;i<4;i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;

                int cost = map[nx][ny];
                int newCost = dist[x][y] + cost;

                if(dist[nx][ny] > newCost){
                    dist[nx][ny] = newCost;

                    if(cost == 0){
                        q.offerFirst(new int[]{nx,ny,newCost});
                    }else{
                        q.offerLast(new int[]{nx,ny,newCost});
                    }

                }

            }

        }
    }

}
