package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 숨바꼭질5 {

    static int N,K;
    static int[] d;
    static int INF = (int) 1e9;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());


        d = new int[100001];
        Arrays.fill(d, INF);

        System.out.println(bfs());
    }

    static int bfs(){
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(N);
        d[N] = 0;

        while(!dq.isEmpty()){
            int now = dq.pollFirst();

            if(now == K) return d[now];

            int[] d1 = {now + 1, now - 1};

            for(int i=0;i<d1.length;i++){
                if(d1[i] < 0 || d1[i] > 100000) continue;

                int newCost = d[now] + 1;

                if(d[d1[i]] > newCost){
                    d[d1[i]] = newCost;
                    dq.addLast(d1[i]);
                }
            }

            int d2 = now * 2;

            if(d2 < 0 || d2 > 100000) continue;

            int newCost = d[now];

            if(d[d2] > newCost){
                d[d2] = newCost;
                dq.addFirst(d2);
            }


        }

        return d[K];
    }

}
