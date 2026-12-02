package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 연구소6 {

    static int N,M;
    static int[][] map;
    static int answer;
    static List<int[]> empty;
    static List<int[]> virus;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};

    public static void main(String[] args ) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N][M];
        answer = Integer.MIN_VALUE;
        empty = new ArrayList<>();
        virus = new ArrayList<>();

        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<M;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 0){
                    empty.add(new int[]{i,j});
                }else if(map[i][j] == 2){
                    virus.add(new int[]{i,j});
                }
            }
        }

        dfs(0, 0);

        System.out.println(answer);
    }

    static void dfs(int idx, int count){
        if(count == 3){
            answer = Math.max(answer, simulate());
            return;
        }

        if(idx >= empty.size()) return;

        //벽을 세우는 경우
        int[] arr = empty.get(idx);
        map[arr[0]][arr[1]] = 1;
        dfs(idx+1, count+1);
        //벽을 세우지 않는 경우
        map[arr[0]][arr[1]] = 0;

        dfs(idx+1, count);

    }

    static int simulate(){
        int[][] temp = new int[N][M];
        int count = 0;

        for(int i=0;i<N;i++){
            temp[i] = map[i].clone();
        }

        Queue<int[]> q = new LinkedList<>();

        for(int[] v : virus){
            q.offer(v);
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];

            for(int d=0;d<4;d++){
                int nx = x + dx[d];
                int ny = y + dy[d];

                if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;

                if(temp[nx][ny] == 0) {
                    temp[nx][ny] = 2;
                    q.offer(new int[]{nx, ny});
                }
            }

        }

        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                if(temp[i][j] == 0){
                    count += 1;
                }
            }
        }

        return count;
    }

}
