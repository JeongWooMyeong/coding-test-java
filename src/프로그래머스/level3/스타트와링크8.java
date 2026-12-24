package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 스타트와링크8 {

    static int N;
    static int[][] map;
    static int answer;
    static boolean[] visited;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        map = new int[N][N];

        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<N;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        visited = new boolean[N];
        answer = Integer.MAX_VALUE;

        dfs(0,new ArrayList<>());

        System.out.println(answer);
    }

    static void dfs(int start, List<Integer> list){
        if(list.size() == N / 2){
            answer = Math.min(answer, getDiff(list));
            return;
        }

        for(int i=start;i<N;i++){
            visited[i] = true;
            list.add(i);
            dfs(i+1, list);
            visited[i] =false;
            list.remove(list.size()-1);
        }
    }

    static int getDiff(List<Integer> start){
        List<Integer> link = new ArrayList<>();

        for(int i=0;i<N;i++){
            if(!visited[i]){
                link.add(i);
            }
        }

        int startScore = 0;
        int linkScore = 0;

        for(int i=0;i<start.size();i++){
            for(int j=i+1;j<start.size();j++){
                int a1 = start.get(i);
                int b1 = start.get(j);
                int a2 = link.get(i);
                int b2 = link.get(j);
                startScore += map[a1][b1] + map[b1][a1];
                linkScore += map[a2][b2] + map[b2][a2];
            }
        }

        return Math.abs(startScore - linkScore);
    }

}
