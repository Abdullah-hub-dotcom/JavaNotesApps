import java.io.*;
import java.util.Scanner;

public class NotesApps {
    private static final String FILE_NAME="Notes.txt";
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int choice;
        do{
            System.out.println("\n---Notes Manager---");
            System.out.println("1-Add Notes");
            System.out.println("2-View Notes");
            System.out.println("3-Clear Notes");
            System.out.println("4-Exit");
            choice=scan.nextInt();
            scan.nextLine();
            switch (choice){
                case 1->addnotes(scan);
                case 2->viewnote();
                case 3->clearnotes();
                case 4->{
                    System.out.println("Exit From Notes Manager...");
                }
                default -> System.out.println("Invalid Choice Try Again");
            }
        }while (choice!=4);
        scan.close();
    }
    private static void addnotes(Scanner scan){
        System.out.println("Enter Your Note");
        String note=scan.nextLine();

        try(FileWriter fileWriter=new FileWriter(FILE_NAME,true)) {
            fileWriter.write(note + System.lineSeparator());
            System.out.println("Notes Added Successfully");
        } catch (IOException e) {
            System.out.println("Error Writing Note:"+e.getMessage());

        }
    }
    private static void viewnote(){
        File file=new File(FILE_NAME);
        if(!file.exists()){
            System.out.println("No Notes Found");
            return;
        }
        System.out.println("\n---Your Notes---");
        try(BufferedReader reader=new BufferedReader(new FileReader(FILE_NAME));) {
            String line;
            int count=1;
            while((line=reader.readLine()) !=null){
                System.out.println(count++ +". "+line);
            }
        } catch (IOException e) {
            System.out.println("Error Reading Notes"+e.getMessage());
        }
    }
    private static void clearnotes() {
        try (FileWriter fileWriter = new FileWriter(FILE_NAME)) {
            // Opening FileWriter without "append" will overwrite file with empty content
            fileWriter.write("");
            System.out.println("All notes cleared successfully!");
        } catch (IOException e) {
            System.out.println("Error clearing notes: " + e.getMessage());
        }
    }

}
