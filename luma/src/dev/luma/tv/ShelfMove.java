package dev.luma.tv;

import java.util.*;
import java.util.function.ToIntFunction;

/** An app held in the drawer while the arrows carry it: the favourites (section 0, one row) and the categories below.
 *  The other apps stay put and make room, so carrying it back restores them. Pure, for tools/ShelfMoveTest.java. */
final class ShelfMove {
    static final int COLUMNS=AppGrid.COLUMNS;
    final String held;
    int section,index;
    private final int homeSection,homeIndex;
    private final List<List<String>> rest=new ArrayList<>();
    private final ToIntFunction<String> category;
    /** category gives the section (1 and up) where an app pushed out of the favourites goes. */
    ShelfMove(List<List<String>> sections,String held,ToIntFunction<String> category){
        this.held=held;this.category=category;
        for(int s=0;s<sections.size();s++){
            List<String> apps=new ArrayList<>(sections.get(s));int at=apps.indexOf(held);
            if(at>=0){section=s;index=at;apps.remove(at);}
            rest.add(apps);
        }
        homeSection=section;homeIndex=index;
    }
    /** Back to where it was picked up. */
    void reset(){section=homeSection;index=homeIndex;}
    boolean moved(){return section!=homeSection||index!=homeIndex;}
    /** One press of an arrow; false at an edge. */
    boolean step(int down,int right){
        int last=section==0?Math.min(rest.get(0).size(),COLUMNS-1):rest.get(section).size(); // the last place it can take
        if(right!=0){int to=index+right;if(to<0||to>last)return false;index=to;return true;}
        int col=index%COLUMNS,row=index/COLUMNS;
        if(down>0&&(row+1)*COLUMNS<=last){index=Math.min(index+COLUMNS,last);return true;}
        if(down<0&&row>0){index-=COLUMNS;return true;}
        int to=section+down;
        if(to<0||to>=rest.size()||section==0&&rest.get(0).isEmpty())return false; // Home keeps one favourite
        int size=rest.get(to).size(),start=down>0||size==0?0:(size-1)/COLUMNS*COLUMNS;
        section=to;index=Math.min(start+col,to==0?Math.min(size,COLUMNS-1):size);
        return true;
    }
    /** Every section as it is now, the held app in its place. */
    List<List<String>> sections(){
        List<List<String>> out=new ArrayList<>();for(List<String> s:rest)out.add(new ArrayList<>(s));
        out.get(section).add(index,held);
        if(out.get(0).size()>COLUMNS){String pushed=out.get(0).remove(COLUMNS);out.get(category.applyAsInt(pushed)).add(0,pushed);}
        return out;
    }
}
