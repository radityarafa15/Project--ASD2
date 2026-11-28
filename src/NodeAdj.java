public class NodeAdj {
    int index;
    NodeAdj next;

    public NodeAdj(int index) {
        this.index = index;
        this.next = null;
    }

    public int getIndex() { 
        return index; 
    }
    public NodeAdj getNext() { 
        return next; 
    }
}
