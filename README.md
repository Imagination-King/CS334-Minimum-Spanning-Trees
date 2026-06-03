# CS334-Minimum-Spanning-Trees

This repository contains two Java files, one defining a weighted graph and its relevant methods, and the other, implementing and testing Prim's Minimum Spanning Tree Algorithm. I have also provided a copy of the output from Prim's algorithm, and a short write-up reflecting on the assignment. Below you can find the original assignment instructions.

## Original Assignment Instructions

Implement a minimum spanning tree algorithm: either Kruskal's or Prim's algorithm.

### Requirements
Choose one algorithm to implement:

Kruskal's Algorithm: 
1. Sort edges by weight 
2. Use Union-Find (disjoint set) to detect cycles 
3. Add edges that don't create cycles

Prim's Algorithm: 
1. Start from an arbitrary vertex 
2. Use a priority queue to select minimum weight edges 
3. Grow the MST one vertex at a time

### Implementation Details
Work with weighted, undirected graphs
- If implementing Kruskal's, you must implement Union-Find from scratch
- If implementing Prim's, use a priority queue (can use standard library)
- Return the MST as a list of edges and the total weight

### Testing
Create test cases with: 
1. A small weighted graph (at least 8-10 vertices) 
2. Verify your MST has n-1 edges for n vertices 
3. Verify the MST is connected 
4. Calculate and display the total weight 
5. Compare your result to a hand-calculated MST

### Visualization
Print the MST showing which edges were selected and in what order.

### Deliverable
- Source code with clear comments
- Test output showing MST construction step-by-step
- Writeup (1-2 paragraphs) explaining your algorithm choice and verifying correctness