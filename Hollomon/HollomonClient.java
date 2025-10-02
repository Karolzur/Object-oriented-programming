import java.io.*;
import java.util.*;
import java.net.*;

public class HollomonClient {
    String server;
    int port;
    Socket socket;
    InputStream is;
    OutputStream os;
    BufferedReader BR;
    BufferedWriter BW;
    CardInputStream cardInput;

    public HollomonClient(String server, int port) {
        this.server = server;
        this.port = port;
    }
    
    public long getCredits() throws IOException {
        String command = "CREDITS" + "\n";
        BW.write(command);
        BW.flush();
        Long credits = Long.parseLong(BR.readLine());
        String response = BR.readLine();
        
        if (response.equals("OK")) {
            return credits;
        }
        
       return 0;
    }
    
    public List<Card> getCards() throws IOException {
        String command = "CARDS" + "\n";
        BW.write(command);
        BW.flush();
        List<Card> cards = new ArrayList<Card>();
        Card c = cardInput.readCard();
        while (c != null) {
            cards.add(c);
            c = cardInput.readCard();
        }
        Collections.sort(cards);
        return cards;
        
    }
    
    public List<Card> getOffers() throws IOException {
        String command = "OFFERS" + "\n";
        BW.write(command);
        BW.flush();
        List<Card> cards = new ArrayList<Card>();
        Card c = cardInput.readCard();
        while (c != null) {
            cards.add(c);
            c = cardInput.readCard();
        }
        Collections.sort(cards);
        return cards;
    }
    
    public boolean buyCard(Card card) throws IOException {
        String command = "BUY " + card.getID() + "\n";
        if (getCredits() < card.getPrice()) {
            return false;
        }
        
        BW.write(command);
        BW.flush();
        
        String response = BR.readLine();
        if (response.equals("OK")) {
            return true;
        } 
        return false;

    }
    
    public boolean sellCard(Card card, long price) throws IOException {
        String command = "SELL " + card.getID() + " " + price + "\n";
        BW.write(command);
        BW.flush();
        
        String response = BR.readLine();
        if (response.equals("OK")) {
            return true;
        } else if (response.equals("ERROR")) {
            return false;
        }
        return false;
    }
    
    public List<Card> login(String username, String password) throws Exception {
        try {
            socket = new Socket(server, port);
            is = socket.getInputStream();
            os = socket.getOutputStream(); 
            BR = new BufferedReader(new InputStreamReader(is));
            BW = new BufferedWriter(new OutputStreamWriter(os));
            cardInput = new CardInputStream(is);
            
            List<Card> cards = new ArrayList<Card>();
            String user = username.toLowerCase() + "\n";
            String pass = password + "\n";
            
            BW.write(user);
            BW.write(pass);
            BW.flush();
            
            String serverResponse = BR.readLine();
            if (serverResponse.equals("User " + username + " logged in successfully.")) {
                Card c = cardInput.readCard();
                while (c != null) {
                    cards.add(c);
                    c = cardInput.readCard();
                }
                Collections.sort(cards);
                return cards;
            } else {
                return null;
            }
            
        
        } catch (UnknownHostException u) {
            System.out.println("Connection failed");
            u.printStackTrace();
            return null;
        }
    }

    
    public void close() throws IOException {
        if (socket != null) {
            try {
                socket.close();
                os.close();
                is.close();
                BR.close();
                BW.close();
            
            } catch (IOException e) {
                e.printStackTrace();
        }
        }
    }
}
