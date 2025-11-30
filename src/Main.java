public class Main {

    public static void main(String[] args) {
        Graph graph = new Graph();

        System.out.println("1. Adding vertices and edges");
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);
        graph.addVertex(5);

        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);

        System.out.println("1. Added -> " + graph.addEdge(5, 6));

        System.out.println("2. Verification");
        System.out.println("Does the graph have a vertex 3? " + graph.hasVertex(3) + " <-");
        System.out.println("Does the graph have a vertex 10? " + graph.hasVertex(10) + " <-");
        System.out.println("Does the graph have an edge 1-2? " + graph.hasEdge(1, 2) + " <-");
        System.out.println("Does the graph have an edge 1-5? " + graph.hasEdge(1, 5) + " <-");

        System.out.println("3. Removal");
        System.out.println("Remove 3-4 " + graph.removeEdge(3, 4) + " <-");
        System.out.println("Checking 3-4: " + graph.hasEdge(3, 4) + " <-");
        System.out.println("Delete non-existent edge 3-4: " + graph.removeEdge(3, 4) + " <-");

        System.out.println("4. Removing Vertices");
        System.out.println("Remove the 4th vertex: " + graph.removeVertex(4) + " <-");

        System.out.println("Vertex 2 still has edge 4: " + graph.hasEdge(2, 4) + " <-");
    }
}