import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SoulmateFinder {
    public static Scanner kbd = new Scanner(System.in);
    
    public static void main(String[] args) {
    System.out.println("Where did your journey start: ");
    int Start = kbd.nextInt();
    
    System.out.println("Where did your journey end: ");
    int End = kbd.nextInt();
    
    int PSoul = 0;
    
            if (args.length > 0){
            for (String arg: args) {
                try {
                    File file = new File(arg);
                    Scanner reader = new Scanner(file);
                    while (reader.hasNext()) {
                        String Tname1 = reader.next();
                        int Start1 = reader.nextInt();
                        int End1 = reader.nextInt();
                        
                        if (overlappingJourneys(Start, End, Start1, End1) == true) {
                            System.out.println(Tname1 + " might be the soulmate.");
                            PSoul++;
                        }
                    }
                } catch (FileNotFoundException e) {
                    System.err.println("Error file not found: " + e);
                }
            }
            System.out.println("Number of potential soulmates: " + PSoul);
            } else {
                System.out.println("Number of potential soulmates: " + getTravellers(Start, End));
        }
    }

    public static boolean overlappingJourneys(int a, int b, int c, int d) { 
        if (b > c) {
            return true;
        } else {
            return false;
        }
        
    }

    public static int getTravellers(int Start, int End) {
    System.out.println("Enter the overall number of travellers on the train: ");
    int gTnum = kbd.nextInt();
    int PSoul = 0;
    
    for (int i = 0 ; i < gTnum; i++){
        System.out.println("Enter the traveller's name: ");
        String Tname = kbd.next();
        
        System.out.println("Enter the boarding station: ");
        int bST = kbd.nextInt();
        
        System.out.println("Enter the exit station: ");
        int eST = kbd.nextInt();
        
        if(overlappingJourneys(Start, End, bST, eST) == true) {
            System.out.println(Tname + " might be the soulmate.");
            PSoul++;
        } else {
            System.out.println(Tname + " is not the soulmate.");
        }
        }
    
    return PSoul;
    }
    
    public static boolean overlappingLongJourneys(int a, int b, int c, int d, int n) { 
        if (n <= b - c) {
            return true;
        } else {
            return false;
        }

    }
    

}
    

