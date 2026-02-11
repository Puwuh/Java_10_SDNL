package Minggu_10;

public class Graph {
    private int maxVertex = 10;
    private Vertex[] vertexList;
    private int[][] adjacencyMatrix;
    private int countVertex = 0;
    
    public Graph() {
        vertexList = new Vertex[maxVertex];
        adjacencyMatrix = new int[maxVertex][maxVertex];
        countVertex = 0;

        for (int i = 0; i < maxVertex; i++) {
            for (int j = 0; j < maxVertex; j++) {
                adjacencyMatrix[i][j] = 0;
            }
        }
    }
    
    public void addVertex(char label) {
        if (countVertex < maxVertex) {
            vertexList[countVertex] = new Vertex(label);
            countVertex++;
        }
    }
    
    public void addEdge(int start, int end) {
        if (start >= 0 && start < countVertex && end >= 0 && end < countVertex) {
            adjacencyMatrix[start][end] = 1;
            adjacencyMatrix[end][start] = 1; 
        }
    }
    
    public void addEdge(int start, int end, int weight) {
        if (start >= 0 && start < countVertex && end >= 0 && end < countVertex) {
            adjacencyMatrix[start][end] = weight;
            adjacencyMatrix[end][start] = weight; 
        }
    }
    
    public void bfs(int seed) {
        for (int i = 0; i < countVertex; i++) {
            vertexList[i].setFlagVisited(false);
        }
        
        Queue queue = new Queue();
        queue.enqueue(seed);
        
        System.out.print("BFS Traversal: ");
        
        while (!queue.isEmpty()) {
            int x = queue.dequeue();

            if (!vertexList[x].isFlagVisited()) {
                System.out.print(vertexList[x].getLabel() + " ");

                vertexList[x].setFlagVisited(true);

                for (int i = 0; i < countVertex; i++) {
                    if (adjacencyMatrix[x][i] != 0 && !vertexList[i].isFlagVisited()) {
                        queue.enqueue(i);
                    }
                }
            }
        }
        System.out.println();
    }
    
    public void show() {
        System.out.println("Adjacency Matrix:");
        System.out.print("  ");
        for (int i = 0; i < countVertex; i++) {
            System.out.print(vertexList[i].getLabel() + " ");
        }
        System.out.println();
        
        for (int i = 0; i < countVertex; i++) {
            System.out.print(vertexList[i].getLabel() + " ");
            for (int j = 0; j < countVertex; j++) {
                System.out.print(adjacencyMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int findVertexIndex(char label) {
        for (int i = 0; i < countVertex; i++) {
            if (vertexList[i].getLabel() == label) {
                return i;
            }
        }
        return -1;
    }
    
    public int getCountVertex() {
        return countVertex;
    }
    
    public Vertex[] getVertexList() {
        return vertexList;
    }
    
    public int[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }
}