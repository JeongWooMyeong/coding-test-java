package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class 비숍6 {

    static int N;
    static int[][] board;
    static List<int[]> black;
    static List<int[]> white;
    static int blackMax;
    static int whiteMax;
    static boolean[] diag1;
    static boolean[] diag2;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        board = new int[N][N];

        blackMax = 0;
        whiteMax = 0;
        black = new ArrayList<>();
        white = new ArrayList<>();

        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine());
            for(int j=0;j<N;j++){
                board[i][j] = Integer.parseInt(st.nextToken());
                if(board[i][j] == 1){
                    if((i + j) % 2 == 0){
                        white.add(new int[]{i,j});
                    }else{
                        black.add(new int[]{i,j});
                    }
                }
            }
        }

        diag1 = new boolean[2*N-1];
        diag2 = new boolean[2*N-1];

        dfs(0, 0,white, false);

        Arrays.fill(diag1, false);
        Arrays.fill(diag2, false);

        dfs(0, 0,black,true);

        System.out.println(blackMax + whiteMax);
    }

    static void dfs(int idx, int count, List<int[]> list, boolean isBlack){
        if(idx == list.size()){
            if(isBlack){
                blackMax = Math.max(blackMax, count);
            }else{
                whiteMax = Math.max(whiteMax, count);
            }
            return;
        }

        dfs(idx+1, count, list, isBlack);

        int[] cur = list.get(idx);
        int r = cur[0];
        int c = cur[1];

        int dia1 = r - c + N - 1;
        int dia2 = r + c;

        if(!diag1[dia1] && !diag2[dia2]){
            diag1[dia1] = true;
            diag2[dia2] = true;

            dfs(idx+1, count+1, list, isBlack);

            diag1[dia1] = false;
            diag2[dia2] = false;

        }

    }

}
