public class Experiment {

    public void runTraversals(Graph g) {

        System.out.println("BFS:");

        long startBfs = System.nanoTime();

        g.bfs(0);

        long endBfs = System.nanoTime();

        System.out.println("BFS Time: " +
                (endBfs - startBfs) + " ns");

        System.out.println("\nDFS:");

        long startDfs = System.nanoTime();

        g.dfs(0);

        long endDfs = System.nanoTime();

        System.out.println("DFS Time: " +
                (endDfs - startDfs) + " ns");

        System.out.println("\nDIJKSTRA:");

        long startDijkstra = System.nanoTime();

        g.dijkstra(0);

        long endDijkstra = System.nanoTime();

        System.out.println("Dijkstra Time: " +
                (endDijkstra - startDijkstra) + " ns");
    }

    public void printResults() {
        System.out.println("Experiments completed.");
    }
}