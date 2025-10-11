package 백준;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class 백준_1854 {

    static int N, M, K;
    static List<Node>[] adjList;
    static PriorityQueue<Integer>[] dist;

    static class Node implements Comparable<Node> {
        int vertex;
        int weight;

        public Node(int vertex, int weight) {
            this.vertex = vertex;
            this.weight = weight;
        }

        @Override
        public int compareTo(Node o) {
            return this.weight - o.weight;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());  // 정점 수
        M = Integer.parseInt(st.nextToken());  // 간선 수
        K = Integer.parseInt(st.nextToken());  // K번째 최단 경로

        // 인접 리스트 초기화
        adjList = new ArrayList[N + 1];
        dist = new PriorityQueue[N + 1];

        for (int i = 1; i <= N; i++) {
            adjList[i] = new ArrayList<>();
            dist[i] = new PriorityQueue<>(K, Comparator.reverseOrder()); // 최대힙
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());
            adjList[from].add(new Node(to, weight));
        }

        // 다익스트라 변형 시작
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(1, 0));
        dist[1].offer(0);

        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            for (Node next : adjList[curr.vertex]) {
                int newWeight = curr.weight + next.weight;

                if (dist[next.vertex].size() < K) {
                    dist[next.vertex].offer(newWeight);
                    pq.offer(new Node(next.vertex, newWeight));
                } else if (dist[next.vertex].peek() > newWeight) {
                    dist[next.vertex].poll();
                    dist[next.vertex].offer(newWeight);
                    pq.offer(new Node(next.vertex, newWeight));
                }
            }
        }

        // 결과 출력
        for (int i = 1; i <= N; i++) {
            if (dist[i].size() < K) {
                System.out.println(-1);
            } else {
                System.out.println(dist[i].peek());
            }
        }
    }
}