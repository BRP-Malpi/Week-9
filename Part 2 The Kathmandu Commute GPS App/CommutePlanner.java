class CommutePlanner {
    
    static void planMyCommute(String origin, String destination, RouteValidator validator, NavigationService navigator) {
        
        System.out.println("Planning your commute from " + origin + " to " + destination + "...");
        
        try {
            navigator.navigate(origin, destination, validator);
        } catch (NavigationFailedException e) {
            
            if (e.getCause() != null) {
                if (e.getCause() instanceof SameLocationException) {
                    System.out.println("Cannot plan: " + e.getCause().getMessage());
                } else if (e.getCause() instanceof InvalidRouteException) {
                    System.out.println("Cannot plan: " + e.getCause().getMessage());
                } else {
                    System.out.println("Cannot plan: " + e.getMessage());
                }
            } else {
                System.out.println("Cannot plan: " + e.getMessage());
            }
        } finally {
            System.out.println("Commute planning for " + origin + " to " + destination + " completed.");
            System.out.println("------------------------");
        }
    }
    
    public static void main(String[] args) {
        
        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();
        GPSNavigationModule navigator = new GPSNavigationModule();
        
        planMyCommute("Baneshwor", "Patan", validator, navigator);
        planMyCommute("Baneshwor", "Baneshwor", validator, navigator);
        planMyCommute("Thamel", "Bhaktapur", validator, navigator);
        planMyCommute("Kalanki", "Balaju", validator, navigator);
        planMyCommute("Thamel", "Patan", validator, navigator);
    }
}