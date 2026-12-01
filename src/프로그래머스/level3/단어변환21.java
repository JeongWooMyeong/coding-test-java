package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 단어변환21 {

    static int n;
    static boolean[] visited;
    static class Word{
        String name;
        int count;

        public Word(String name, int count){
            this.name = name;
            this.count = count;
        }

    }

    public static int solution(String begin, String target, String[] words){
        n = words.length;

        return bfs(begin, target,words);
    }

    static int bfs(String begin, String target, String[] words){
        Queue<Word> q = new LinkedList<>();
        q.offer(new Word(begin, 0));
        visited = new boolean[words.length];

        while(!q.isEmpty()){
            Word cur = q.poll();
            String now = cur.name;
            int count = cur.count;

            if(target.equals(now)) return count;

            for(int i=0;i<n;i++){
                if(!visited[i] && match(now, words[i])){
                    visited[i] = true;
                    q.offer(new Word(words[i], count+1));
                }
            }

        }

        return 0;
    }

    static boolean match(String a, String b){
        if(a.length() != b.length()) return false;

        int diff = 0;

        for(int i=0;i<a.length();i++){
            if(a.charAt(i) != b.charAt(i)) diff++;
        }

        return diff == 1;
    }

    public static void main(String[] args) throws Exception{
        String begin = "hit";
        String target= "cog";
        String[] words = {"hot","dot","dog","lot","log","cog"};

        System.out.println(solution(begin,target,words));
    }

}
