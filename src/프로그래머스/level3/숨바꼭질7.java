package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 숨바꼭질7 {

    static int N,K;
    static int[] dist;
    static int INF = (int) 1e9;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        System.out.println(bfs(N));
    }

    static int bfs(int start){
        Deque<int[]> dq = new ArrayDeque<>();
        dq.offerFirst(new int[]{start, 0});
        dist = new int[100001];
        Arrays.fill(dist, INF);
        dist[start] = 0;

        while(!dq.isEmpty()){
            int[] cur = dq.pollFirst();
            int now = cur[0];
            int count = cur[1];

            if(dist[now] < count) continue;

            if(now == K) return count;

            int[] d1 = {now -1, now + 1};
            int newCost = count + 1;

            for(int i=0;i<d1.length;i++){
                int next = d1[i];

                if(next < 0 || next >= 100001) continue;

                if(dist[next] > newCost){
                    dist[next] = newCost;
                    dq.offerLast(new int[]{next, newCost});
                }
            }

            int d2 = now * 2;

            if(d2 < 0 || d2 >= 100001) continue;

            if(dist[d2] > count){
                dist[d2] = count;
                dq.offerFirst(new int[]{d2, count});
            }

        }

        return -1;
    }

}
