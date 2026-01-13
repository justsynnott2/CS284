/*
Justin Synnott
I pledge my honor that I have abided by the Stevens Honor System
 */
package anagrams;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Anagrams {
    final Integer[] primes =
            {2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
                    31, 37, 41, 43, 47, 53, 59, 61, 67,
                    71, 73, 79, 83, 89, 97, 101};
    Map<Character,Integer> letterTable;
    Map<Long,ArrayList<String>> anagramTable;

    /**
     * Instantiates letterTable to a new hashtable containing the letters of
     * the alphabet paired with sequential prime numbers.
     */
    public void buildLetterTable() {
        letterTable = new Hashtable<>();
        Character[] alphabet = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l',
        'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        for(int i = 0; i < alphabet.length; i++)
            letterTable.put(alphabet[i], primes[i]);
    }

    /**
     * Constructs a child of the anagram class by calling buildLetterTable and by
     * by instantiating anagramTable as a new hash
     */
    public Anagrams() {
        buildLetterTable();
        anagramTable = new HashMap<Long,ArrayList<String>>();
    }

    /**
     * Converts inputted string into a hash code and then adds it to
     * anagram list based on its hash
     * @param s: string to be added to anagram table
     */
    public void addWord(String s) {
        long hash = myHashCode(s);
        ArrayList<String> anagramList = anagramTable.get(hash);
        if(anagramList == null)
            anagramList = new ArrayList<String>();
        anagramList.add(s);
        anagramTable.put(hash, anagramList);
    }

    /**
     * Converts a string into a hash code based on the letters and values
     * contained in letter table.
     * @param s: string to be coverted into hash
     * @returns a long representing the hash code of the inputted string
     */
    public long myHashCode(String s) {
        if(s == "")
            throw new IllegalArgumentException("String cannot be empty!");
        long hash = 1;
        for(int i = 0; i < s.length(); i++)
            hash *= letterTable.get(s.charAt(i));
        return hash;
    }

    /**
     * Receives the name of a text file containing words, one
     * per line, and builds the hash table anagramTable.
     * @param s: a string representing the name of a file to read
     * @throws IOException if a file with name s does not exist
     */
    public void processFile(String s) throws IOException {
        FileInputStream fstream = new FileInputStream(s);
        BufferedReader br = new BufferedReader(new InputStreamReader(fstream));
        String strLine;
        while ((strLine = br.readLine()) != null)   {
            this.addWord(strLine);
        }
        br.close();
    }

    /**
     * Looks through anagram table to find the hash code with the
     * greatest number of words
     * @returns an array list of the entries in the anagramTable that
     * have the largest number of anagrams
     */
    public ArrayList<Map.Entry<Long,ArrayList<String>>> getMaxEntries() {
        int maxLength = 0;
        ArrayList<Map.Entry<Long, ArrayList<String>>> maxEntries = new ArrayList<>();
        /* Looks through every element of the table and if there is a hash with
        a greater number of anagrams then the current max, update the maxLength
        and reset the maxEntries array while adding the current element*/
        for(Map.Entry<Long, ArrayList<String>> element: anagramTable.entrySet()){
            if(element.getValue().size() > maxLength){
                maxLength = element.getValue().size();
                maxEntries = new ArrayList<>();
                maxEntries.add(Map.entry(element.getKey(), element.getValue()));
            }
            //If number of anagrams is equal to the max, add it to maxEntries
            else if(element.getValue().size() == maxLength)
                maxEntries.add(Map.entry(element.getKey(), element.getValue()));
        }
        return maxEntries;
    }

    public static void main(String[] args) {
        Anagrams a = new Anagrams();

        final long startTime = System.nanoTime();
        try {
            a.processFile("src/words_alpha.txt");
        } catch (IOException e1) {
            e1.printStackTrace();
        }
        ArrayList<Map.Entry<Long,ArrayList<String>>> maxEntries = a.getMaxEntries();
        final long estimatedTime = System.nanoTime() - startTime;
        final double seconds = ((double) estimatedTime/1000000000);
        System.out.println("Time: "+ seconds);
        System.out.println("List of max anagrams: "+ maxEntries);
    }
}
