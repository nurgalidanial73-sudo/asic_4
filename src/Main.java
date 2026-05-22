public class Main {

    public static void main(String[] args) {

        Graph smallGraph = createGraph(10);

        System.out.println("SMALL GRAPH:");

        smallGraph.printGraph();

        Experiment experiment = new Experiment();

        experiment.runTraversals(smallGraph);

        Graph mediumGraph = createGraph(30);

        System.out.println("\nMEDIUM GRAPH:");

        experiment.runTraversals(mediumGraph);

        Graph largeGraph = createGraph(100);

        System.out.println("\nLARGE GRAPH:");

        experiment.runTraversals(largeGraph);
    }

    public static Graph createGraph(int size) {

        Graph graph = new Graph();

        for (int i = 0; i < size; i++) {
            graph.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size - 1; i++) {

            graph.addEdge(i, i + 1, (i + 1) * 2);
        }

        return graph;
    }
}