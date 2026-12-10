package oy.interact.tira.student.graph;

import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

import oy.interact.tira.student.graph.Edge.EdgeType;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Implementation of the graph data structure and associated algorithms.
 * <p>
 * This abstract class implements the graph data structure and various
 * algorithms like breadth-first search, depth-first search and the Dijkstra
 * path finding algorithm.
 * <p>
 * The class needs your attention, dear student. Implement the methods
 * marked todo in the comments, based on what you have learned about
 * graphs.
 * <p>
 * The Graph as a generic (template) class can use any data types conforming to
 * the Comparable interface.
 * <p>
 * This implementation uses edge lists to store the graph vertices
 * and edges.
 * 
 * @author Antti Juustila
 * @version 1.0
 */
public class Graph<T> {

   /**
    * The edge list of the graph. Select and instantiate
    * a suitable type of Map, depending on application needs.
    */
   private Map<Vertex<T>, List<Edge<T>>> edgeList;
   private Map<Integer, List<Vertex<T>>> vertices;

   /**
    * Constructor instantiates a suitable Map data structure
    * depending on the application requirements.
    */
   public Graph() {
      // Instantiate member variables here
      this.edgeList = new HashMap<Vertex<T>, List<Edge<T>>>();
      this.vertices = new Hashtable<Integer, List<Vertex<T>>>();
   }

   /**
    * Creates a vertex holding the dataItem (node in a vertex) in the graph.
    * Use this method always to add vertices to the graph.
    *
    * Create the vertex object with the data item, then create an empty
    * list of edges, and put the vertex and the empty list to the Map.
    *
    * The newly created vertex must have an empty list of edges.
    * 
    * @param element The data item to put in the vertex of the graph.
    * @return Returns the created vertex, placed in the graph's edge list.
    */

   public Vertex<T> createVertexFor(T element) {

      Vertex<T> elementCreated = new Vertex<>(element);

      int hash = element.hashCode();

      List<Vertex<T>> vertexListForVertices = vertices.get(hash); // For the faster implementation
                                                                  // of getVertexFor

      if (vertexListForVertices == null) {
         vertexListForVertices = new ArrayList<>();
      }
      if (!vertexListForVertices.contains(elementCreated)) {
         vertexListForVertices.add(elementCreated);
      }
      vertices.put(hash, vertexListForVertices); // For the faster implementation of getVertexFor

      edgeList.put(elementCreated, new ArrayList<>());

      return elementCreated; // Return the created Vertex
   }

   /**
    * Get all the vertices of the graph in a Set.
    * 
    * @return A Set with all the vertices of the graph.
    */
   public Set<Vertex<T>> getVertices() {
      return edgeList.keySet();
   }

   /**
    * Adds an edge to the graph. Note that the vertices MUST have been created
    * earlier by calling {@code createVertexFor(T)} and are already in the graph.
    *
    * @param type        The type of the edge, either directed or undirected.
    * @param source      The source vertex of the edge.
    * @param destination The destination vertex of the edge.
    * @param weight      The weight of the edge.
    */
   public void addEdge(Edge.EdgeType type, Vertex<T> source, Vertex<T> destination, double weight) {
      if (source != null && destination != null) {
         edgeList.get(source).add(new Edge<>(source, destination, weight));
         if (type == EdgeType.UNDIRECTED) {
            edgeList.get(destination).add(new Edge<>(destination, source, weight));
         }
      }
   }

   /**
    * Adds a directed edge to the graph. Note that the vertices MUST have been
    * created
    * earlier by calling {@code createVertexFor(T)}.
    *
    * @param source      The source vertex of the edge.
    * @param destination The destination vertex of the edge.
    * @param weight      The weight of the edge.
    */
   public void addDirectedEdge(Vertex<T> source, Vertex<T> destination, double weight) {
      if (source != null && destination != null) {
         edgeList.get(source).add(new Edge<>(source, destination, weight));
      }
   }

   /**
    * Gets the edges of the specified vertex. The vertex must be
    * already in the graph.
    *
    * @param source The vertex edges of which we wish to get.
    * @return Returns the edges of the vertex or an empty list if no edges from the
    *         source.
    */
   public List<Edge<T>> getEdges(Vertex<T> source) {
      if (source != null) {
         return edgeList.get(source);
      }
      return new ArrayList<>();
   }

   /**
    * Gets a vertex for the specified node (contents) in a vertex, if found.
    * If the vertex with the node value is not found, returns null.
    * Use `equals` to search for the element from the vertices.
    *
    * @param element The value of T that is in some Vertex in the graph.
    * @return The vertex containing the node, or null if no vertex contains the
    *         element.
    */
   public Vertex<T> getVertexFor(T element) {

      if (element == null) { // Check if element is null and return null if it is
         return null;
      }

      List<Vertex<T>> list = vertices.get(element.hashCode());
      if (!(list == null)) {
         for (Vertex<T> vertex : list) {
            if (vertex.getElement().equals(element)) {
               return vertex;
            }
         }
      }

      return null;
   }

   /**
    * If target is null, search is done for the whole graph. Otherwise,
    * search MUST be stopped when the target vertex is found.
    *
    * Returns a list of vertices in the order they were met in the graph.
    * If graph is empty, returns an empty list.
    *
    * @param from   The vertex where the search is started from.
    * @param target An optional ending vertex, null if not given.
    * @return Returns all the visited vertices traversed while doing BFS, in order
    *         they were found.
    */
   public List<Vertex<T>> breadthFirstSearch(Vertex<T> from, Vertex<T> target) {

      List<Vertex<T>> visited = new ArrayList<>(); // Keeps track of visited vertices in order.
      Queue<Vertex<T>> queue = new LinkedList<>(); // Queue to use for BFS traversal.

      if (from == null) {
         return visited; // If starting vertex is null, return empty list
      }

      queue.add(from); // Start from the from vertex.
      Set<Vertex<T>> visitedSet = new HashSet<>();
      visitedSet.add(from);

      while (!queue.isEmpty()) {
         Vertex<T> current = queue.poll();
         visited.add(current);

         // If the target is found, stop the search.
         if (target != null && current.equals(target)) {
            return visited;
         }

         // Enqueue neighbors of the current vertex.
         for (Edge<T> edge : edgeList.getOrDefault(current, Collections.emptyList())) {
            Vertex<T> neighbor = edge.getDestination();
            if (!visitedSet.contains(neighbor)) {
               queue.add(neighbor);
               visitedSet.add(neighbor);
            }
         }
      }

      return visited; // Return the visited vertices in BFS order.
   }

   /**
    * Does depth first search (DFS) of the graph starting from a vertex.
    * 
    * If target is null, search is done for the whole graph. Otherwise,
    * search MUST be stopped when the target vertex is found.
    * 
    *
    * @param from   The vertex where the search is started from.
    * @param target An optional ending vertex, null if not given.
    * @return Returns all the visited vertices traversed while doing DFS, or empty
    *         list.
    */
   public List<Vertex<T>> depthFirstSearch(Vertex<T> from, Vertex<T> target) {
      List<Vertex<T>> visitedVertices = new ArrayList<>(); // To store visited vertices in order
      if (from == null) {
         return visitedVertices; // If starting vertex is null, return empty list
      }

      Set<Vertex<T>> visited = new HashSet<>(); // To keep track of visited vertices
      Stack<Vertex<T>> stack = new Stack<>(); // Stack for DFS traversal
      stack.push(from);

      while (!stack.isEmpty()) {
         Vertex<T> current = stack.pop(); // Get the next vertex to process
         if (!visited.contains(current)) {
            visited.add(current);
            visitedVertices.add(current);

            // If we reach the target, stop searching
            if (target != null && current.equals(target)) {
               return visitedVertices;
            }

            // Add all unvisited neighbors to the stack
            List<Edge<T>> edges = edgeList.get(current);
            if (edges != null) {
               for (Edge<T> edge : edges) {
                  Vertex<T> neighbor = edge.getDestination();
                  if (!visited.contains(neighbor)) {
                     stack.push(neighbor);
                  }
               }
            }
         }
      }

      return visitedVertices; // Return all visited vertices
   }

   /**
    * Returns a non-empty list if the graph is disconnected. A disconnected graph
    * is a
    * graph that has separate areas without any connecting edges between them.
    * 
    * If the graph is disconnected, the list contains all the elements _not_
    * visited,
    * doing a breadth first search from the vertex provided as the parameter.
    * If the parameter is null, starts from the first vertice of the graph.
    * 
    * @Param toStartFrom Vertex to start investigating from. If null, start from
    *        the first vertex.
    * @return Returns non-empty list if the graph is disconnected, otherwise list
    *         is empty.
    */
   public List<T> disconnectedVertices(Vertex<T> toStartFrom) {

      List<T> disconnected = new ArrayList<>();// List to store disconnected vertices

      // If the start vertex is null, pick the first vertex from the edgeList
      if (toStartFrom == null) {
         if (edgeList.isEmpty()) {
            return disconnected; // Return empty list if the graph is empty
         }
         toStartFrom = edgeList.keySet().iterator().next(); // Get the first vertex
      }

      // Set to keep track of reachable vertices
      Set<Vertex<T>> reachable = new HashSet<>();

      // Perform DFS (same as above dfs method) to find all reachable vertices
      Stack<Vertex<T>> stack = new Stack<>();
      stack.push(toStartFrom);

      while (!stack.isEmpty()) {
         Vertex<T> current = stack.pop();
         if (!reachable.contains(current)) {
            reachable.add(current);
            List<Edge<T>> edges = edgeList.get(current);
            if (edges != null) {
               for (Edge<T> edge : edges) {
                  Vertex<T> neighbor = edge.getDestination();
                  if (!reachable.contains(neighbor)) {
                     stack.push(neighbor);
                  }
               }
            }
         }
      }

      // Get all vertices in the graph
      Set<Vertex<T>> allVertices = edgeList.keySet();

      // Identify vertices that are not reachable
      for (Vertex<T> vertex : allVertices) {
         if (!reachable.contains(vertex)) {
            disconnected.add(vertex.getElement());
         }
      }

      return disconnected;
   }

   /**
    * Returns true if the graph is disconnected. That means, the graph
    * has areas that can not be reached from the starting vertex.
    *
    * @param toStartFrom The vertex to start the analysis from. Can be null, then
    *                    starts from first vertex.
    * @return True if the graph is disconnected.
    */
   public boolean isDisconnected(Vertex<T> toStartFrom) {
      List<T> disconnectedOrNot = disconnectedVertices(toStartFrom); // Calling disconnectedVertices
                                                                     // method to see if returned list
                                                                     // is empty
                                                                     // e.g. graph is connected

      return !disconnectedOrNot.isEmpty(); // Graph is disconnected if list is not empty
   }

   /**
    * Checks if the graph has cycles.
    * 
    * If the graph is directed, provide true as the parameter, false for
    * undirected graphs.
    * 
    * <p>
    * NB: For this course project it is enough that this method works for
    * connected graphs. It does not need to work on disconnected graphs when
    * starting
    * from the given vertex.
    *
    * @param isDirected If true graph is directed.
    * @param fromVertex Start looking from this vertex. If null, starts from first
    *                   vertex in adjacency list.
    * @return Returns true if the graph has cycles.
    */
   public boolean hasCycles(EdgeType edgeType, Vertex<T> fromVertex) {

      if (isDisconnected(fromVertex)) {
         return false; // If graph is disconnected, the method returns false due to requirements
      }
      // Initialize visited and recursion stack sets for directed graphs
      Set<Vertex<T>> visited = new HashSet<>();
      Set<Vertex<T>> recursionStack = new HashSet<>();

      // If starting vertex is null, pick the first vertex from edgeList
      if (fromVertex == null && !edgeList.isEmpty()) {
         fromVertex = edgeList.keySet().iterator().next();
      }

      if (edgeType == EdgeType.DIRECTED) {
         return hasCyclesDirected(fromVertex, visited, recursionStack);// Call helper method for
                                                                       // directed graph cycle detection
      } else {
         // Undirected graph cycle detection
         return hasCyclesUndirected(fromVertex, visited, null);// Call helper method for
                                                               // undirected graph cycle detection
      }

   }

   // Helper method to detect cycles in an directed graph using DFS.
   private boolean hasCyclesDirected(Vertex<T> current, Set<Vertex<T>> visited, Set<Vertex<T>> recursionStack) {
      visited.add(current);
      recursionStack.add(current);

      for (Edge<T> edge : edgeList.getOrDefault(current, Collections.emptyList())) {
         Vertex<T> neighbor = edge.getDestination();

         if (!visited.contains(neighbor)) {
            if (hasCyclesDirected(neighbor, visited, recursionStack)) {
               return true;
            }
         } else if (recursionStack.contains(neighbor)) {
            return true; // Found a back edge
         }
      }

      recursionStack.remove(current);
      return false;
   }

   // Helper method to detect cycles in an undirected graph using DFS.

   private boolean hasCyclesUndirected(Vertex<T> current, Set<Vertex<T>> visited, Vertex<T> parent) {
      visited.add(current);

      for (Edge<T> edge : edgeList.getOrDefault(current, Collections.emptyList())) {
         Vertex<T> neighbor = edge.getDestination();

         if (!visited.contains(neighbor)) {
            if (hasCyclesUndirected(neighbor, visited, current)) {
               return true;
            }
         } else if (!neighbor.equals(parent)) {
            return true; // Found a cycle
         }
      }

      return false;
   }

   // =====================
   // Dijkstra starts here.
   // =====================

   /**
    * The result of the Dijkstra's search.
    */
   public class DijkstraResult<E> {
      public boolean pathFound = false;
      public List<E> path;
      public int steps = 0;
      public double totalWeigth = 0.0;

      @Override
      public String toString() {
         StringBuilder builder = new StringBuilder();
         builder.append(String.format("Dikstra result:\n- Path found: %s%n", (pathFound ? "yes" : "no")));
         if (pathFound) {
            builder.append(String.format("- steps: %d%n", steps));
            builder.append(String.format("- total edge weights: %.2f%n", totalWeigth));
            if (null != path) {
               builder.append(String.format("- path: %s", path.toString()));
            } else {
               builder.append("Path not found\n");
            }
         }
         return builder.toString();
      }
   }

   /**
    * Finds the shortest path from start to end using Dijkstra's algorithm.
    * 
    * The return value contains information about the result.
    * 
    * @param start The vertex to start from.
    * @param end   The vertex to search the shortest path to.
    * @return An object containing information about the result of the search.
    */
   public DijkstraResult<T> shortestPathDijkstra(Vertex<T> start, Vertex<T> end) {
      DijkstraResult<T> result = new DijkstraResult<>();
      result.pathFound = false;
      result.path = null;
      result.steps = 0;
      result.totalWeigth = 0.0;

      Map<Vertex<T>, Visit<T>> shortestPath = shortestPathsFrom(start); // Call to get the shortest path
      List<Edge<T>> path = route(end, shortestPath);
      if (path.size() != 0) {
         result.pathFound = true;
         List<T> vertices = new ArrayList<>(); // This is the list of vertices in the shortestPath
         vertices.add(start.getElement()); // Add the starting vertex
         for (Edge<T> edge : path) { // Then add all the remaining vertices
            vertices.add(edge.getDestination().getElement());
         }
         result.path = (List<T>) vertices;
         result.totalWeigth = distance(end, shortestPath);
         result.steps = path.size();
      }

      return result;
   }

   /**
    * Finds a route to a destination using paths already constructed.
    * Before calling this method, cal {@link shortestPathsFrom} to construct
    * the paths from the staring vertex of Dijkstra algorithm.
    *
    * A helper method for implementing the Dijkstra algorithm.
    * 
    * @param toDestination The destination vertex to find the route to.
    * @param paths         The paths to search the destination.
    * @return Returns the vertices forming the route to the destination.
    */
   private List<Edge<T>> route(Vertex<T> toDestination, Map<Vertex<T>, Visit<T>> paths) {

      Vertex<T> vertex = toDestination;
      List<Edge<T>> path = new ArrayList<>();

      if (paths.size() == 0) {
         return path;
      }

      Visit<T> visit = paths.get(vertex);
      while (visit.type != Visit.Type.START) {
         path.add(0, visit.edge);
         vertex = visit.edge.getSource();
         visit = paths.get(vertex);
      }

      return path;
   }

   /**
    * Finds the shortest paths in the graph from the starting vertex.
    *
    * In doing Dijkstra, first call this method, then call {@link route}
    * with the paths collected using this method, to get the shortest path to the
    * destination.
    *
    * @param start The starting vertex for the path searching.
    * @return Returns the visits from the starting vertex.
    * @see oy.tol.tira.graph.Graph#route(Vertex, Map)
    */
   private Map<Vertex<T>, Visit<T>> shortestPathsFrom(Vertex<T> start) {
      Visit<T> startVisit = new Visit<>();
      startVisit.type = Visit.Type.START;
      Map<Vertex<T>, Visit<T>> paths = new HashMap<>(); // The result returned from this function; shortest paths from
                                                        // start

      // First insert the starting visiting edge to the path.
      paths.put(start, startVisit);

      // Create a priority queue sorting the vertices in the order of path distances
      // from the vertex.
      PriorityQueue<Vertex<T>> priorityQueue = new PriorityQueue<>(new DistanceComparator<>(new Graph<>(), paths));
      // When we push vertices in the priority queue, they are then automatically
      // arranged in the order of path distance (length).
      priorityQueue.add(start);

      // Start from the starting vertex already in the queue.
      while (!priorityQueue.isEmpty()) { // While there are vertices in the queue.
         Vertex<T> currentVertex = priorityQueue.poll(); // Take the vertice having the shortest distance out.
         List<Edge<T>> edges = edgeList.get(currentVertex); // Get the edges of this vertex
         for (Edge<T> edge : edges) { // For each edge...
            Vertex<T> destination = edge.getDestination();
            double weight = edge.getWeigth();
            // If the edge's destination has not yet been added to paths _or_
            // the distance of the vertex path + current edge's length is _smaller_ than the
            // distance of the
            // edge's destination's paths, then add the edge's destination to the paths as
            // an edge type visit
            // and push the edge's destination to the priority queue.
            if (!paths.containsKey(destination) ||
                  distance(currentVertex, paths) + weight < distance(destination, paths)) {

               // Update the visit for the destination vertex.
               Visit<T> visit = new Visit<>(Visit.Type.EDGE, edge);
               paths.put(destination, visit);

               // Add the destination to the priority queue for further exploration.
               if (!priorityQueue.contains(destination)) {
                  priorityQueue.add(destination);
               }
            }
         }
      }
      return paths;
   }

   // Calculates the distance to destination using given paths.
   public double distance(Vertex<T> toDestination, Map<Vertex<T>, Visit<T>> paths) {
      List<Edge<T>> path = route(toDestination, paths);
      double totalDistance = 0.0;
      for (Edge<T> edge : path) {
         totalDistance += edge.getWeigth();
      }
      return totalDistance;
   }

   // OPTIONAL task in the course!
   /**
    * Do a breadth-first-search on the graph and export vertices and edges to a dot
    * file
    *
    * Note that if the graph is disconnected, you must check if some vertices
    * were not visited and continue the BFS until _all_ vertices have been visited.
    * Otherwise, part of the graph is missing from the output file.
    *
    * The simplest way to do this is to first start from the given vertex, do
    * the BFS saving data to dot file. Then, after this loop, get the disconnected
    * vertices starting from
    * the starting vertex by calling disconnectedVertices(from). If there are not
    * visited vertices,
    * then pick one of the non visited vertices to be the new starting vertex
    * (from).
    * Repeat this until all vertices have been visited. Basically you need an outer
    * loop repeating
    * the BFS in the inner loop, and the outer loop stops when all vertices have
    * been visited.
    *
    * @param from           Start the BFS from this vertex.
    * @param outputFileName Write the dot to this text file.
    * @throws IOException If something goes wrong with file operations.
    */
   public void toDotBFS(Vertex<T> from, String outputFileName) throws IOException {
      // TEACHER: remove this implementation before giving code to students.
      BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName, StandardCharsets.UTF_8));
      writer.write("digraph \"CoderFriends\" {\n");
      writer.write("   node [shape=circle, style=\"rounded,filled\"]\n");
      writer.write("   beautify=true\n");
      writer.write("   overlap=\"scale\"\n");

      // OPTIONAL!!!

      writer.write("\n}\n");
      writer.flush();
      writer.close();
   }

   // STUDENTS: Uncomment the code below and use it as a sample on how
   // to interate over vertices and edges in one situation.
   // If you use some other name for your edge list than edgeList, then
   // rename that in the code below! Otherwise you will have compiler errors.
   /**
    * Provides a string representation of the graph, printing out the vertices and
    * edges.
    * <p>
    * Quite useful if you need to debug issues with algorithms. You can see is the
    * graph
    * what it is supposed to be like.
    * <p>
    * Simple graph as a string would look like this:<br/>
    * 
    * <pre>
    * Created simple undirected graph where integers are vertice values:
    * [1] -> [ 2 ]
    * [2] -> [ 1, 3, 4, 5 ]
    * [3] -> [ 2, 4, 5 ]
    * [4] -> [ 2, 3, 5 ]
    * [5] -> [ 2, 3, 4 ]
    * </pre>
    * 
    * @return The graph as a string.
    */
   @Override
   public String toString() {

      StringBuilder output = new StringBuilder();
      for (Map.Entry<Vertex<T>, List<Edge<T>>> entry : edgeList.entrySet()) {
         output.append("[");
         output.append(entry.getKey().toString());
         output.append("] -> [ ");
         int counter = 0;
         int count = entry.getValue().size();
         for (Edge<T> edge : entry.getValue()) {
            output.append(edge.getDestination().toString());
            if (counter < count - 1) {
               output.append(", ");
            }
            counter++;
         }
         output.append(" ]\n");
      }
      return output.toString();
   }
}
