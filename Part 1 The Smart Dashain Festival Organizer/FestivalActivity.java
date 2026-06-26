import java.util.*;

abstract class FestivalActivity {
    String activityName;
    double estimatedCost;
    
    public FestivalActivity(String activityName, double estimatedCost) {
        this.activityName = activityName;
        this.estimatedCost = estimatedCost;
    }
    
    abstract void planActivity() throws FestivalPlanningException;
    
    void displayOverview() {
        System.out.println("Activity: " + activityName);
        System.out.println("Estimated Cost: Rs. " + estimatedCost);
        System.out.println("------------------------");
    }
}