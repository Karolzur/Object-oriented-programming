import java.util.*;
import java.io.*;

public class ReadingListItemStore {
    private Map<String, List<String>> map;
    
    public ReadingListItemStore() {
        map = new HashMap<>();
    }
    
    public ReadingListItemStore(String fileName) throws IOException {
        map = new HashMap<>();
        try (BufferedReader buff = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = buff.readLine()) != null) {
                line = line.toLowerCase();
                this.put(line.substring(0,1), line);
            }
            buff.close();
            
        } catch (IOException IOE) {
            IOE.printStackTrace();
        }
    }
    
    public ReadingListItemStore(String fileName,int prefix) throws IOException {
        map = new HashMap<>();
        try (BufferedReader buff = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = buff.readLine()) != null) {
                line = line.toLowerCase();
                for(int i = 0; i < prefix; i++) {
                    this.put(line.substring(0,i + 1), line);
                }
            }
            buff.close();
            
        } catch (IOException IOE) {
            IOE.printStackTrace();
        }
    }
    
    public boolean containsKey(String key) {
        return map.containsKey(key.toLowerCase());
    }
    
    public void put (String key, String item) {
        String temp = key.toLowerCase();
        if (!map.containsKey(temp)) {
            map.put(temp, new ArrayList<>());
        }
        map.get(temp).add(item);
    }
    
    public String getRandomItem(String key) {
        String temp = key.toLowerCase();
        if (map.containsKey(temp)) {
            List<String> items = map.get(temp);
            if(items.isEmpty()) {
                return null;
            }
            int randomIndex = new Random().nextInt(items.size());
            String randomItem = items.get(randomIndex);
            return randomItem.replaceAll(key, key.toUpperCase());
        } else {
            return null;
        }
    }
}
