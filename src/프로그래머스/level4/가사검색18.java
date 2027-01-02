package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class 가사검색18 {

    static Map<Integer, List<String>> map;
    static Map<Integer, List<String>> reversedMap;
    static int[] answer;

    public static int[] solution(String[] words, String[] queries){

        map = new HashMap<>();
        reversedMap = new HashMap<>();

        for(String word : words){
            String reverse = new StringBuilder(word).reverse().toString();
            int len = word.length();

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
            int len = query.length();
            String reverse = new StringBuilder(query).reverse().toString();

            if(query.charAt(0) != '?'){
                if(!map.containsKey(len)){
                    answer[idx++] = 0;
                }else{
                    String left = query.replace("?", "a");
                    String right = query.replace("?", "z");

                    answer[idx++] = CountByRange(left, right, map.get(len));
                }
            }else{
                if(!reversedMap.containsKey(len)){
                    answer[idx++] = 0;
                }else{
                    String left = reverse.replace("?", "a");
                    String right = reverse.replace("?", "z");

                    answer[idx++] = CountByRange(left, right, reversedMap.get(len));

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
