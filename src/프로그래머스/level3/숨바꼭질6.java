package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 숨바꼭질6 {

    static int N,K;
    static int[] dist;
    static int INF = (int) 1e9;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        dist = new int[100001];

        Arrays.fill(dist, INF);

        System.out.println(bfs());
    }

    static int bfs(){
        Deque<int[]> dq = new ArrayDeque<>();
        dq.addFirst(new int[]{N, 0});
        dist[N] = 0;

        while(!dq.isEmpty()){
            int[] cur = dq.pollFirst();

            int now = cur[0];
            int count = cur[1];

            if(dist[now] < count) continue;
            if(now == K) return count;

            int[] d1 = {now -1, now + 1};

            for(int i=0;i<d1.length;i++){
                if(d1[i] < 0 || d1[i] >= 100001) continue;

                int newCost = dist[now] + 1;

                if(dist[d1[i]] > newCost) {
                    dist[d1[i]] = newCost;
                    dq.addLast(new int[]{d1[i], newCost});
                }

            }

            int d2 = now * 2;

            if(d2 < 0 || d2 >= 100001) continue;

            int newCost = dist[now];

            if(dist[d2] > newCost){
                dist[d2] = newCost;
                dq.addFirst(new int[]{d2, newCost});
            }

        }

        return dist[K];
    }

}
