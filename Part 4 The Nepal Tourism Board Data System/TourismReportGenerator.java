import java.util.*;

class TourismReportGenerator {
    
    static void generateOverallReport(List<TouristDataSource> dataSources, DataProcessor processor) {
        
        System.out.println("Generating overall tourism report");
        System.out.println("------------------------");
        
        for (TouristDataSource dataSource : dataSources) {
            
            try {
                List<String> data = dataSource.fetchData();
                
                try {
                    List<String> processed = processor.process(data);
                    System.out.println("Data from " + dataSource.sourceName);
                    for (String item : processed) {
                        System.out.println(item);
                    }
                } catch (DataProcessingException e) {
                    System.out.println("Error processing data from " + dataSource.sourceName + " " + e.getMessage() + " Skipping this data");
                }
                
            } catch (DataSourceAccessException e) {
                System.out.println("Could not fetch data from " + dataSource.sourceName + " " + e.getMessage() + " Skipping this source");
                if (e.getCause() != null) {
                    System.out.println("Reason " + e.getCause().getMessage());
                }
            } finally {
                System.out.println("Data handling from " + dataSource.sourceName + " completed");
                System.out.println("------------------------");
            }
        }
        
        System.out.println("Tourism report generation complete");
    }
    
    public static void main(String[] args) {
        
        List<TouristDataSource> sources = new ArrayList<>();
        sources.add(new AirportArrivalsDataSource());
        sources.add(new HotelRegistrationsDataSource());
        sources.add(new AirportArrivalsDataSource());
        sources.add(new HotelRegistrationsDataSource());
        
        UniqueVisitorCounter counter = new UniqueVisitorCounter();
        
        generateOverallReport(sources, counter);
    }
}