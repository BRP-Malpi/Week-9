import java.util.*;

class ConnectionLostException extends DataSourceAccessException {
    public ConnectionLostException(String message) {
        super(message);
    }
}

class AirportArrivalsDataSource extends TouristDataSource {
    
    public AirportArrivalsDataSource() {
        super("Tribhuvan Airport Arrivals");
    }
    
    public List<String> fetchData() throws DataSourceAccessException {
        
        if (sourceName.contains("Tribhuvan") && Math.random() < 0.3) {
            throw new ConnectionLostException("Airport data connection lost Maybe a pigeon sat on the antenna");
        }
        
        List<String> data = new ArrayList<>();
        data.add("Visitor John Doe USA");
        data.add("Visitor Emily White UK");
        data.add("Visitor Raj Kumar NP");
        return data;
    }
    
    public static void main(String[] args) {
        
        AirportArrivalsDataSource airport = new AirportArrivalsDataSource();
        
        try {
            List<String> data = airport.fetchData();
            System.out.println("Data fetched successfully");
            for (String item : data) {
                System.out.println(item);
            }
        } catch (DataSourceAccessException e) {
            System.out.println("Error " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Cause " + e.getCause().getMessage());
            }
        }
    }
}