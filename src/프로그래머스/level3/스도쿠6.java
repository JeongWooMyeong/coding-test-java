package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 스도쿠6 {

    static int[][] map;
    static List<int[]> empty;
    static StringBuilder sb;
    static boolean[][] visited;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        map = new int[9][9];
        empty = new ArrayList<>();

        for(int i=0;i<9;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<9;j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 0){
                    empty.add(new int[]{i,j});
                }
            }
        }

        //visited = new boolean[9][9];
        sb = new StringBuilder();

        dfs(0);
    }

    static void dfs(int idx){
        if(idx == empty.size()){
            printBoard();
            System.exit(0);
            return;
        }

        int[] cur = empty.get(idx);
        int row = cur[0];
        int col = cur[1];

        for(int i=1;i<=9;i++){
            if(check(row, col, i)){
                map[row][col] = i;
                //visited[row][col] = true;
                dfs(idx+1);
                map[row][col] = 0;
                //visited[row][col] = false;
            }
        }

    }

    static boolean check(int row, int col, int num){
        for(int c=0;c<9;c++){
            if(map[row][c] == num) return false;
        }

        for(int r=0;r<9;r++){
            if(map[r][col] == num) return false;
        }

        int startX = (row / 3) * 3;
        int startY = (col / 3) * 3;

        for(int r=startX;r<startX+3;r++){
            for(int c=startY;c<startY+3;c++){
                if(map[r][c] == num) return false;
            }
        }

        return true;
    }

    static void printBoard(){

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                sb.append(map[i][j]).append(" ");
            }
            sb.append("\n");
        }

        System.out.println(sb);
    }

}
