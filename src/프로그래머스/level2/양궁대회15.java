package 프로그래머스.level2;

import java.util.*;
import java.io.*;

public class 양궁대회15 {

    static int[] lion;
    static int[] apeach;
    static int[] answer;
    static int maxValue;

    public static int[] solution(int n, int[] info){
        apeach = new int[11];
        lion = new int[11];

        for(int i=0;i<11;i++){
            apeach[i] = info[i];
        }

        answer = new int[11];
        maxValue = Integer.MIN_VALUE;

        dfs(0, n);

        if(maxValue <= 0) return new int[]{-1};

        return answer;
    }

    static void dfs(int idx, int arrows){
        if(idx == 11){

            if(arrows > 0) lion[10] += arrows;

            int diff = getDiff(lion, apeach);

            if(maxValue < diff){
                maxValue = diff;
                answer = lion.clone();
            }else if(maxValue == diff && isCheck(lion, answer)){
                answer = lion.clone();
            }

            if(arrows > 0) lion[10] -= arrows;

            return;
        }

        //어피치보다 많이 쏠 경우
        if(arrows >= apeach[idx] + 1){
            int need = apeach[idx] + 1;
            lion[idx] += need;
            dfs(idx+1, arrows - need);
            lion[idx] -= need;
        }

        dfs(idx+1, arrows);

    }

    static int getDiff(int[] lion, int[] apeach){
        int lionScore = 0;
        int apeachScore = 0;

        for(int i=0;i<11;i++){
            if(lion[i] == 0 && apeach[i] == 0) continue;

            if(lion[i] > apeach[i]){
                lionScore += 10 - i;
            }else{
                apeachScore += 10 - i;
            }

        }

        return lionScore - apeachScore;
    }

    static boolean isCheck(int[] lion, int[] answer){

        for(int i=10;i>=0;i--){
            if(lion[i] != answer[i]){
                return lion[i] > answer[i];
            }
        }

        return false;
    }

    public static void main(String[] args) throws Exception{
        int n = 5;
        int[] info = {2,1,1,1,0,0,0,0,0,0,0};

        System.out.println(Arrays.toString(solution(n, info)));
    }

}
