import java.util.*;

public class BFS {

    public static void main(String[] args){

        ArrayList<Integer>[] graph =
                new ArrayList[4];

        for(int i=0;i<4;i++)
            graph[i]=new ArrayList<>();

        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);

        Queue<Integer> q =
                new LinkedList<>();

        boolean[] visited =
                new boolean[4];

        q.add(0);
        visited[0]=true;

        while(!q.isEmpty()){

            int v=q.poll();

            System.out.print(v+" ");

            for(int n:graph[v]){

                if(!visited[n]){

                    visited[n]=true;
                    q.add(n);
                }
            }
        }
    }
}