class StudentDashboard {
    
    void displayCourseStatus(String studentId, String courseId, EligibilityRule rule) {
        
        System.out.println("Checking enrollment status for " + studentId + " in " + courseId);
        
        try {
            if (rule.isEligible(studentId, courseId)) {
                System.out.println("You are enrolled Access course materials now");
            }
        } catch (EnrollmentDeniedException e) {
            System.out.println("Enrollment denied " + e.getMessage() + " Please contact support");
        } finally {
            System.out.println("Status check completed for " + studentId);
            System.out.println("------------------------");
        }
    }
    
    public static void main(String[] args) {
        
        EligibilityRule rule = (studentId, courseId) -> {
            
            if (studentId.equals("SKILL999")) {
                throw new EnrollmentDeniedException("Student account suspended due to outstanding fees Roshan");
            }
            
            if (courseId.equals("JAVA101") && !studentId.startsWith("SKILL")) {
                throw new EnrollmentDeniedException("Invalid student ID format Please use SKILL prefix Anisha");
            }
            
            return studentId.startsWith("SKILL") && courseId.equals("JAVA101");
        };
        
        StudentDashboard dashboard = new StudentDashboard();
        
        dashboard.displayCourseStatus("SKILL123", "JAVA101", rule);
        dashboard.displayCourseStatus("SKILL999", "PYTHON202", rule);
        dashboard.displayCourseStatus("STUDENT001", "JAVA101", rule);
    }
}