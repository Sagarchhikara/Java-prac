package graphs;

import java.util.ArrayList;
import java.util.List;

public class graph1 {
    // build unwieghted undirected
    static List<List<Integer>> buildUn(int n,int[][] edges){
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e: edges){
            int u=e[0] ,v=e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return adj;
    }
    // Unwieghted directed
    static List<List<Integer>> builddir(int n,int[][] edges){
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e:edges){
            int u=e[0], v=e[1];
            adj.get(u).add(v);

        }
        return adj;
    }
    // wieghted directed
    static List<List<int[]>> buildWeighted(int n, int[][] edges, boolean directed) {
        List<List<int[]>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            adj.get(u).add(new int[]{v, w});              // {neighbour, weight}
            if (!directed) adj.get(v).add(new int[]{u, w});
        }
        return adj;
    }
    public static void main(String[] args){

    }
}
