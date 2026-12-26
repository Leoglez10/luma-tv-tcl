package dev.luma.tv;

import java.util.*;

/** Checks carrying an app around the drawer. Run from the repository root:
 *    javac -d build/test src/dev/luma/tv/AppGrid.java src/dev/luma/tv/ShelfMove.java tools/ShelfMoveTest.java && java -cp build/test dev.luma.tv.ShelfMoveTest */
public final class ShelfMoveTest {
    static int failed=0,passed=0;
    static void eq(String what,Object want,Object got){if(want.equals(got))passed++;else{failed++;System.out.println("FAIL "+what+": want "+want+", got "+got);}}
    /** "abc|de|" is favourites a b c, a section with d e, and an empty one. Apps pushed out go to section 1. */
    static ShelfMove hold(String shelf,String app){
        List<List<String>> s=new ArrayList<>();for(String part:shelf.split("\\|",-1))s.add(part.isEmpty()?new ArrayList<>():new ArrayList<>(Arrays.asList(part.split(""))));
        return new ShelfMove(s,app,x->1);
    }
    static String show(ShelfMove m){StringJoiner j=new StringJoiner("|");for(List<String> s:m.sections())j.add(String.join("",s));return j.toString();}
    static String go(ShelfMove m,String keys){for(char k:keys.toCharArray())m.step(k=='d'?1:k=='u'?-1:0,k=='r'?1:k=='l'?-1:0);return show(m);}
    public static void main(String[] a){
        eq("picked up, nothing changes","abcdef|gh|i",show(hold("abcdef|gh|i","b")));
        eq("right","acbdef|gh|i",go(hold("abcdef|gh|i","b"),"r"));
        eq("left stops at the start","abcdef|gh|i",go(hold("abcdef|gh|i","a"),"l"));
        eq("right stops at the sixth favourite","abcdef|gh|i",go(hold("abcdef|gh|i","f"),"r"));
        eq("a favourite goes down into a category","acdef|gbh|i",go(hold("abcdef|gh|i","b"),"d"));
        eq("and back up to its place","abcdef|gh|i",go(hold("abcdef|gh|i","b"),"du"));
        eq("into full favourites, the sixth goes to its category","ahbcde|fg|i",go(hold("abcdef|gh|i","h"),"u"));
        eq("carried on, the pushed app returns","abcdef|hg|i",go(hold("abcdef|gh|i","h"),"uld"));
        eq("into short favourites, nobody leaves","agbc|h|",go(hold("abc|hg|","g"),"u"));
        eq("into an empty category","abc|e|d",go(hold("abc|de|","d"),"d"));
        eq("down stops at the last category","abc|e|d",go(hold("abc|de|","d"),"dd"));
        eq("down within a category of two rows","abc|efghijd|",go(hold("abc|defghij|","d"),"d"));
        eq("past its last row, the next category","abc|efghij|d",go(hold("abc|defghij|","d"),"dd"));
        eq("up enters a category at its last row","abc|defghijk|",go(hold("abc|defghij|k","k"),"ur"));
        eq("Home keeps one favourite","a|b|",go(hold("a|b|","a"),"d"));
        ShelfMove m=hold("abcdef|gh|i","h");go(m,"uull");eq("moved",true,m.moved());m.reset();eq("cancelled","abcdef|gh|i",show(m));eq("not moved",false,m.moved());
        System.out.println("ShelfMove: "+passed+" passed, "+failed+" failed");if(failed>0)System.exit(1);
    }
}
