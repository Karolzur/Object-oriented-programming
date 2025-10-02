import java.util.*;
import java.io.*;

public class ReadingListPlanner {
    private ReadingListItemStore RLIStore;
    private PrizeWinnerStore PWStore;
    private BookStore BStore;
    
    public static void main(String[] args) throws IOException {
        int prefix = 1;
        if (args.length > 1) {
            prefix = Integer.parseInt(args[1]);
        }
        
        ReadingListPlanner RLP;
        
        if(prefix == 1) {
            RLP = new ReadingListPlanner();
        } else {
            RLP = new ReadingListPlanner(prefix);
        }
        
        List<String> ReadingList = RLP.generate(args[0].toLowerCase());

        for(String item : ReadingList) {
            System.out.println(item);
        }
    }
    
    public ReadingListPlanner() throws IOException {
        RLIStore = new ReadingListItemStore("authors.txt");
        PWStore = new PrizeWinnerStore("prize-winners.txt");
        BStore = new BookStore("books.txt");
    }
    
    public ReadingListPlanner(int prefix) throws IOException {
        RLIStore = new ReadingListItemStore("authors.txt", prefix);
        PWStore = new PrizeWinnerStore("prize-winners.txt", prefix);
        BStore = new BookStore("books.txt", prefix);
    }
    
    public List<String> generate(String input) {
        List<String> ReadingList = new ArrayList<String>();
        int count = 0;
        
        for (int j = 0; j < input.length();) {
            String temp = null;
            
            if(count == 0) {
                count++;
                for(int i = input.length(); i>0; i--) {
                    temp = RLIStore.getRandomItem(input.substring(j,i));
                    if (temp != null) {
                        ReadingList.add(temp);
                        j=i;
                        break;
                    }
                }
                
            } else if (count == 1) {
                count++;
                for(int i = input.length(); i>0; i--) {
                    temp = PWStore.getRandomItem(input.substring(j,i));
                    if (temp != null) {
                        ReadingList.add(temp);
                        j=i;
                        break;
                    }   
                }
                
            } else if (count == 2) {
                count++;
                for(int i = input.length(); i>0; i--) {
                    temp = BStore.getRandomItem(input.substring(j,i));
                    if (temp != null) {
                        ReadingList.add(temp);
                        j=i;
                        break;
                    }
                }
                
            }
        }
        return ReadingList;
    } 
    
}
