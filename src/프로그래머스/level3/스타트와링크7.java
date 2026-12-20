package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 스타트와링크7 {

    static int N;
    static int[][] map;
    static Set<Integer> sets;
    static int answer;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        map = new int[N][N];
        sets = new HashSet<>();

        for(int i=0;i<N;i++){
            sets.add(i);
        }

        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<N;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        answer = Integer.MAX_VALUE;
        dfs(0, new ArrayList<>());

        System.out.println(answer);
    }

    static void dfs(int start, List<Integer> list){
        if(list.size() == N / 2){
            answer = Math.min(answer, sum(list));
            return;
        }

        for(int i=start;i<N;i++){
            list.add(i);
            dfs(i+1, list);
            list.remove(list.size()-1);
        }
    }

    static int sum(List<Integer> start){
        List<Integer> link = new ArrayList<>();
        int startSum = 0;
        int linkSum = 0;

        for(int x : sets){
            if(!start.contains(x)){
                link.add(x);
            }
        }

        for(int i=0;i<start.size();i++){
            for(int j=i+1;j<start.size();j++){
                int x = start.get(i);
                int y = start.get(j);
                startSum += map[x][y] + map[y][x];
            }
        }

        for(int i=0;i<link.size();i++){
            for(int j=i+1;j<link.size();j++){
                int x = link.get(i);
                int y = link.get(j);
                linkSum += map[x][y] + map[y][x];
            }
        }

        return Math.abs(linkSum - startSum);
    }

}
