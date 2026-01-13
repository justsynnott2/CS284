import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/*
Justin Synnott
CS 284 RD
I pledge my honor that I have abided by the Stevens Honor System
 */
public class Dictionary {

    private ArrayList<String> wordList;
    private ArrayList<DictionaryItem> dictArrayList;
    private boolean initiated; //Used to print the introduction text only once

    /*
    Constructor that initializes the two array lists with the content of the file
    "ionDictionary.txt"
    */
    public Dictionary(){
        wordList = new ArrayList<String>(1300);
        dictArrayList = new ArrayList<DictionaryItem>(1300);

        readFile("ionDictionary.txt");
    }

    /*
    Constructor that initializes the two array lists with the content of the file
    with inputted fileName
    */
    public Dictionary(String fileName){
        wordList = new ArrayList<String>(1300);
        dictArrayList = new ArrayList<DictionaryItem>(1300);

        readFile(fileName);
    }

    /*
    Outprints the three operations and calls processMenuItem with the
    input provided
     */
    public void printMenu(){
        introduction();
        System.out.println("Please choose one of the following menu items indicated with 1-3\n" +
                "1: To print all the words in the dictionary, choose 1\n" +
                "2: To search a word in the dictionary, choose 2\n" +
                "3: To quit the program, choose 3");

        Scanner scanner = new Scanner(System.in);
        try{
            int userInput = scanner.nextInt();
            scanner.nextLine();
            if(userInput != 1 && userInput != 2 && userInput != 3){
                System.out.println("ERROR! Please enter a number between 1 and 3.");
                printMenu();
            }
            else {
                processMenuItem(userInput, scanner);
            }
        }
        catch(InputMismatchException e){
            System.out.println("ERROR! Please enter a number between 1 and 3.");
            printMenu();
        }
    }

    /*
    Prints an introduction to the program. Is only called at the very beginning
     */
    private void introduction(){
        if(!initiated){
            System.out.println("Welcome to the Ion Dictionary! This dictionary is created from the book\n" +
                    "Ion by Plato!");
        }
        initiated = true;
    }

    /*
    Handles the user's input to select one of the three operations. If 1
    the method to print the dictionary's words is called, if 2 then the
    dictionary is searched for a given word, and if 3, the program ends
     */
    private boolean processMenuItem(int menuItem, Scanner scan){
        if(menuItem == 1){
            System.out.println("All the words mentioned in the Ion book!" +
                    "\nWords" +
                    "\n-----");
            printDictionary();
            printMenu();
            return true;
        }
        else if(menuItem == 2){
            System.out.println("Please enter the word you would like to search: ");
            String toSearch = scan.nextLine();
            toSearch = toSearch.toLowerCase();
            int foundAt = searchDictionary(toSearch);
            if(foundAt != -1){
                int wordCount = dictArrayList.get(foundAt).getCount();
                System.out.println("The word '" + toSearch + "' occurred " + wordCount + " times in the book!");
                printMenu();
                return true;
            }
            else{
                System.out.println("The word '" + toSearch + "' does not exist in the Ion dictionary!");
                printMenu();
                return false;
            }
        }
        else{
            System.out.println("Thanks for using Ion Dictionary! Bye!");
            return true;
        }
    }

    /*
    Reads the passed file and calls splitStoreLine and each line
    of said file. If file does not exist an error is passed
     */
    public void readFile(String fileName){
        try{
            File myFile = new File(fileName);
            Scanner fileReader = new Scanner(myFile);
            //Skips to the words/counts
            fileReader.nextLine();
            fileReader.nextLine();
            fileReader.nextLine();
            fileReader.nextLine();
            //Runs until the last line
            while(fileReader.hasNextLine()){
                splitStoreLine(fileReader);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("File not found!");
            e.printStackTrace();
        }
    }

    /*
    Takes a line from the file being read through in readFile and
    splits it into two elements, one being the word and the other the
    count of that word. The word is stored into wordList and the pair
    of the two is stored as a DictionaryItem in dictArrayList
     */
    private void splitStoreLine(Scanner scan){
        String line = scan.nextLine();
        String[] pair = line.split("\\|");
        //Cuts out excess space
        pair[0] = pair[0].substring(0, pair[0].indexOf(" "));
        pair[1] = pair[1].substring(pair[1].lastIndexOf(" ") + 1);
        //Stores into arraylists
        wordList.add(pair[0]);
        dictArrayList.add(new DictionaryItem(pair[0], Integer.parseInt(pair[1])));
    }

    /*
    Prints out every word in wordList
     */
    public void printDictionary(){
        for(int index = 0; index < wordList.size(); index++){
            System.out.println(wordList.get(index));
        }
    }

    /*
    Calls the binarySearch function to determine if the
    given word is contained in wordList
     */
    public int searchDictionary(String word){
        int foundAt = binarySearch(word, 0, dictArrayList.size()-1);
        return foundAt;
    }

    /*
    Searches through wordList by cutting it in half and then
    determining which half the given word is in, where the
    process is then repeated until the word is found. If not
    found it is indicated as such.
     */
    private int binarySearch(String word, int low, int high){
        int index = -1;
        while(low <= high){

            int mid = (high + low) / 2;
            if(wordList.get(mid).compareTo(word) < 0){
                low = mid + 1;
            }
            else if(wordList.get(mid).compareTo(word) > 0){
                high = mid - 1;
            }
            else if(wordList.get(mid).compareTo(word) == 0){
                index = mid;
                break;
            }
        }
        return index;
    }



}
