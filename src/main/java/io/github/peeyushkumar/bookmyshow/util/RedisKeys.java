package io.github.peeyushkumar.bookmyshow.util;

public final class RedisKeys {
    private static final String PREFIX = "bms";
    private RedisKeys(){}

    public static String movie(Long id){
        return PREFIX + ":movie:" + id;
    }

    public static String movies(){
        return PREFIX + ":movies";
    }

    public static String wallet(Long userId){
        return PREFIX + ":user:" + userId + ":wallet";
    }

    public static String bookingHistory(Long userId, int page){
        return PREFIX + ":user:" + userId + ":booking" + page;
    }

    public static String seatLock(Long showId, String seatNo){
        return PREFIX + ":seatlock:" + showId + ":" + seatNo;
    }
}
