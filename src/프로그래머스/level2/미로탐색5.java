package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 미로탐색5 {

    static int N,M;
    static int[][] dist;
    static boolean[][] visited;
    static int[][] map;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N][M];

        for(int i=0;i<N;i++){
            String line = br.readLine();
            for(int j=0;j<line.length();j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }

        System.out.println(bfs(0,0));

    }

    //dist배열이나 배열에 포함시켜서 구하는 방법 둘중에 하나만 써도 가능
    static int bfs(int sx, int sy){
        Queue<int[]> q = new LinkedList<>();
        visited = new boolean[N][M];
        dist = new int[N][M];

        visited[sx][sy] = true;
        dist[sx][sy] = 1;
        q.offer(new int[]{sx,sy,1});

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            int cost = cur[2];

            if(x == N-1 && y == M-1){
                System.out.println("dist, cost 값 비교" + dist[x][y] + ", " + cost);
                return cost;
            }

            for(int i=0;i<4;i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;
                if(visited[nx][ny]) continue;
                if(map[nx][ny] == 0) continue;

                visited[nx][ny] = true;
                dist[nx][ny] = dist[x][y] + 1;
                q.offer(new int[]{nx,ny,cost+1});

            }

        }

        return -1;

    }

}
