package io.github.peeyushkumar.bookmyshow.util;

public final class RedisKeys {

    private static final String PREFIX = "bookmyshow";

    private RedisKeys() {
    }

    public static String movie(Long movieId) {
        return PREFIX + ":movie:" + movieId;
    }

    public static String movies() {
        return PREFIX + ":movies";
    }

    public static String userWallet(Long userId) {
        return PREFIX + ":user:" + userId + ":wallet";
    }

    public static String bookingHistory(Long userId, int page) {
        return PREFIX + ":user:" + userId + ":booking:" + page;
    }

    public static String seatLock(Long showId, String seatNumber) {
        return PREFIX + ":seatlock:" + showId + ":" + seatNumber;
    }
}

