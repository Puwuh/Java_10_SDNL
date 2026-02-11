package Minggu_10;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST BFS DENGAN STRUKTUR BARU ===");
        
        System.out.println("\n--- Graph 1 ---");
        Graph graph1 = new Graph();
        
        graph1.addVertex('A');
        graph1.addVertex('B');
        graph1.addVertex('C');
        graph1.addVertex('D');
        graph1.addVertex('E');
        graph1.addVertex('F');

        graph1.addEdge(0, 1); 
        graph1.addEdge(0, 2); 
        graph1.addEdge(1, 3);   
        graph1.addEdge(2, 4); 
        graph1.addEdge(3, 5); 
        graph1.addEdge(4, 5); 
        
        graph1.show();
        graph1.bfs(0); 

        System.out.println("=== SIMPLE GRAPH 2 ===");
        Graph graph2 = new Graph();

        graph2.addVertex('A');
        graph2.addVertex('B');
        graph2.addVertex('C');
        graph2.addVertex('D');
        graph2.addVertex('E');
        graph2.addVertex('F');
        graph2.addVertex('G');
        graph2.addVertex('H');
        graph2.addVertex('I');

        graph2.addEdge(0, 1); 
        graph2.addEdge(1, 5);   
        graph2.addEdge(5, 8); 
        graph2.addEdge(8, 2); 
        graph2.addEdge(2, 4); 
        graph2.addEdge(4, 6); 
        graph2.addEdge(6, 3); 
        graph2.addEdge(3, 7); 

        graph2.show();
        graph2.bfs(0);
    }
}