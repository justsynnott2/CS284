/*
Justin Synnott
I pledge my honor that I have abided by the Stevens Honor System
*/
package org.example;

import org.junit.jupiter.api.Test;
import org.junit.platform.engine.support.hierarchical.Node;

import static org.junit.jupiter.api.Assertions.*;

class TreapTest {

    @Test
    void addTest1(){
        var treap = new Treap<Integer>();
        treap.add(4 ,19);
        treap.add(2 ,31);
        treap.add(6 ,70);
        treap.add(1 ,84);
        treap.add(3 ,12);
        treap.add(5 ,83);
        treap.add(7 ,26);
        assertEquals("(key = 1, priority = 84)\n" +
                "\tnull\n" +
                "\t(key = 5, priority = 83)\n" +
                "\t\t(key = 2, priority = 31)\n" +
                "\t\t\tnull\n" +
                "\t\t\t(key = 4, priority = 19)\n" +
                "\t\t\t\t(key = 3, priority = 12)\n" +
                "\t\t\t\t\tnull\n" +
                "\t\t\t\t\tnull\n" +
                "\t\t\t\tnull\n" +
                "\t\t(key = 6, priority = 70)\n" +
                "\t\t\tnull\n" +
                "\t\t\t(key = 7, priority = 26)\n" +
                "\t\t\t\tnull\n" +
                "\t\t\t\tnull\n", treap.toString());
    }

    @Test
    void addTest2(){
        var treap  = new Treap<Integer>(36723572);
        treap.add(7, 23);
        treap.add(4, 76);
        treap.add(2, 9);
        treap.add(3, 87);
        treap.add(9, 41);
        treap.add(5, 60);
        assertEquals("(key = 3, priority = 87)\n" +
                "\t(key = 2, priority = 9)\n" +
                "\t\tnull\n" +
                "\t\tnull\n" +
                "\t(key = 4, priority = 76)\n" +
                "\t\tnull\n" +
                "\t\t(key = 5, priority = 60)\n" +
                "\t\t\tnull\n" +
                "\t\t\t(key = 9, priority = 41)\n" +
                "\t\t\t\t(key = 7, priority = 23)\n" +
                "\t\t\t\t\tnull\n" +
                "\t\t\t\t\tnull\n" +
                "\t\t\t\tnull\n", treap.toString());
    }

    @Test
    void addTest3(){
        var treap  = new Treap<Integer>();
        treap.add(1, 23);
        assertEquals(false, treap.add(1, 724));
        assertEquals("(key = 1, priority = 23)\n" +
                "\tnull\n" +
                "\tnull\n", treap.toString());
    }

    @Test
    void deleteTest1(){
        var treap = new Treap<String>();
        treap.add("p", 99);
        treap.add("g", 80);
        treap.add("a", 60);
        treap.add("j", 65);
        treap.add("u", 75);
        treap.add("r", 40);
        treap.add("z", 47);
        treap.add("w", 32);
        treap.add("v", 21);
        treap.add("x", 25);
        treap.deleteKey("z");
        assertEquals("(key = p, priority = 99)\n" +
                "\t(key = g, priority = 80)\n" +
                "\t\t(key = a, priority = 60)\n" +
                "\t\t\tnull\n" +
                "\t\t\tnull\n" +
                "\t\t(key = j, priority = 65)\n" +
                "\t\t\tnull\n" +
                "\t\t\tnull\n" +
                "\t(key = u, priority = 75)\n" +
                "\t\t(key = r, priority = 40)\n" +
                "\t\t\tnull\n" +
                "\t\t\tnull\n" +
                "\t\t(key = w, priority = 32)\n" +
                "\t\t\t(key = v, priority = 21)\n" +
                "\t\t\t\tnull\n" +
                "\t\t\t\tnull\n" +
                "\t\t\t(key = x, priority = 25)\n" +
                "\t\t\t\tnull\n" +
                "\t\t\t\tnull\n", treap.toString());
    }

    @Test
    void deleteTest2(){
        var treap = new Treap<Integer>(267267427);
        treap.add(50, 15);
        treap.add(30, 5);
        treap.add(20, 2);
        treap.add(40, 4);
        treap.add(70, 10);
        treap.deleteKey(50);
        assertEquals("(key = 70, priority = 10)\n" +
                "\t(key = 30, priority = 5)\n" +
                "\t\t(key = 20, priority = 2)\n" +
                "\t\t\tnull\n" +
                "\t\t\tnull\n" +
                "\t\t(key = 40, priority = 4)\n" +
                "\t\t\tnull\n" +
                "\t\t\tnull\n" +
                "\tnull\n", treap.toString());
    }

    @Test
    void deleteTest3(){
        var treap = new Treap<String>();
        treap.add("S", 4);
        treap.add("I", 3);
        treap.add("G", 2);
        treap.add("H", 1);
        assertEquals(false,treap.deleteKey("O"));
        assertEquals("(key = S, priority = 4)\n" +
                "\t(key = I, priority = 3)\n" +
                "\t\t(key = G, priority = 2)\n" +
                "\t\t\tnull\n" +
                "\t\t\t(key = H, priority = 1)\n" +
                "\t\t\t\tnull\n" +
                "\t\t\t\tnull\n" +
                "\t\tnull\n" +
                "\tnull\n", treap.toString());
    }

    @Test
    void findTest1(){
        var treap = new Treap<String>(123458789);
        treap.add("F");
        treap.add("I");
        treap.add("N");
        treap.add("D");
        treap.add("T");
        treap.add("H");
        treap.add("E");
        treap.add("A");
        assertEquals(true, treap.find("A"));
    }

    @Test
    void findTest2(){
        var treap  = new Treap<String>(2762762);
        treap.add("SO");
        treap.add("BASICALLY");
        treap.add("WHAT");
        treap.add("THEIR");
        treap.add("TRYING");
        treap.add("SAY");
        treap.add("IS");
        assertEquals(false, treap.find("..."));
    }

}