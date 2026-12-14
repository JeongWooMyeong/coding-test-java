package 프로그래머스.level3;

import java.util.*;
import java.io.*;

public class 트리순회5 {

    static int N;
    static class Node implements Comparable<Node>{
        char c;
        Node left;
        Node right;

        public Node(char c){
            this.c = c;
        }

        public int compareTo(Node other){
            return this.c - other.c;
        }

    }
    static Map<Character, Node> nodes;
    static List<Character> preorderList;
    static List<Character> inorderList;
    static List<Character> postorderList;

    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        nodes = new HashMap<>();

        for(int i=1;i<=N;i++){
            st = new StringTokenizer(br.readLine());

            char root = st.nextToken().charAt(0);
            nodes.putIfAbsent(root, new Node(root));
            Node roots = nodes.get(root);

            char left = st.nextToken().charAt(0);

            if(left != '.') {
                nodes.putIfAbsent(left, new Node(left));
                roots.left = nodes.get(left);
            }

            char right = st.nextToken().charAt(0);

            if(right != '.') {
                nodes.putIfAbsent(right, new Node(right));
                roots.right = nodes.get(right);
            }


        }

        preorderList = new ArrayList<>();
        inorderList = new ArrayList<>();
        postorderList = new ArrayList<>();

        Node root = nodes.get('A');

        preOrder(root);
        inOrder(root);
        postOrder(root);

        StringBuilder sb = new StringBuilder();

        for(char x : preorderList){
            sb.append(x);
        }

        sb.append("\n");

        for(char x : inorderList){
            sb.append(x);
        }

        sb.append("\n");

        for(char x : postorderList){
            sb.append(x);
        }


        System.out.println(sb);

    }

    static void preOrder(Node root){
        if(root == null) return;
        preorderList.add(root.c);
        preOrder(root.left);
        preOrder(root.right);
    }

    static void inOrder(Node root){
        if(root == null) return;
        inOrder(root.left);
        inorderList.add(root.c);
        inOrder(root.right);
    }

    static void postOrder(Node root){
        if(root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        postorderList.add(root.c);
    }

}
