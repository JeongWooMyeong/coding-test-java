package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 치킨배달5 {

    static int N,M;
    static int[][] map;
    static List<int[]> house;
    static List<int[]> chicken;
    static int answer;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N][N];
        house = new ArrayList<>();
        chicken = new ArrayList<>();

        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<N;j++){
                map[i][j] = Integer.parseInt(st.nextToken());

                if(map[i][j] == 1){
                    house.add(new int[]{i,j});
                }else if(map[i][j] == 2){
                    chicken.add(new int[]{i,j});
                }
            }
        }


        answer = Integer.MAX_VALUE;

        dfs(new ArrayList<>(), 0);

        System.out.println(answer);
    }

    static void dfs(List<int[]> list, int start){
        if(list.size() == M){
            answer = Math.min(answer, chickenDistance(list));
            return;
        }

        for(int i=start;i<chicken.size();i++){
            int[] c = chicken.get(i);
            list.add(new int[]{c[0], c[1]});
            dfs(list, i+1);
            list.remove(list.size()-1);
        }

    }

    static int chickenDistance(List<int[]> list){

        int result = 0;

        for(int i=0;i<house.size();i++){
            int[] h = house.get(i);
            int minDist = Integer.MAX_VALUE;

            for(int j=0;j<list.size();j++){
                int[] c = list.get(j);
                int dist = Math.abs(h[0] - c[0]) + Math.abs(h[1] - c[1]);
                minDist = Math.min(minDist, dist);
            }

            result += minDist;
        }

        return result;
    }

}
