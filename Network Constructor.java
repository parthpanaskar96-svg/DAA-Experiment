import java.util.*;

class Edge {
    int u, v, w;
    Edge(int u, int v, int w) { this.u = u; this.v = v; this.w = w; }
}

class DSU {
    int[] parent;
    DSU(int n) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }
    int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }
    void union(int x, int y) { parent[find(x)] = find(y); }
}

public class NetworkConstructor {
    public static void main(String[] args) {
        int V = 5; // Number of nodes in the network
        List<Edge> edges = Arrays.asList(
            new Edge(0, 1, 10), new Edge(0, 2, 6), new Edge(0, 3, 5),
            new Edge(1, 3, 15), new Edge(2, 3, 4)
        );

        // Sort edges by weight (ascending)
        edges.sort((e1, e2) -> e1.w - e2.w);

        DSU dsu = new DSU(V);
        List<Edge> mst = new ArrayList<>();
        for (Edge e : edges) {
            if (dsu.find(e.u) != dsu.find(e.v)) {
                mst.add(e);
                dsu.union(e.u, e.v);
            }
            if (mst.size() == V - 1) break; // Minimum spanning tree complete
        }

        System.out.println("Network edges for minimum cost:");
        for (Edge e : mst)
            System.out.println("Node " + e.u + " - Node " + e.v + " : Cost = " + e.w);
    }
}
