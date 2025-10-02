import java.io.*;

public class CardInputStream extends InputStream {
    BufferedReader BR;
    
    public CardInputStream(InputStream input) {
        BR = new BufferedReader(new InputStreamReader(input));
    }
    
    public int read() throws IOException {
        return 0;
    }
    
    public void close() throws IOException {
        BR.close();
    }
    
    public Card readCard() throws IOException {
        String tag = BR.readLine();
        if (tag.equals("CARD")) {
            long id = Long.parseLong(BR.readLine());
            String name = BR.readLine();
            Rank rank = Rank.valueOf(BR.readLine());
            long price = Long.parseLong(BR.readLine());
            return new Card(id, name, rank);
        }
        return null;
    }
    
    public String readResponse() throws IOException {
        return BR.readLine();
    }  
}
