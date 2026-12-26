package dev.luma.tv;

import java.util.*;

/** Where each app sits on the shelf: sections one below another, each in rows of six, the last of them short.
 *  Pure, for tools/AppGridTest.java. */
final class AppGrid {
    static final int COLUMNS=6;
    final int count;
    /** For each row: its first app and its section. */
    private final int[] starts,sections;
    /** The number of apps in each section, top to bottom; an empty one takes no row. */
    AppGrid(int... sizes){
        ArrayList<int[]> rows=new ArrayList<>();int at=0;
        for(int s=0;s<sizes.length;s++)for(int left=sizes[s];left>0;left-=COLUMNS){rows.add(new int[]{at,s});at+=Math.min(COLUMNS,left);}
        count=at;starts=new int[rows.size()];sections=new int[rows.size()];
        for(int r=0;r<starts.length;r++){starts[r]=rows.get(r)[0];sections[r]=rows.get(r)[1];}
    }
    int rows(){return starts.length;}
    int row(int index){int r=0;while(r+1<starts.length&&starts[r+1]<=index)r++;return r;}
    int col(int index){return index-start(row(index));}
    int start(int row){return starts[row];}
    int end(int row){return row+1<starts.length?starts[row+1]:count;}
    int section(int row){return sections[row];}
    /** Whether a heading goes above this row: it begins a section below the first row. */
    boolean heading(int row){return row>0&&sections[row]!=sections[row-1];}
    /** Headings above this row or any before it. */
    int headings(int row){int n=0;for(int r=1;r<=row;r++)if(heading(r))n++;return n;}
    boolean same(AppGrid other){return count==other.count&&Arrays.equals(starts,other.starts)&&Arrays.equals(sections,other.sections);}
    /** Whether this grid begins with all the rows of another, so the rest can be added below them. */
    boolean extend(AppGrid other){
        if(other.count==0||other.count>=count||other.rows()>=rows()||starts[other.rows()]!=other.count)return false;
        for(int r=0;r<other.rows();r++)if(starts[r]!=other.starts[r]||sections[r]!=other.sections[r])return false;
        return true;
    }
    /** The app one step away, or -1 at an edge. A shorter row is entered at its last app. */
    int move(int index,int down,int right){
        int row=row(index)+down;if(row<0||row>=rows())return -1;
        int col=col(index)+right,last=end(row)-1-start(row);
        if(col<0||right!=0&&col>last)return -1;
        return start(row)+Math.min(col,last);
    }
}
