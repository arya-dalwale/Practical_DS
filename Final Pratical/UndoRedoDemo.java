import java.util.*;

class TextEditor {
    Stack undoStack = new Stack();
    Stack redoStack = new Stack();
    String currentText = "";

    void makeChange(String newText) {
        undoStack.push(currentText);   
        currentText = newText;         
        redoStack.clear();             
        System.out.println("Change made: " + currentText);
    }

    void undoAction() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }
        redoStack.push(currentText);   
        currentText = (String) undoStack.pop();   
        System.out.println("Undo performed.");
    }


    void redoAction() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo!");
            return;
        }
        undoStack.push(currentText);   
        currentText = (String) redoStack.pop();   
        System.out.println("Redo performed.");
    }

    
    void displayDocument() {
        System.out.println("Current Document State: " + currentText);
    }
}

public class UndoRedoDemo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        TextEditor editor = new TextEditor();

        while (true) {
            System.out.println("\n--- TEXT EDITOR MENU ---");
            System.out.println("1. Make a Change");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Display Document");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter new text: ");
                    String newText = sc.nextLine();
                    editor.makeChange(newText);
                    break;

                case 2:
                    editor.undoAction();
                    break;

                case 3:
                    editor.redoAction();
                    break;

                case 4:
                    editor.displayDocument();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
