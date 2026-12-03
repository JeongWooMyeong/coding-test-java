package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 석유시추4 {

    static int n,m;
    static int[][] group;
    static boolean[][] visited;
    static int groupid;
    static int answer;
    static Map<Integer, Integer> map;
    static int[] dx = {-1,0,1,0};
    static int[] dy = {0,1,0,-1};

    public static int solution(int[][] land){
        answer = Integer.MIN_VALUE;

        n = land.length;
        m = land[0].length;

        group = new int[n][m];
        visited = new boolean[n][m];
        groupid = 1;
        map = new HashMap<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && land[i][j] == 1){
                    int count = bfs(i,j,groupid,land);

                    map.put(groupid, count);
                    groupid++;
                }
            }
        }


        for(int j=0;j<m;j++){
            int sum = 0;
            Set<Integer> set = new HashSet<>();
            for(int i=0;i<n;i++){
                if(group[i][j] > 0) {
                    int idx = group[i][j];
                    set.add(idx);
                }
            }

            for(int x : set){
                sum += map.get(x);
            }

            answer = Math.max(answer, sum);
        }

        return answer;
    }

    static int bfs(int sx, int sy, int groupid, int[][] land){
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sx,sy});
        int count = 1;
        visited[sx][sy] = true;
        group[sx][sy] = groupid;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];

            for(int i=0;i<4;i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;

                if(visited[nx][ny]) continue;
                if(land[nx][ny] == 0) continue;

                group[nx][ny] = groupid;
                visited[nx][ny] = true;
                count += 1;
                q.offer(new int[]{nx,ny});

            }

        }

        return count;
    }

    public static void main(String[] args) throws Exception{
        int[][] land = {{1,0,1,0,1,1},{1,0,1,0,0,0},{1,0,1,0,0,1},{1,0,0,1,0,0},{1,0,0,1,0,1},{1,0,0,0,0,0},{1,1,1,1,1,1}};

        System.out.println(solution(land));
    }

}
