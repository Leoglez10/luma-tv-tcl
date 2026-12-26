package dev.luma.tv;

/** The app drawer's sections (fork). TV apps rarely declare a category, so known ones go by package name; the owner
 *  can move any app with Hold OK. Pure, for tools/AppGridTest.java. */
final class AppCategory {
    static final int FILMS=0,LIVE=1,MUSIC=2,TOOLS=3;
    static final String[] NAMES={"Series y películas","Videos y TV en vivo","Música y juegos","Herramientas y más"};
    /** Players of the owner's own files: tools, whatever they declare. */
    private static final String[] TOOL_APPS={"videolan","mpv"};
    /** Checked in this order: YouTube Music is music before it is YouTube. */
    private static final String[] MUSIC_APPS={"music","spotify","soundcloud","deezer","tidal","games"},
        LIVE_APPS={"youtube","smarttube","twitch","com.kick.","pluto","tcl.waterfall","iptv"},
        FILM_APPS={"netflix","amazonvideo","disney","appletv","com.wbd.","hbo","stremio","playtorrio","nuvio","android.videos","mplay","prendetv","crunchyroll","paramount","plex","jellyfin"};
    /** declared is ApplicationInfo.category: 0 game, 1 audio, 2 video, -1 undefined. */
    static int of(String pkg,int declared){
        if(any(pkg,TOOL_APPS))return TOOLS;
        if(any(pkg,MUSIC_APPS))return MUSIC;
        if(any(pkg,LIVE_APPS)||pkg.equals("com.tcl.tv"))return LIVE;
        if(any(pkg,FILM_APPS))return FILMS;
        return declared==0||declared==1?MUSIC:declared==2?FILMS:TOOLS;
    }
    private static boolean any(String pkg,String[] names){for(String n:names)if(pkg.contains(n))return true;return false;}
}
