import java.util.*;

class EmptyDataException extends DataProcessingException {
    public EmptyDataException(String message) {
        super(message);
    }
}

class UniqueVisitorCounter implements DataProcessor {
    
    public List<String> process(List<String> rawData) throws DataProcessingException {
        
        if (rawData.isEmpty()) {
            throw new EmptyDataException("No raw data to process Did all tourists go missing");
        }
        
        Set<String> uniqueVisitors = new HashSet<>();
        
        for (String entry : rawData) {
            String[] parts = entry.split(" ");
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].equals("Visitor") || parts[i].equals("Guest")) {
                    if (i + 1 < parts.length) {
                        String name = parts[i + 1];
                        if (i + 2 < parts.length) {
                            name = name + " " + parts[i + 2];
                        }
                        uniqueVisitors.add(name);
                    }
                    break;
                }
            }
        }
        
        List<String> result = new ArrayList<>();
        result.add("Unique Visitors " + uniqueVisitors.size());
        return result;
    }
    
    public static void main(String[] args) {
        
        UniqueVisitorCounter counter = new UniqueVisitorCounter();
        
        List<String> emptyData = new ArrayList<>();
        try {
            List<String> result = counter.process(emptyData);
            System.out.println(result.get(0));
        } catch (DataProcessingException e) {
            System.out.println("Error " + e.getMessage());
        }
        
        List<String> sampleData = new ArrayList<>();
        sampleData.add("Visitor John Doe USA");
        sampleData.add("Visitor Emily White UK");
        sampleData.add("Visitor John Doe USA");
        sampleData.add("Guest Raj Kumar NP");
        
        try {
            List<String> result = counter.process(sampleData);
            System.out.println(result.get(0));
        } catch (DataProcessingException e) {
            System.out.println("Error " + e.getMessage());
        }
    }
}