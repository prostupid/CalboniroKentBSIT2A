import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> playlist = new ArrayList<>();
        Stack<ArrayList<String>> undoStack = new Stack<>();
        Stack<ArrayList<String>> redoStack = new Stack<>();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add song");
            System.out.println("2. Remove last song");
            System.out.println("3. Undo");
            System.out.println("4. Redo");
            System.out.println("5. View playlist");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  

            switch (choice) {
                case 1: 
                    System.out.print("Enter song name: ");
                    String song = scanner.nextLine();
                    undoStack.push(new ArrayList<>(playlist));
                    redoStack.clear(); 
                    playlist.add(song);
                    System.out.println("Song added.");
                    break;

                case 2: 
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist is already empty.");
                    } else {
                        undoStack.push(new ArrayList<>(playlist)); 
                        redoStack.clear(); 
                        String removedSong = playlist.remove(playlist.size() - 1);
                        System.out.println("Removed song: " + removedSong);
                    }
                    break;

                case 3: 
                    if (undoStack.isEmpty()) {
                        System.out.println("Nothing to undo.");
                    } else {
                        redoStack.push(new ArrayList<>(playlist)); 
                        playlist = undoStack.pop(); 
                        System.out.println("Undo done.");
                    }
                    break;

                case 4: 
                    if (redoStack.isEmpty()) {
                        System.out.println("Nothing to redo.");
                    } else {
                        undoStack.push(new ArrayList<>(playlist)); 
                        playlist = redoStack.pop(); 
                        System.out.println("Redo done.");
                    }
                    break;

                case 5: 
                    if (playlist.isEmpty()) {
                        System.out.println("Playlist is empty.");
                    } else {
                        System.out.println("Current Playlist:");
                        for (int i = 0; i < playlist.size(); i++) {
                            System.out.println((i + 1) + ". " + playlist.get(i));
                        }
                    }
                    break;

                case 6: 
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
