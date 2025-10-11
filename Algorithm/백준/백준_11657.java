package 백준;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class 백준_11657 {

    public static class Edge{
        int start;
        int end;
        int time;

        public Edge(int start, int end, int time) {
            this.start = start;
            this.end = end;
            this.time = time;
        }
    }

    static int N, M; // 노드의 갯수, 에지 갯수
    static Edge[] edges;
    static long distance[];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        edges = new Edge[M+1];
        distance = new long[N+1];

        Arrays.fill(distance, Integer.MAX_VALUE);

        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int time = Integer.parseInt(st.nextToken());
            edges[i] = new Edge(start, end, time);
        }

        distance[1] = 0;
        for(int i = 1; i < N; i++){
            for(int j = 0; j < M; j++){
                Edge edge = edges[j];
                
                if(distance[edge.start] != Integer.MAX_VALUE  // 방문하지 않은 노드고
                        && distance[edge.end] > distance[edge.start] + edge.time){ // 현재의 시간보다 다른곳을 한번 거쳐서 가는 시간이 짧은 경우
                        distance[edge.end] =  distance[edge.start] + edge.time;
                }
            }
        }
        boolean mCycle = false; // 음수 사이클을 확인하기 위한 변수

        for(int i = 0; i < M; i++){
            Edge edge = edges[i];
            if(distance[edge.start] != Integer.MAX_VALUE  // 방문하지 않은 노드고
                    && distance[edge.end] > distance[edge.start] + edge.time) { // 현재의 시간보다 다른곳을 한번 거쳐서 가는 시간이 짧은 경우
                        mCycle = true;
            }
        }

        if(!mCycle){
            for(int i =2; i <= N; i++){
                if(distance[i] == Integer.MAX_VALUE)
                    System.out.println("-1");
                else
                    System.out.println(distance[i]);
            }
        }else{
            System.out.println("-1");
        }

    }
}
