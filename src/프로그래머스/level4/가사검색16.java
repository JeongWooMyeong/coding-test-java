package 프로그래머스.level4;

import java.util.*;
import java.io.*;

public class 가사검색16 {

    static Map<Integer, List<String>> map;
    static Map<Integer, List<String>> reversedMap;
    static int[] answer;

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
            int len = query.length();
            String reverse = new StringBuilder(query).reverse().toString();

            if(query.charAt(0) != '?'){

                if(map.containsKey(len)) {
                    String start = query.replace("?", "a");
                    String end = query.replace("?", "z");

                    answer[idx++] = CountByRange(start,end,map.get(len));
                }else{
                    answer[idx++] = 0;
                }

            }else{

                if(reversedMap.containsKey(len)){
                    String start = reverse.replace("?", "a");
                    String end = reverse.replace("?", "z");

                    answer[idx++] = CountByRange(start, end, reversedMap.get(len));
                }else{
                    answer[idx++] = 0;
                }

            }
        }

        return answer;
    }

    static int CountByRange(String left, String right, List<String> list){
        int lowerbound = lowerBound(list, left);
        int upperbound = upperBound(list, right);

        return upperbound - lowerbound;
    }

    static int lowerBound(List<String> list, String target){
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

    static int upperBound(List<String> list, String target){
        int left =0;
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
