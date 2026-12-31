public class GeoLocation {
private double lat;
private double lon;
private static int numLocations = 0;

public GeoLocation() {
    this.lat = Math.round((Math.random() * 180.0 - 90.0) * 1_000_000.0) / 1_000_000.0;
    this.lon = Math.round((Math.random() * 180.0 - 90.0) * 1_000_000.0) / 1_000_000.0;
    numLocations++;
    }

public GeoLocation(double lat, double lon) {
    this.lat = lat;
    this.lon = lon;
    numLocations++;
    }

public GeoLocation(GeoLocation other) {
    double deltaLat = (Math.random() * 0.2 - 0.1);
    double deltaLon = (Math.random() * 0.2 - 0.1);
    this.lat = Math.round((other.lat + deltaLat) * 1_000_000.0) / 1_000_000.0;
    this.lon = Math.round((other.lon + deltaLon) * 1_000_000.0) / 1_000_000.0;
    numLocations++;
    }

public static int getNumLocations() {
    return numLocations;
    }

public void print() {
    System.out.println("[" + lat + ", " + lon + "]");
    }

public static double distance(GeoLocation a, GeoLocation b) {
    double lat1 = Math.toRadians(a.lat);
    double lon1 = Math.toRadians(a.lon);
    double lat2 = Math.toRadians(b.lat);
    double lon2 = Math.toRadians(b.lon);
    double dLat = lat2 - lat1;
    double dLon = lon2 - lon1;
    double sinLat = Math.sin(dLat / 2.0);
    double sinLon = Math.sin(dLon / 2.0);
    double h = sinLat * sinLat + Math.cos(lat1) * Math.cos(lat2) * sinLon * sinLon;
    double c = 2.0 * Math.atan2(Math.sqrt(h), Math.sqrt(1.0 - h));
    double distKm = 6371.0 * c;
    return Math.round(distKm * 10.0) / 10.0;
    }

public static void main(String[] args) {
    GeoLocation someLocation = new GeoLocation();
    GeoLocation vilnius = new GeoLocation(54.683333, 25.283333);
    GeoLocation kaunas = new GeoLocation(54.897222, 23.886111);
    GeoLocation nearVilnius = new GeoLocation(vilnius);
    someLocation.print();
    vilnius.print();
    nearVilnius.print();

    System.out.println("Number of locations: " + GeoLocation.getNumLocations());

    System.out.println("From Vilnius to Kaunas: " + GeoLocation.distance(vilnius, kaunas));
    System.out.println("From Vilnius to random location: " + GeoLocation.distance(vilnius, someLocation));
    System.out.println("From Vilnius to random neighbour: " + GeoLocation.distance(vilnius, nearVilnius));
    }
}