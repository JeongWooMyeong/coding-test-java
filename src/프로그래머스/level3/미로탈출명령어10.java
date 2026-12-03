package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 미로탈출명령어10 {

    static int[] dx = {1,0,0,-1};
    static int[] dy = {0,-1,1,0};
    static char[] dirs = {'d','l','r','u'};
    static StringBuilder sb;

    public static String solution(int n, int m, int x, int y, int r, int c, int k){
        sb = new StringBuilder();

        x--;
        y--;
        r--;
        c--;

        int initDist = Math.abs(r-x) + Math.abs(c-y);
        if(k < initDist || (k - initDist) % 2 != 0) return "impossible";

        int curX = x;
        int curY = y;

        while(k>0){

            boolean moved = false;

            for(int i=0;i<4;i++){
                int nx = curX + dx[i];
                int ny = curY + dy[i];

                if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;

                int newDist = Math.abs(r - nx) + Math.abs(c - ny);
                int remain = k-1;

                if(newDist <= remain && (newDist - remain) % 2 == 0){
                    sb.append(dirs[i]);
                    curX = nx;
                    curY = ny;
                    k--;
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
