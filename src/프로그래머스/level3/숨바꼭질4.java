package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 숨바꼭질4 {

    static int N,K;
    //static boolean[] visited;
    static int[] dist;
    static boolean[] visited;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        System.out.println(bfs(N));
    }

    static int bfs(int start){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        dist = new int[100001];
        visited = new boolean[100001];
        dist[start] = 0;
        visited[start] = true;

        while(!q.isEmpty()){
            int now = q.poll();

            if(now == K) return dist[now];

            int[] d = {now + 1, now -1, now * 2};

            for(int i=0;i<d.length;i++){
                int nx = d[i];

                if(nx < 0 || nx >= 100001) continue;
                if(visited[nx]) continue;

                q.offer(nx);
                visited[nx] = true;
                dist[nx] = dist[now] + 1;

            }

        }

        return -1;
    }

}
