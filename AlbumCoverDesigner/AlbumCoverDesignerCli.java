import java.util.Scanner;
public class AlbumCoverDesignerCli {
    public static void main(String[] args) {
        AlbumCoverGame ACG = new AlbumCoverGame();
            playGame(ACG);
    }
    
    public static void playGame(AlbumCoverGame ACG) {
        int in_loop = 0;
        
        while (in_loop == 0) {
            char[] suggest = new char[6];
            System.out.println("Previous attempts:");
            
            if(ACG.linkedlist.getHead() != null) {
                System.out.println(ACG.getPreviousDraftCovers().toString());
            }else {
                System.out.println("No previous attempts");
            }
            
            int count = 0;
            int count1 = 0;
            while (count == 0) {
                System.out.println("Enter line up:");
                Scanner kbd = new Scanner(System.in);
                
                for (int i = 0; i < 6; i++) {
                    suggest[i] = kbd.next().charAt(0);
                }
                
                for (int j = 0; j < 6; j++) {
                    if(!(suggest[j] >= 'A' && suggest[j] <= 'I')) {
                        count1 = 1;
                    }
                }
                
                if (count1 == 1) {
                    System.out.println("Invalid line up!");
                }else {
                    count = 1;
                }
            }
            
            LineUp suggestion = new LineUp(suggest);
            if(ACG.testDraftCover(suggestion) == true) {
                System.out.println("Congratulations!");
                in_loop = 1;
            }
        }
    }

}
