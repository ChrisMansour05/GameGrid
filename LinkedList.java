public class LinkedList {
    private Node headNode;

    public void addNode(int x, int y) {
       Node newNode = new Node();
       newNode.xPosition =x;
       newNode.yPosition =y;
       newNode.nextNode = headNode;
       headNode = newNode;
    }

    public Node removeNode() {
        if (headNode == null) {
            return null;
        }
        Node temp = headNode;
        headNode = headNode.nextNode;
        return temp;
    }

    public Node getHeadNode(){
        return headNode;
    }


}


