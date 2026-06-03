import java.util.Comparator;
import java.util.PriorityQueue;

public class PrimAndProperTree {

  public static WeightedGraph primPrune(WeightedGraph graph, int start) {
    class Branch {
      int vStart, vEnd, weight;

      public Branch(int vStart, int vEnd, int weight) {
        this.vStart = vStart;
        this.vEnd = vEnd;
        this.weight = weight;
      }
    }

    WeightedGraph mst = new WeightedGraph();
    int size = graph.getSize();
    boolean[] visited = new boolean[size];

    PriorityQueue<Branch> queue = new PriorityQueue<>(Comparator.comparingInt(branch -> branch.weight));

    visited[start] = true;
    // Add all edges from the starting vertex to the queue
    for (WeightedGraph.Edge edge : graph.getNeighbors(start)) {
      queue.add(new Branch(start, edge.vertex, edge.weight));
    }

    while (!queue.isEmpty()) {
      // check next edge in queue
      Branch currentNode = queue.poll();
      // Skip if the vertex is already visited
      if (visited[currentNode.vEnd]) {
        continue;
      }
      // Add the edge to the MST
      mst.addUndirectedEdge(currentNode.vStart, currentNode.vEnd, currentNode.weight);
      visited[currentNode.vEnd] = true;

      // Add all edges from the newly added vertex to the queue
      for (WeightedGraph.Edge edge : graph.getNeighbors(currentNode.vEnd)) {
        if (!visited[edge.vertex]) {
          queue.add(new Branch(currentNode.vEnd, edge.vertex, edge.weight));
        }
      }
    }
    return mst;
  }

  public static void main(String[] args) {
    WeightedGraph graph = new WeightedGraph();

    for (int i = 0; i < 10; i++) {
      graph.addVertex(i);
    }

    graph.addUndirectedEdge(0, 1, 19);
    graph.addUndirectedEdge(1, 2, 17);
    graph.addUndirectedEdge(2, 3, 20);
    graph.addUndirectedEdge(3, 4, 5);
    graph.addUndirectedEdge(4, 5, 5);
    graph.addUndirectedEdge(5, 6, 14);
    graph.addUndirectedEdge(6, 7, 8);
    graph.addUndirectedEdge(7, 8, 15);
    graph.addUndirectedEdge(8, 9, 4);
    graph.addUndirectedEdge(9, 4, 2);
    graph.addUndirectedEdge(9, 5, 1);
    graph.addUndirectedEdge(8, 6, 14);
    graph.addUndirectedEdge(7, 0, 8);
    graph.addUndirectedEdge(6, 0, 12);
    graph.addUndirectedEdge(6, 1, 4);
    graph.addUndirectedEdge(6, 2, 3);
    graph.addUndirectedEdge(5, 1, 19);
    graph.addUndirectedEdge(5, 2, 18);
    graph.addUndirectedEdge(5, 3, 20);

    System.out.println("Original Graph:");
    graph.printGraph();
    System.out.println("Total Weight: " + graph.getTotalWeight());
    System.out.println();

    graph = primPrune(graph, 0);

    System.out.println("MST:");
    graph.printGraph();
    System.out.println("Total Weight: " + graph.getTotalWeight());
  }
}