package dev.luma.tv;

/** Checks where the app drawer puts each app. Run from the repository root:
 *    javac -d build/test src/dev/luma/tv/AppGrid.java src/dev/luma/tv/AppCategory.java tools/AppGridTest.java && java -cp build/test dev.luma.tv.AppGridTest */
public final class AppGridTest {
    static int failed=0,passed=0;
    static void eq(String what,Object want,Object got){if(want.equals(got))passed++;else{failed++;System.out.println("FAIL "+what+": want "+want+", got "+got);}}
    public static void main(String[] a){
        AppGrid full=new AppGrid(15); // one section: 6 + 6 + 3
        eq("row of 5",0,full.row(5));eq("row of 6",1,full.row(6));eq("col of 8",2,full.col(8));eq("rows",3,full.rows());
        eq("down keeps the column",8,full.move(2,1,0));
        eq("down to a short row lands on its last app",14,full.move(11,1,0));
        eq("down from the last row",-1,full.move(13,1,0));eq("up from the first row",-1,full.move(3,-1,0));
        eq("up",3,full.move(9,-1,0));eq("right stops at the row's end",-1,full.move(5,0,1));
        eq("right stops at the last app",-1,full.move(14,0,1));eq("left stops at the row's start",-1,full.move(6,0,-1));
        eq("one section has no headings",0,full.headings(2));
        AppGrid drawer=new AppGrid(4,7,0,2); // four favourites, 6+1, nothing, 2
        eq("rows of sections",4,drawer.rows());eq("an empty section takes no row",3,drawer.section(3));
        eq("favourites have no heading",false,drawer.heading(0));eq("a section begins",true,drawer.heading(1));
        eq("a section goes on",false,drawer.heading(2));eq("headings so far",2,drawer.headings(3));
        eq("short favourites, right stops",-1,drawer.move(3,0,1));eq("down into a section",5,drawer.move(1,1,0));
        eq("up into short favourites",3,drawer.move(9,-1,0));eq("down past an empty section",11,drawer.move(10,1,0));
        eq("empty",0,new AppGrid(0).rows());
        eq("the drawer joins the cached favourites",true,new AppGrid(6,5).extend(new AppGrid(6)));
        eq("not when a favourite is new",false,new AppGrid(6,5).extend(new AppGrid(4)));
        eq("not onto nothing",false,new AppGrid(6,5).extend(new AppGrid()));
        eq("not the same grid",false,new AppGrid(6).extend(new AppGrid(6)));

        eq("films",AppCategory.FILMS,AppCategory.of("com.disney.disneyplus",-1));
        eq("live",AppCategory.LIVE,AppCategory.of("tv.twitch.android.app",-1));
        eq("YouTube is video",AppCategory.LIVE,AppCategory.of("com.google.android.youtube.tv",-1));
        eq("YouTube Music is music",AppCategory.MUSIC,AppCategory.of("com.google.android.youtube.tvmusic",-1));
        eq("the TV's own tuner",AppCategory.LIVE,AppCategory.of("com.tcl.tv",-1));
        eq("TCL Home is a tool",AppCategory.TOOLS,AppCategory.of("com.tcl.tv.tclhome_passive",-1));
        eq("an unknown game says so itself",AppCategory.MUSIC,AppCategory.of("org.example.quest",0));
        eq("an unknown video app says so itself",AppCategory.FILMS,AppCategory.of("org.example.cine",2));
        eq("a player is a tool",AppCategory.TOOLS,AppCategory.of("org.videolan.vlc",1));
        eq("anything else",AppCategory.TOOLS,AppCategory.of("com.wireguard.android",-1));
        System.out.println("AppGrid: "+passed+" passed, "+failed+" failed");if(failed>0)System.exit(1);
    }
}
