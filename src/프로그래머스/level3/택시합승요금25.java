package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 택시합승요금25 {

    static long answer;
    static int[][] map;
    static int INF = (int) 1e9;

    public static int solution(int n, int s, int a, int b, int[][] fares){
        map = new int[n+1][n+1];

        for(int i=1;i<=n;i++){
            Arrays.fill(map[i], INF);
            map[i][i] = 0;
        }

        for(int[] f : fares){

            int a1 = f[0];
            int b1 = f[1];
            int cost = f[2];

            map[a1][b1] = Math.min(map[a1][b1], cost);
            map[b1][a1] = Math.min(map[b1][a1], cost);

        }
        for(int k=1;k<=n;k++) {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {

                    if (map[i][k] != INF && map[k][j] != INF) {
                        map[i][j] = Math.min(map[i][j], map[i][k] + map[k][j]);
                    }
                }
            }
        }

        answer = Long.MAX_VALUE;

        for(int k=1;k<=n;k++){
            answer = Math.min(answer, (long)map[s][k] + map[a][k] + map[k][b]);
        }

        return (int) answer;
    }

    public static void main(String[] args) throws Exception{
        int n = 7;
        int s = 3;
        int a = 4;
        int b = 1;
        int[][] fares = {{5,7,9},{4,6,4},{3,6,1},{3,2,3},{2,1,6}};
        System.out.println(solution(n,s,a,b,fares));
    }

}
