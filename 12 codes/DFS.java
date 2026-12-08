import java.util.*;

public class DFS {

    static ArrayList<Integer>[] graph;

    static void dfs(int v,
                    boolean[] visited){

        visited[v]=true;

        System.out.print(v+" ");

        for(int n: graph[v]){

            if(!visited[n])
                dfs(n,visited);
        }
    }

    public static void main(String[] args){

        graph =
                new ArrayList[4];

        for(int i=0;i<4;i++)
            graph[i]=new ArrayList<>();

        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);

        dfs(0,new boolean[4]);
    }
}