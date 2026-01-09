package exceptions;

public class CarCurrentlyRentedException extends Exception {
    public CarCurrentlyRentedException(String message) {
        super(message);
    }
}