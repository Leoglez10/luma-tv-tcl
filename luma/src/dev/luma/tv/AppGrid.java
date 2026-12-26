package dev.luma.tv;

/** Where each app sits on the shelf: a first row of favourites, which can be short, then rows of six.
 *  Pure, for tools/AppGridTest.java. */
final class AppGrid {
    static final int COLUMNS=6;
    final int first,count;
    AppGrid(int first,int count){this.count=count;this.first=Math.min(COLUMNS,Math.min(first,count));}
    int row(int index){return index<first?0:1+(index-first)/COLUMNS;}
    int col(int index){return index<first?index:(index-first)%COLUMNS;}
    int rows(){return count==0?0:row(count-1)+1;}
    int start(int row){return row==0?0:first+(row-1)*COLUMNS;}
    /** The app one step away, or -1 at an edge. A shorter row is entered at its last app. */
    int move(int index,int down,int right){
        int row=row(index)+down;if(row<0||row>=rows())return -1;
        int col=col(index)+right,last=Math.min(row==0?first:start(row)+COLUMNS,count)-1-start(row);
        if(col<0||right!=0&&col>last)return -1;
        return start(row)+Math.min(col,last);
    }
}
