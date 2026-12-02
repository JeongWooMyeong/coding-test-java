package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 리코쳇로봇6 {

    static int n,m;
    static char[][] map;
    static int sx,sy,ex,ey;
    static int answer;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};
    static boolean[][] visited;

    public static int solution(String[] board){
        n = board.length;
        m = board[0].length();

        map = new char[n][m];

        for(int i=0;i<n;i++){
            String line = board[i];
            for(int j=0;j<m;j++){
                map[i][j] = line.charAt(j);
                if(map[i][j] == 'R'){
                    sx = i;
                    sy = j;
                }else if(map[i][j] == 'G'){
                    ex = i;
                    ey = j;
                }
            }
        }

        answer = bfs();

        return answer;

    }

    static int bfs(){
        Queue<int[]> q = new LinkedList<>();
        visited = new boolean[n][m];
        q.offer(new int[]{sx,sy,0});
        visited[sx][sy] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            int count = cur[2];

            if(x == ex && y == ey) return count;

            for(int d=0;d<4;d++){
                int nx = x;
                int ny = y;

                while(true){
                    int tx = nx + dx[d];
                    int ty = ny + dy[d];

                    if(tx < 0 || ty < 0 || tx >= n || ty >= m) break;
                    if(map[tx][ty] == 'D') break;

                    nx = tx;
                    ny = ty;
                }

                if(!visited[nx][ny]) {
                    q.offer(new int[]{nx, ny, count + 1});
                    visited[nx][ny] = true;
                }
            }


        }

        return -1;
    }

    public static void main(String[] args) throws Exception{
        String[] board= {"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."};
        System.out.println(solution(board));
    }

}
