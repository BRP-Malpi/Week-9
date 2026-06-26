import java.util.*;

class DashainFestivalPlanner {
    
    static void executeFestivalPlan(List<FestivalActivity> activities) {
        System.out.println("=== STARTING DASHAIN FESTIVAL PLANNING ===\n");
        
        for (FestivalActivity activity : activities) {
            System.out.println("Planning: " + activity.activityName);
            activity.displayOverview();
            
            try {
                activity.planActivity();
            } 
            catch (InvalidGuestCountException e) {
                System.out.println("Planning Warning (Guests): " + e.getMessage());
            } 
            catch (BudgetExceededException e) {
                System.out.println("Planning Warning (Budget): " + e.getMessage());
            } 
            catch (NoRouteException e) {
                System.out.println("Planning Warning (Routes): " + e.getMessage());
            } 
            catch (FestivalPlanningException e) {
                System.out.println("General Planning Error: " + e.getMessage());
            } 
            finally {
                System.out.println("Activity planning attempt for " + activity.activityName + " completed.");
                System.out.println("------------------------\n");
            }
        }
        
        System.out.println("=== DASHAIN FESTIVAL PLANNING COMPLETE ===");
    }
    
    public static void main(String[] args) {
        System.out.println("WELCOME TO SMART DASHAIN ORGANIZER!\n");
        
        List<FestivalActivity> activities = new ArrayList<>();
        
        activities.add(new TikaCeremony(30000, 20, "Grandfather Ram"));
        activities.add(new TikaCeremony(20000, 3, "Grandma Sita"));
        activities.add(new TikaCeremony(75000, 15, "Uncle Hari"));
        
        List<String> routes1 = Arrays.asList("Gaushala", "Baneshwor", "Koteshwor");
        activities.add(new DeusiBhailo(15000, routes1, 5));
        
        List<String> routes2 = new ArrayList<>();
        activities.add(new DeusiBhailo(10000, routes2, 4));
        
        List<String> routes3 = Arrays.asList("Jawalakhel", "Patan");
        activities.add(new DeusiBhailo(12000, routes3, 2));
        
        executeFestivalPlan(activities);
        
        System.out.println("\nHappy Dashain! May your celebrations be memorable!");
    }
}