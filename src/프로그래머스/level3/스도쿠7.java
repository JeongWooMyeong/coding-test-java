package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 스도쿠7 {

    static int[][] board;
    static List<int[]> empty;
    static StringBuilder sb;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        board = new int[9][9];
        empty = new ArrayList<>();

        for(int i=0;i<9;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<9;j++){
                board[i][j] = Integer.parseInt(st.nextToken());
                if(board[i][j] == 0){
                    empty.add(new int[]{i,j});
                }
            }
        }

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
            if(check(row,col,i)){
                board[row][col] = i;
                dfs(idx+1);
                board[row][col] = 0;
            }
        }
    }

    static boolean check(int row, int col, int num){
        for(int c=0;c<9;c++){
            if(board[row][c] == num) return false;
        }

        for(int r=0;r<9;r++){
            if(board[r][col] == num) return false;
        }

        int startX = (row / 3) * 3;
        int startY = (col / 3) * 3;

        for(int i=startX;i<startX+3;i++){
            for(int j=startY;j<startY+3;j++){
                if(board[i][j] == num) return false;
            }
        }

        return true;
    }

    static void printBoard(){

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                sb.append(board[i][j]).append(" ");
            }
            sb.append("\n");
        }

        System.out.println(sb);
    }

}
