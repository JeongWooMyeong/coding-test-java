package 프로그래머스.level3;

import java.util.*;
import java.io.*;

/*
일반적인 bfs 알고리즘으로 풀 수 없음 X
 */

public class 알고스팟7 {

    static int M,N;
    static int answer;
    static int[][] map;
    static boolean[][] visited;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        answer = Integer.MAX_VALUE;

        map = new int[N][M];

        for(int i=0;i<N;i++){
            String line = br.readLine();
            for(int j=0;j<M;j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }

        bfs(0,0);

        System.out.println(answer);

    }

    static void bfs(int sx, int sy){
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sx,sy,0});
        visited = new boolean[N][M];
        visited[sx][sy] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            int count = cur[2];

            if(x == N-1 && y == M-1){
                answer = Math.min(answer, count);
            }

            for(int i=0;i<4;i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;

                if(!visited[nx][ny]){
                    visited[nx][ny] = true;
                    if(map[nx][ny] == 1){
                        q.offer(new int[]{nx,ny,count+1});
                    }else{
                        q.offer(new int[]{nx,ny,count});
                    }
                }

            }

        }
    }

}
