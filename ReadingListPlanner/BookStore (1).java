import java.util.*;
import java.io.*;

public class BookStore extends ReadingListItemStore {
    public BookStore() {
        super();
    }
    
    public BookStore(String fileName) throws IOException {
        super(fileName);
    }

    public BookStore(String fileName, int prefix) throws IOException {
        super(fileName, prefix);
    }
    
    public String getRandomItem(String key) {
        String item = super.getRandomItem(key);
        if (item == null) {
            return null;
        }
        
        int index = item.lastIndexOf(' ');
        int year = Integer.parseInt(item.substring(index + 1));
        
        if (year >= 1990) {
            return item.substring(0, index + 1) + "(contemporary)";
        } else if (year >= 1900 && year < 1990) {
            return item.substring(0, index + 1) + "(modern)";
        }else {
            return item.substring(0, index + 1) + "(classic)";
        }
    }
}
