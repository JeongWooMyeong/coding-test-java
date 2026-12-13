package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 순위51 {

    static boolean[][] map;

    public static int solution(int n, int[][] results){
        map = new boolean[n+1][n+1];

        for(int[] r : results){
            int a = r[0];
            int b = r[1];

            map[a][b] = true;
            //map[b][a] = true;
        }

        for(int k=1;k<=n;k++){
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n;j++){
                    if(map[i][k] && map[k][j]){
                        map[i][j] = true;
                    }
                }
            }
        }

        int answer = 0;

        for(int i=1;i<=n;i++){
            int count = 0;
            for(int j=1;j<=n;j++){
                if(map[i][j] || map[j][i]){
                    count++;
                }
            }

            if(count == n-1) answer++;
        }

        return answer;
    }

    public static void main(String[] args) throws Exception{
        int n = 5;
        int[][] results = {{4,3},{4,2},{3,2},{1,2},{2,5}};

        System.out.println(solution(n,results));
    }

}
