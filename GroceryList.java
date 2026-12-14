import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.IOException;

/*
I want this class to be able to take a grocery list file and analyze it
I might need the compare class as I want to be able to compare it to another GroceryList
lets not make this harder than it needs to be tho
do the required first

I need attributes, constructor, add a line, delete a line, print

11-24
I have made a seemingly functional class
I ahve abandonded the Grocery item aspect of all this jazz
I have made it print the contents, add a line, and delete a line
i need a main function to test it out
Lucas helped me it was very nice and he said use Claude which I may or may not do

possible problems
need to redo the constructor
the attribute NEW_GROC_LIST is final so I may need to make it not so that I can do the delete
deleteDrocItem is not quite done yet I will come by another time to aks about it

*/

public class GroceryList{
    //private FileInputStream list = null;
    //to get these others we would need to process the file...
    //private int length;
    //private double totalCost;
    //private static final String NEW_GROC_LIST = "new_groc_list.txt";

    //Attributes
    protected static String grocList;

    //Constructor
    public GroceryList(String receiptName){
        grocList = receiptName;
    }

    //Methods
    /*deleteGrocItem 
        - deletes a line in the file based off of the number of the line
        - prints the item that was deleted

        - creates a temporary file to copy into line by line
    */
    //finish this
    public static void deleteGrocItem(int itemID){
        File file = new File(grocList);
        File temp = new File("groc_list.tmp");

        if(!file.exists()){
            return;
        }

        try{
            /* WRONG//set up original file to output
            FileOutputStream fileStream = new FileOutputStream(file);
            PrintWriter fileWriterjava = new PrintWriter(fileStream);

            //set up temp file to input
            FileInputStream tempStream = new FileInputStream(temp);
            Scanner tempScanner = new Scanner(tempStream); */

            int lineCounter = 1; //tracks the line so the right item is deleted
            String deleted = ""; //holds the delete line to be printed at the end
            boolean found = false; //will tell if the line was found or not

            //sets up temporary file to be written into
            FileOutputStream tempStream = new FileOutputStream(temp, false);
            PrintWriter tempWriter = new PrintWriter(tempStream);

            //sets up current file to be scanned from
            FileInputStream fileStream = new FileInputStream(file);
            Scanner fileScanner = new Scanner(fileStream);

            //iterates through the original file and reads into the temp file except for the specificed number line
            //??? Do I want to check to make sure the number of lines in the file is greater than itemID?
            while(fileScanner.hasNextLine()){
                String line = fileScanner.nextLine();

                if(lineCounter == itemID){
                    deleted = line;
                    found = true;
                }
                else{
                    tempWriter.print(line + "\n");
                }

                lineCounter = lineCounter + 1;
            }

            tempWriter.close();
            fileScanner.close();

            //??? I need to make temp the new normal one but how do I do that I will do it here once I figure it out tho
            Files.move(temp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);

            //prints the deleted item
            if(found){
                System.out.printf("%s has been deleted from the grocery list.", deleted);
            }
            else{
                System.out.println("Item not found");
            }
            
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

    //DONE - will add an item to the list
    /*addGrocItem
        - adds an item to the end of the reciept
        - prints out the item that was added at the end
    */
    public static void addGrocItem(String item){
        File file = new File(grocList);

        try{
            //sets up the file to be written into, true so that it will append rather than create a new
            FileOutputStream outputStream = new FileOutputStream(file, true);
            PrintWriter writer = new PrintWriter(outputStream);

            writer.println(item);

            writer.close();
            System.out.printf("%n%s is added to the Grocery List!%n", item);
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }

    }

    //DONE - will print out the contents of grocery lsit
    /*readGrocList
        - prints every item in the list wiht a corresponding number
        - the number is NOT saved in the file
         */
    public static void readGrocList(){
        File file = new File(grocList);
        int itemNum = 1;

        if(!file.exists()) {
            return;
        }

        try{
            FileInputStream inputStream = new FileInputStream(file);
            Scanner scanner = new Scanner(inputStream);

            while(scanner.hasNextLine()){
                
                String line = scanner.nextLine();
                System.out.println(itemNum + ".) " + line);
                itemNum = itemNum + 1;
            }

            scanner.close();
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }

    }
    
    public static void main(String[] args){
        //PUT THIS IN ITS OWN FILE AND RUN TOGETHER
        
        Scanner scanner = new Scanner(System.in);
        String recipt;
        String fileEnding;
        
        //get the name of the file tobe read
        do{
            System.out.print("Enter the name of the recipt: ");
            recipt = scanner.nextLine();
            //System.out.println(recipt);
            fileEnding = recipt.substring((recipt.length() - 4), recipt.length());
            //System.out.println(fileEnding);
        }while(!fileEnding.equals(".txt"));
        System.out.println();


        //create object
        GroceryList groc = new GroceryList(recipt);
        //String lineEater;

        //read the file
        groc.readGrocList();
        System.out.println();

        //actions choice
        //i tried ot make this in a do while but it absolutly refused to wokr so we're scrapping that
        String choice;

        System.out.print("A) Add Item\nB) Delete Item\nC) Print Receipt\n");
        System.out.print("Enter the corresponding letter to the action you want: ");
        choice = scanner.nextLine();

        if(choice.equals("A")){
                System.out.print("Enter the name of the item you want to add: ");
                String itemName = scanner.nextLine();
                //System.out.printf("scanner is taking in %s", itemName);

                System.out.print("Enter the price of the item: ");
                Double itemCost = scanner.nextDouble();

                String item = String.format("%s-%.2f", itemName, itemCost);
                groc.addGrocItem(item);
                System.out.println();
            }
            //delete item
            else if(choice.equals("B")){
                System.out.print("Enter the number of the item you want to delete: ");
                int itemNumber = scanner.nextInt();
                System.out.println();

                groc.deleteGrocItem(itemNumber);
                System.out.println();
            }
            //print to screen
            else if(choice.equals("C")){
                System.out.println();
                groc.readGrocList();
            }

            scanner.close();
        /*
        String choice;
        do{
            System.out.print("A) Add Item\nB) Delete Item\nC) Print Receipt\nAny others) End Session\n");
            //System.out.print("Enter the corresponding letter to the action you want: ");
            //lineEater = scanner.nextLine
            do{
                System.out.print("Enter the corresponding letter to the action you want: ");
                choice = scanner.nextLine();
            }while(choice.equals("\n") || choice.equals(" "));
            //choice = scanner.nextLine();
            //if(choice.equals("\n"))
            //System.out.printf("Your choice is: %s", choice);

            //add item
            if(choice.equals("A")){
                System.out.print("Enter the name of the item you want to add: ");
                String itemName = scanner.nextLine();
                //System.out.printf("scanner is taking in %s", itemName);

                System.out.print("Enter the price of the item: ");
                Double itemCost = scanner.nextDouble();

                String item = String.format("%s-%.2f", itemName, itemCost);
                groc.addGrocItem(item);
            }
            //delete item
            else if(choice.equals("B")){
                System.out.print("Enter the number of the item you want to delete: ");
                int itemNumber = scanner.nextInt();

                groc.deleteGrocItem(itemNumber);
            }
            //print to screen
            else if(choice.equals("C")){
                groc.readGrocList();
            }
            else{
                break;
            }

        }
        while(choice.equals("A") || choice.equals("B") || choice.equals("C"));
        
        System.out.println("Thank you! Goodbye");
        scanner.close();
        */
    }
}