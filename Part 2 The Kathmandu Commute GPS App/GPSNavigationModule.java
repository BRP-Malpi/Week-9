class GPSNavigationModule implements NavigationService {
    
    private double simulatedDistance(String start, String end) {
        return 5.0;
    }
    
    public void navigate(String startPoint, String endPoint, RouteValidator validator) throws NavigationFailedException {
        
        System.out.println("Attempting to navigate from " + startPoint + " to " + endPoint + "...");
        
        if (startPoint.equalsIgnoreCase("Kalanki")) {
            throw new NavigationFailedException("GPS signal lost near Kalanki!");
        }
        
        try {
            double distance = simulatedDistance(startPoint, endPoint);
            validator.isValidCommuteRoute(startPoint, endPoint, distance);
        } catch (SameLocationException e) {
            throw new NavigationFailedException("Route validation failed!", e);
        } catch (InvalidRouteException e) {
            throw new NavigationFailedException("Route validation failed!", e);
        }
        
        System.out.println("Navigation successful! Estimated time: 20 minutes (or 2 hours depending on traffic).");
    }
}