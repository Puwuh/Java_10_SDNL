package Minggu_10;

public class Vertex {
    private char label;
    private boolean flagVisited;
    
    public Vertex(char label) {
        this.label = label;
        this.flagVisited = false;
    }
    
    public char getLabel() {
        return label;
    }
    
    public void setFlagVisited(boolean flagVisited) {
        this.flagVisited = flagVisited;
    }
    
        public boolean isFlagVisited() {
        return flagVisited;
    }
}