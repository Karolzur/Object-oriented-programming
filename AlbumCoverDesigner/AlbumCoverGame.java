import java.util.Random;
public class AlbumCoverGame {
    LineUp solution;
    LinkedList linkedlist = new LinkedList();
    
    public AlbumCoverGame(LineUp solution) {
        this.solution = solution;
    }
    
    public AlbumCoverGame() {
        Random random = new Random();
        String chars = "ABCDEFGHI";
        char[] lu = new char[6];
        for(int i = 0; i < 6; i++) {
            lu[i] = chars.charAt(random.nextInt(6));
        }
    solution = new LineUp(lu);
  
    }
    
    public boolean testDraftCover(LineUp lineup) {
        DraftCover DC = new DraftCover(lineup, solution);
        linkedlist.add(DC);
        if (DC.isCorrect()) {
            return true;
        }else {
            return false;
        }
    }
    
    public String getPreviousDraftCovers() {
        Node LLNode = linkedlist.getHead();

        if (LLNode == null) {
            return null;
        }else {
            LinkedList Attempts = new LinkedList();
            String SLLNode = LLNode.value.toString();
            LLNode = LLNode.getNext();
            
            while(LLNode != null) {
                Attempts.add(LLNode.value);
                SLLNode = LLNode.value.toString() + "\n" + SLLNode;
                LLNode = LLNode.getNext();
            }
            
        return SLLNode;
        }
    }
    
    public LineUp getSolution() {
        return solution;
    }
}

class LinkedList {
    Node head;
    
    public void add(DraftCover value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        }else {
            Node cursor = head;
                while (cursor.getNext() != null) {
                    cursor = cursor.getNext();
                }
            cursor.next = newNode;
        }
            
    }
    
    public Node getHead() { return head; }

}

class Node {
    DraftCover value;
    Node next;
    
    public Node(DraftCover value) {
        this.value = value;
    }
    
    public DraftCover getValue() { return value; }
    
    public Node getNext() { return next; }
}



