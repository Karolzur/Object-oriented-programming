import java.util.Objects;

public class Card implements Comparable<Card>{
    long id;
    String name;
    Rank rank;
    long price;
    
    public Card(long id, String name, Rank rank) {
        this.id = id;
        this.name = name;
        this.rank = rank;
        this.price = 0;
    }
    
    public long getID() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public Rank getRank() {
        return rank;
    }
    
    public long getPrice() {
        return price;
    }
    
    public String toString() {
        return getID() + getName() + getRank();
    }
    
    public boolean equals(Object o) {
       if (o == null) return false;
       if (this.getClass() != o.getClass()) return false;
       Card c = (Card) o;
       return id == c.id;
    }
    
    public int compareTo(Card c) {
        int Rcompare = rank.compareTo(c.rank);
        
        if (Rcompare != 0) {
            return Rcompare;
        }
        
        int Ncompare = name.compareTo(c.name);
        
        if (Ncompare != 0) {
            return Ncompare;
        }
        
        return Long.compare(id, c.id);
    }
    
    public int hashCode() {
        return java.util.Objects.hash(id);
    }
    
    
    
}
