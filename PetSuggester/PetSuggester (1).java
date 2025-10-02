import java.util.Scanner;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.util.List;
import java.util.ArrayList;
import java.util.List;

public class PetSuggester {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws FileNotFoundException {
        BinaryTree tree = new BinaryTree();
        System.out.println("Welcome! Let's help you find a pet.");

        File file = new File("suggestions.txt");
        if(file.exists()) {
            try (BufferedReader Buffer = new BufferedReader(new FileReader("./suggestions.txt"))) {
                StringBuilder String = new StringBuilder();
                String line;

                while ((line = Buffer.readLine()) != null) {
                String.append(line).append(System.lineSeparator());
                }

                String all = String.toString();
                BinaryTree BT = new BinaryTree();
                String[] aStr = all.split("\\|");
                BT.preOrder(aStr);
                tree = BT;
            }     
            catch (IOException e) {
            }

        }else if(!file.exists()) {
            TreeNode root = new TreeNode("Do you like dogs?");
            tree.root = root;
            tree.root.left = new TreeNode("Do you prefer big dogs?");
            tree.root.left.left = new TreeNode("a golden retriever");
            tree.root.right = new TreeNode("an iguana");
            tree.root.left.right= new TreeNode("a chihuahua");
        }
        startGame(tree);

    }   

    public static void startGame(BinaryTree tree) {
        BinaryTree Tree = tree;
        TreeNode temp = playGame(Tree.root);
        Scanner scanner = new Scanner(System.in);
      
        System.out.println("Is this satisfactory? [y/n]");
        String satisfaction = scanner.nextLine();
      
        if (satisfaction.equals("n")) {
          System.out.println("What would you prefer instead?");
          String preference = scanner.nextLine();
          System.out.println("Tell me a question that distinguishes " + temp.value + " from " + preference + "?");
          String question = scanner.nextLine();
          Tree.add(question, preference, temp);
        }
      
        System.out.println("Do you want to play again? [y/n]");
        String playAgain = scanner.nextLine();
        if (playAgain.equals("y")) {
          startGame(Tree);
        } else if (playAgain.equals("n")) {
          boolean save = askYesNo("Do you want to save the current tree?");
          if (save) {
            List<String> list = Tree.toList();
            try {
              File file = new File("suggestions.txt");
              if (!file.exists()) {
                file.createNewFile();
              }
              FileWriter writer = new FileWriter(file);
              BufferedWriter buffer = new BufferedWriter(writer);
              for (int i = 0; i < list.size(); i++) {
                buffer.write(list.get(i));
                if (i < list.size() - 1) {
                  buffer.write("|");
                }
              }
              buffer.flush();
              buffer.close();
            } catch (IOException e) {

            }
          }
        }
      }

    public static TreeNode playGame(TreeNode node) {
        if (node.isLeaf()) {
            System.out.println(node.value);
            return node;
        }
    
        boolean check = askYesNo(node.value);
        return playGame(check ? node.left : node.right);
    }

    public static boolean askYesNo(String question) {
        
        System.out.println(question + "[y/n]");
        String answer = input.nextLine();
        if(answer.equals("y")) {
            return true;
        }else {
            return false;
        }
    }
}

class BinaryTree {
    TreeNode root;
    static boolean base = false;
    
    private static Scanner input = new Scanner(System.in);

    public void preOrder(String[] preorder) {
        if (preorder.length == 0) return;
        root = new TreeNode(preorder[0]);
        for (int i = 1; i < preorder.length; i++) {
            insert(root, preorder[i]);
        }
    }

    public void add(String value, String answer, TreeNode previous) {
        updateNode(root, value, previous, answer);

    }

    public void updateNode(TreeNode node, String update, TreeNode previous, String answer) {
        TreeNode Node1 = new TreeNode(update);
		TreeNode Node2 = new TreeNode(answer);
		
		if(!node.isLeaf()) {
            if (node.right.value.equals(previous.value)) {
                node.right = Node1;
            }else if (node.left.value.equals(previous.value)) {
                node.left = Node1;
            }
            updateNode(node.left, update, previous, answer);
            updateNode(node.right, update, previous, answer);
        }
        
        if(node.value.equals(Node1.value)) {
            node.right = previous;
            node.left = Node2;
        }
    }

   private TreeNode insert(TreeNode root, String val) {
    if (root == null) return new TreeNode(val);

    if (val.contains("?")) {
        if (root.left == null) {
            root.left = insert(root.left, val);
        } else if (root.right == null) {
            root.right = insert(root.right, val);
        } else {
            root.right = insert(root.right, val);
        }
    } else {
        if (root.left == null) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
    }

    return root;
    }
        
    

    public List<String> toList() {
        List<String> result = new ArrayList<>();
        dfs(root, result);
        return result;
    }

    private void dfs(TreeNode node, List<String> result) {
        if (node == null) return;
        result.add(node.value);
        dfs(node.left, result);
        dfs(node.right, result);
    }
}
