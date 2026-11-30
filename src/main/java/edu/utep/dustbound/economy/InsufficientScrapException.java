package edu.utep.dustbound.economy;

/**
 * Thrown by Player.openCache (Contract 4.4.1) when scrapBalance is less
 * than cache.getPrice().
 */
public class InsufficientScrapException extends RuntimeException {
    public InsufficientScrapException(String message) {
        super(message);
    }
}
