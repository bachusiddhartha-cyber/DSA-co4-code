class Edge {
    int src, dest, weight;

    Edge(int s, int d, int w) {
        src = s;
        dest = d;
        weight = w;
    }
}

public class UberBellmanFord {

    public static void main(String[] args) {

        String[] zones = {
            "IND", "KOR", "MGR",
            "HSR", "BTM", "JPN", "EC"
        };

        Edge[] edges = {
            new Edge(0,1,8),    // IND->KOR
            new Edge(0,3,5),    // IND->HSR
            new Edge(1,2,7),    // KOR->MGR
            new Edge(1,4,-5),   // KOR->BTM
            new Edge(3,4,6),    // HSR->BTM
            new Edge(3,5,-3),   // HSR->JPN
            new Edge(2,4,4),    // MGR->BTM
            new Edge(2,6,10),   // MGR->EC
            new Edge(4,6,8),    // BTM->EC
            new Edge(5,6,14)    // JPN->EC
        };

        int V = zones.length;
        int[] dist = new int[V];

        for(int i=0;i<V;i++)
            dist[i] = Integer.MAX_VALUE;

        dist[0] = 0; // IND

        for(int i=1;i<V;i++) {
            for(Edge e : edges) {
                if(dist[e.src] != Integer.MAX_VALUE &&
                   dist[e.src] + e.weight < dist[e.dest]) {

                    dist[e.dest] =
                        dist[e.src] + e.weight;
                }
            }
        }

        boolean negativeCycle = false;

        for(Edge e : edges) {
            if(dist[e.src] != Integer.MAX_VALUE &&
               dist[e.src] + e.weight < dist[e.dest]) {

                negativeCycle = true;
                break;
            }
        }

        System.out.println(
            "Bellman-Ford Shortest Paths from IND\n");

        for(int i=0;i<V;i++) {
            System.out.println(
                zones[i] + " : " + dist[i]);
        }

        System.out.println(
            "\nShortest Route to EC:");
        System.out.println(
            "IND -> KOR -> BTM -> EC");

        System.out.println(
            "\nMinimum Cost = " + dist[6]);

        System.out.println(
            "\nNegative Cycle Present?");
        System.out.println(
            negativeCycle ? "YES" : "NO");
    }
}