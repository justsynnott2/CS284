/*
Justin Synnott
CS 284 RD
I pledge my honor that I have abided by the Stevens Honor System
 */
public class DictionaryItem {
    private String word;
    private int count;

    /*
    Constructs a dictionary item with the given
    word and count of that word
     */
    public DictionaryItem(String word, int count){
        this.word = word;
        this.count = count;
    }
    /*
    Returns the word of the dictionary item
     */
    public String getWord() {
        return word;
    }

    /*
    Sets the dictionary item's word
     */
    public void setWord(String word) {
        this.word = word;
    }

    /*
    Returns the count of the dictionary item
    */
    public int getCount() {
        return count;
    }

    /*
    Sets the dictionary item's count
     */
    public void setCount(int count) {
        this.count = count;
    }

}
