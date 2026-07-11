package io.github.peeyushkumar.bookmyshow.ratelimit.util;

public class RateLimitKeys {

    private RateLimitKeys(){

    }

    public static String global(String clientIp){
        return "bookmyshow:ratelimit:global:" + clientIp;
    }
}
