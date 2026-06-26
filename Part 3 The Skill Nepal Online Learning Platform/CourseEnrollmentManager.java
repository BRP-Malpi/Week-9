class CourseEnrollmentManager {
    
    static void enrollStudent(String studentId, String courseId, EligibilityRule rule) {
        
        System.out.println("Attempting to enroll " + studentId + " in " + courseId);
        
        try {
            if (rule.isEligible(studentId, courseId)) {
                System.out.println("Enrollment successful for " + studentId + " in " + courseId + " Happy learning");
            }
        } catch (EnrollmentDeniedException e) {
            System.out.println("Enrollment failed for " + studentId + " " + e.getMessage());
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
        
        enrollStudent("SKILL123", "JAVA101", rule);
        enrollStudent("SKILL999", "PYTHON202", rule);
        enrollStudent("STUDENT001", "JAVA101", rule);
        enrollStudent("SKILL456", "PYTHON202", rule);
    }
}