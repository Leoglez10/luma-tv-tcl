package dev.luma.tv;

/** Checks AppGrid on the computer:
 *  javac -d build/test src/dev/luma/tv/AppGrid.java tools/AppGridTest.java && java -cp build/test dev.luma.tv.AppGridTest */
public final class AppGridTest {
    static int failed=0,passed=0;
    static void eq(String what,int want,int got){if(want==got)passed++;else{failed++;System.out.println("FAIL "+what+": want "+want+", got "+got);}}
    public static void main(String[] a){
        AppGrid full=new AppGrid(6,15); // 6 + 6 + 3
        eq("row of 5",0,full.row(5));eq("row of 6",1,full.row(6));eq("col of 8",2,full.col(8));eq("rows",3,full.rows());
        eq("down keeps the column",8,full.move(2,1,0));
        eq("down to a short row lands on its last app",14,full.move(11,1,0));
        eq("down from the last row",-1,full.move(13,1,0));
        eq("up from the first row",-1,full.move(3,-1,0));
        eq("up",3,full.move(9,-1,0));
        eq("right stops at the row's end",-1,full.move(5,0,1));
        eq("right stops at the last app",-1,full.move(14,0,1));
        eq("left stops at the row's start",-1,full.move(6,0,-1));
        AppGrid few=new AppGrid(4,9); // four favourites, then 5: hidden apps never join the favourites' row
        eq("short first row, down",5,few.move(1,1,0));
        eq("short first row, up is clamped",3,few.move(8,-1,0));
        eq("short first row, right stops",-1,few.move(3,0,1));
        eq("short first row, second row starts",0,few.col(4));
        AppGrid home=new AppGrid(6,6);eq("one row",1,home.rows());eq("one row, down",-1,home.move(2,1,0));
        eq("empty",0,new AppGrid(6,0).rows());
        System.out.println("AppGrid: "+passed+" passed, "+failed+" failed");if(failed>0)System.exit(1);
    }
}
