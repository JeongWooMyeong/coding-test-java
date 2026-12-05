package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 미로탈출명령어11 {

    static StringBuilder sb;
    static int[] dx = {1,0,0,-1};
    static int[] dy = {0,-1,1,0};
    static char[] direc = {'d','l','r','u'};

    public static String solution(int n, int m, int x, int y, int r, int c, int k){
        x--;
        y--;
        r--;
        c--;

        int dist = Math.abs(x-r) + Math.abs(y-c);

        if(dist > k) return "impossible";
        if((k - dist) % 2 != 0) return "impossible";

        int curX = x;
        int curY = y;
        sb = new StringBuilder();

        while(k > 0){

            boolean moved = false;

            for(int i=0;i<4;i++){
                int nx = curX + dx[i];
                int ny = curY + dy[i];

                if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;

                int newDist = Math.abs(nx-r) + Math.abs(ny-c);
                int remain = k - 1;

                if(newDist <= remain && (remain - newDist) % 2 == 0){
                    k--;
                    sb.append(direc[i]);
                    curX = nx;
                    curY = ny;
                    moved = true;
                    break;
                }

            }

            if(!moved) return "impossible";

        }

        return sb.toString();
    }

    public static void main(String[] args) throws Exception{
        int n = 3;
        int m = 4;
        int x = 2;
        int y = 3;
        int r = 3;
        int c = 1;
        int k = 5;

        System.out.println(solution(n,m,x,y,r,c,k));
    }

}
