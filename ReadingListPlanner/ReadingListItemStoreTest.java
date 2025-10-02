import java.util.*;
import java.io.*;

public class ReadingListItemStoreTest {
    public static void main(String[] args) {
        ReadingListItemStore RLIStore = new ReadingListItemStore();
        RLIStore.put("a", "Allen Ginsburg");
        RLIStore.put("be", "Ben Jonson");
        RLIStore.put("be", "Beryl BainBridge");
        RLIStore.put("a", "Anne Bronte");
        ReadingListItemStore RLIStore2 = new ReadingListItemStore();
        RLIStore2.put("A", "Allen Ginsburg");
        
        String temp = RLIStore.getRandomItem("be");
        System.out.println(temp);

    }
}
