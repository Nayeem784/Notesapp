package filehandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class NoteApp {
	 private static final String FILE_NAME = "notes.txt";

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("\n===== NOTES APP =====");
	            System.out.println("1. Write Note");
	            System.out.println("2. View Notes");
	            System.out.println("3. Exit");
	            System.out.print("Enter your choice: ");
	            choice = scanner.nextInt();
	            scanner.nextLine(); 

	            switch (choice) {
	                case 1:
	                    writeNote(scanner);
	                    break;
	                case 2:
	                    readNotes();
	                    break;
	                case 3:
	                    System.out.println("Exiting... Goodbye!");
	                    break;
	                default:
	                    System.out.println("Invalid choice! Try again.");
	            }
	        } while (choice != 3);

	        scanner.close();
	    }

	    private static void writeNote(Scanner scanner) {
	        System.out.print("Enter your note: ");
	        String note = scanner.nextLine();

	        try (FileWriter writer = new FileWriter(FILE_NAME, true)) { 
	            writer.write(note + System.lineSeparator());
	            System.out.println("Note saved successfully!");
	        } catch (IOException e) {
	            System.out.println("Error writing to file: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }

	    private static void readNotes() {
	        System.out.println("\n📖 Your Notes:");
	        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
	            String line;
	            boolean hasNotes = false;
	            while ((line = reader.readLine()) != null) {
	                System.out.println("- " + line);
	                hasNotes = true;
	            }
	            if (!hasNotes) {
	                System.out.println("(No notes found)");
	            }
	        } catch (FileNotFoundException e) {
	            System.out.println("No notes file found yet. Add a note first!");
	        } catch (IOException e) {
	            System.out.println(" Error reading file: " + e.getMessage());
	        }
	    }
	}


