package 백준;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class 자바_1219 {

    public static class Edge{
        int to;
        int cost;

        public Edge(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    static ArrayDeque<Edge>[] adjList;
    static int N, M, start, end;
    static long[] dist;
    static int[] money;
    static boolean[] visited;
    static boolean[] infinitProfit;


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        start = Integer.parseInt(st.nextToken());
        end = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        adjList = new ArrayDeque[N];
        money = new int[N];
        dist = new long[N];
        visited = new boolean[N];
        infinitProfit = new boolean[N];
        
        for(int i = 0; i < N; i++){
            adjList[i] = new ArrayDeque<>();
        }

        Arrays.fill(dist, Long.MIN_VALUE);

        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            int n_start = Integer.parseInt(st.nextToken());
            int n_to = Integer.parseInt(st.nextToken());
            int n_weight = Integer.parseInt(st.nextToken());
            
            adjList[n_start].add(new Edge(n_to, n_weight));
        }

        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < N; i++){
            money[i] = Integer.parseInt(st.nextToken());
        }

        dist[start] = money[start];

        // 벨만 포드 알고리즘 N-1번 수행

        for(int i = 0; i < N -1; i++){
            for(int u = 0; u < N; u++){
                if(dist[u] == Long.MIN_VALUE) continue;
                for(Edge e : adjList[u]){
                    int v = e.to;
                    int cost = e.cost;
                    if(dist[v] < dist[u] - cost + money[v]) // “u에 도달했을 때 가진 돈으로 v로 이동해 비용을 지불하고, v에 도착해서 돈을 벌었을 때, 그 결과가 현재 기록된 v에서의 최대 수익보다 크면 갱신하자”
                        dist[v] = dist[u] - cost + money[v];
                }
            }
        }

        // N번째 라운드에서 수행 시 -> 갱신된다면 무한 이득 가능성을 체크하기 위한 부분
        for(int u = 0; u < N; u++){
            if(dist[u] == Long.MIN_VALUE) continue;
            for(Edge e : adjList[u]){
                int v = e.to;
                int cost = e.cost;

                if(dist[v] < dist[u] - cost + money[v]){
                    dfs(v); // 이 노드에서 도달 가능한 부분에 infinitProfit을 표시한다ㅏ.
                }
            }
        }

        if(dist[end] == Long.MIN_VALUE){
            System.out.print("gg");
        }else if(infinitProfit[end]){
            System.out.print("Gee");
        }else{
            System.out.print(dist[end]);
        }
    }

    static void dfs(int node){
        if(infinitProfit[node]) return;
        infinitProfit[node] = true;
        for(Edge e : adjList[node]){
            dfs(e.to);
        }
    }
}


/*
* // 벨만-포드 N-1번
        for (int i = 0; i < N - 1; i++) {
            for (int u = 0; u < N; u++) {
                if (dist[u] == Long.MIN_VALUE) continue;
                for (Edge e : adjList[u]) {
                    int v = e.to;
                    int cost = e.cost;
                    if (dist[v] < dist[u] - cost + money[v]) {
                        dist[v] = dist[u] - cost + money[v];
                    }
                }
            }
        }

        // N번째 라운드에서 갱신되는 노드들 → 무한 이득 가능성
        for (int u = 0; u < N; u++) {
            if (dist[u] == Long.MIN_VALUE) continue;
            for (Edge e : adjList[u]) {
                int v = e.to;
                int cost = e.cost;
                if (dist[v] < dist[u] - cost + money[v]) {
                    dfs(v); // 이 노드에서 도달 가능한 곳에 infiniteProfit 표시
                }
            }
        }

        if (dist[end] == Long.MIN_VALUE) {
            System.out.println("gg");
        } else if (infiniteProfit[end]) {
            System.out.println("Gee");
        } else {
            System.out.println(dist[end]);
        }
    }

    static void dfs(int node) {
        if (infiniteProfit[node]) return;
        infiniteProfit[node] = true;
        for (Edge e : adjList[node]) {
            dfs(e.to);
        }
    }
*
* */