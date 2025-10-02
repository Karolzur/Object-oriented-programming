import java.util.*;
import java.io.*;

public class PrizeWinnerStore extends ReadingListItemStore {
    public PrizeWinnerStore() {
        super();
    }
    
    public PrizeWinnerStore(String fileName) throws IOException {
        super(fileName);
    }
    
    public PrizeWinnerStore(String fileName, int prefix) throws IOException {
        super(fileName, prefix);
    }
    
    public String getRandomItem(String key) {
        String item = super.getRandomItem(key);
        if (item == null) {
            return null;
        }
        return item + "(prize-winner)";
    }
}
