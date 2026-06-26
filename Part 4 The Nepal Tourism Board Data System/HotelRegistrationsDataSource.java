import java.util.*;

class AuthenticationFailedException extends DataSourceAccessException {
    public AuthenticationFailedException(String message) {
        super(message);
    }
}

class HotelRegistrationsDataSource extends TouristDataSource {
    
    public HotelRegistrationsDataSource() {
        super("Kathmandu Hotels Registrations");
    }
    
    public List<String> fetchData() throws DataSourceAccessException {
        
        if (sourceName.contains("Hotels") && Math.random() < 0.2) {
            throw new AuthenticationFailedException("Hotel API authentication failed Did someone forget the password again");
        }
        
        List<String> data = new ArrayList<>();
        data.add("Hotel Yak and Yeti Guest Ram Thapa NP");
        data.add("Hotel Annapurna Guest Alice Smith AU");
        data.add("Hotel Kathmandu Guest Sarah Lee US");
        return data;
    }
    
    public static void main(String[] args) {
        
        HotelRegistrationsDataSource hotel = new HotelRegistrationsDataSource();
        
        try {
            List<String> data = hotel.fetchData();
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