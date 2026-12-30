package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class 가사검색17 {

    static int[] answer;
    static Map<Integer, List<String>> map;
    static Map<Integer, List<String>> reversedMap;

    public static int[] solution(String[] words, String[] queries){
        map = new HashMap<>();
        reversedMap = new HashMap<>();

        for(String word : words){
            int len = word.length();
            String reverse = new StringBuilder(word).reverse().toString();

            map.putIfAbsent(len, new ArrayList<>());
            reversedMap.putIfAbsent(len, new ArrayList<>());

            map.get(len).add(word);
            reversedMap.get(len).add(reverse);
        }

        for(int key : map.keySet()){
            Collections.sort(map.get(key));
            Collections.sort(reversedMap.get(key));
        }

        answer = new int[queries.length];

        int idx = 0;
        for(String query : queries){
            String reverse = new StringBuilder(query).reverse().toString();
            int len = query.length();

            String left;
            String right;

            if(query.charAt(0) != '?'){
                if(map.containsKey(len)){
                    left = query.replace("?", "a");
                    right = query.replace("?", "z");

                    answer[idx++] = CountByRange(left, right, map.get(len));
                }else{
                    answer[idx++] = 0;
                }
            }else{
                if(reversedMap.containsKey(len)){
                    left = reverse.replace("?", "a");
                    right = reverse.replace("?", "z");

                    answer[idx++] = CountByRange(left, right, reversedMap.get(len));
                }else{
                    answer[idx++] = 0;
                }
            }

        }


        return answer;
    }

    static int CountByRange(String left, String right, List<String> list){
        int lowerbound = lowerBound(left, list);
        int upperbound = upperBound(right, list);

        return upperbound - lowerbound;
    }

    static int lowerBound(String target, List<String> list){
        int left = 0;
        int right = list.size();

        while(left < right){
            int mid = (left + right) / 2;

            if(list.get(mid).compareTo(target) < 0){
                left = mid + 1;
            }else{
                right = mid;
            }
        }

        return left;
    }

    static int upperBound(String target, List<String> list){
        int left = 0;
        int right = list.size();

        while(left < right){
            int mid = (left + right) / 2;

            if(list.get(mid).compareTo(target) <= 0){
                left = mid + 1;
            }else{
                right = mid;
            }
        }

        return left;
    }

    public static void main(String[] args) throws Exception{
        String[] words = {"frodo", "front", "frost", "frozen", "frame", "kakao"};
        String[] queries = {"fro??", "????o", "fr???", "fro???", "pro?"};

        System.out.println(Arrays.toString(solution(words, queries)));
    }
}
