/*
Justin Synnott
I pledge my honor that I have abided by the Stevens Honor System
 */
import anagrams.Anagrams;
import jdk.jfr.StackTrace;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AnagramsTest {

    @Test
    void myHashCode1(){
        Anagrams a = new Anagrams();
        assertEquals(236204078, a.myHashCode("alerts"));
    }

    @Test
    void myHashCode2(){
        Anagrams a = new Anagrams();
        assertEquals(11417978, a.myHashCode("waffle"));
    }

    @Test
    void myHashCode3(){
        Anagrams a = new Anagrams();
        assertEquals(a.myHashCode("taco"), a.myHashCode("coat"));
    }


}
