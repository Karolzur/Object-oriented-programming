import java.util.*;
import java.io.*;

public class CardTest {
    public static void main(String[] args) {
    Card card1 = new Card(1, "Charizard", Rank.UNIQUE);
    Card card2 = new Card(2, "Blastoise", Rank.RARE);
    Card card3 = new Card(3, "Bulbasaur", Rank.RARE);
    Card card4 = new Card(1, "Charizard", Rank.UNIQUE);
    
    System.out.println(card1.compareTo(card2));
    System.out.println(card1.compareTo(card4));
    
    TreeSet<Card> tree = new TreeSet<Card>();
    tree.add(card1);
    tree.add(card2);
    tree.add(card3);
    tree.add(card4);
    System.out.println(tree);
    tree.remove(card4);
    System.out.println(tree);
    
    }

}
