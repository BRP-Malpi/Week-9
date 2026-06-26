class SameLocationException extends InvalidRouteException {
    public SameLocationException(String message) {
        super(message);
    }
}

class KathmanduTrafficValidator implements RouteValidator {
    
    public boolean isValidCommuteRoute(String origin, String destination, double distanceKm) throws InvalidRouteException {
        
        if (origin.equalsIgnoreCase(destination)) {
            throw new SameLocationException("Origin and destination cannot be the same!");
        }
        
        if (distanceKm < 0.1 || distanceKm > 30) {
            throw new InvalidRouteException("Distance " + distanceKm + "km is unrealistic for Kathmandu commute!");
        }
        
        return true;
    }
}