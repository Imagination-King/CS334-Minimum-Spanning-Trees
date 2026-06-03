import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeightedGraph {
  private Map<Integer, List<Edge>> adjacencyList = new HashMap<>();

  static class Edge {
    int vertex;
    int weight;

    public Edge(int vertex, int weight) {
      this.vertex = vertex;
      this.weight = weight;
    }
  }

  public void addVertex(int vertex) {
    adjacencyList.put(vertex, new ArrayList<>());
  }

  private void addEdge(int vStart, int vEnd, int weight) {
    adjacencyList.putIfAbsent(vStart, new ArrayList<>());
    adjacencyList.get(vStart).add(new Edge(vEnd, weight));
  }

  public void addUndirectedEdge(int vStart, int vEnd, int weight) {
    addEdge(vStart, vEnd, weight);
    addEdge(vEnd, vStart, weight);
  }

  private void removeEdge(int vStart, int vEnd) {
    adjacencyList.get(vStart).removeIf(edge -> edge.vertex == vEnd);
  }

  public void removeUndirectedEdge(int vStart, int vEnd) {
    removeEdge(vStart, vEnd);
    removeEdge(vEnd, vStart);
  }

  public boolean hasEdge(int vStart, int vEnd) {
    return adjacencyList.get(vStart).stream().anyMatch(edge -> edge.vertex == vEnd);
  }

  public List<Edge> getNeighbors(int vertex) {
    return adjacencyList.get(vertex);
  }

  public void printGraph() {
    for (Map.Entry<Integer, List<Edge>> entry : adjacencyList.entrySet()) {
      int vertex = entry.getKey();
      List<Edge> edges = entry.getValue();
      System.out.print(vertex + ": ");
      for (Edge edge : edges) {
        System.out.print(edge.vertex + "(" + edge.weight + ") ");
      }
      System.out.println();
    }
  }

  private int getDegree(int vertex) {
    return adjacencyList.getOrDefault(vertex, List.of()).size();
  }

  public int getSize() {
    return adjacencyList.size();
  }

  public boolean justEnoughEdges() {
    int numVertices = adjacencyList.size();
    int numEdges = 0;
    for (List<WeightedGraph.Edge> edges : adjacencyList.values()) {
      numEdges += edges.size();
    }
    // Each edge is counted twice in an undirected graph
    return numEdges / 2 == numVertices - 1;
  }

  // This doesn't work, and I didn't end up using it anyway, but I left it here for reference
  // public boolean isSpanningTree() {
  //   int n = adjacencyList.size();
  //   boolean[] visited = new boolean[n];

  //   if (adjacencyList.isEmpty())
  //     return false;

  //   int current = findLeaf();
  //   if (current == -1)
  //     return false; // No leaf node found

  //   int prev = -1;

  //   while (true) {
  //     if (visited[current])
  //       return false; // Cycle detected
  //     visited[current] = true; // Mark current vertex as visited

  //     // Check if more than 2 edges
  //     if (getDegree(current) > 2)
  //       return false;

  //     // Find next unvisited neighbor
  //     int next = -1;
  //     for (Edge edge : adjacencyList.get(current)) {
  //       if (edge.vertex != prev) {
  //         next = edge.vertex;
  //         break;
  //       }
  //     }

  //     if (next == -1)
  //       break; // Another leaf node found
  //     prev = current;
  //     current = next;
  //   }

  //   // Check if all vertices visited
  //   for (boolean v : visited) {
  //     if (!v)
  //       return false;
  //   }
  //   return true;
  // }

  private int findLeaf() {
    for (int v : adjacencyList.keySet()) {
      if (adjacencyList.get(v).size() == 1) {
        return v;
      }
    }
    return -1; // No leaf found
  }

  public int getTotalWeight() {
    int totalWeight = 0;
    for (List<Edge> edges : adjacencyList.values()) {
      for (Edge edge : edges) {
        totalWeight += edge.weight;
      }
    }
    // Each edge is counted twice in an undirected graph
    return totalWeight / 2;
  }
}