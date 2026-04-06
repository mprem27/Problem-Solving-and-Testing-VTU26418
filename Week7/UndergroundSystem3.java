package Week7;

import java.util.HashMap;
import java.util.Map;

public class UndergroundSystem {
    private Map<Integer, Pair> checkInMap;

    private Map<String, Stats> routeMap;
    public UndergroundSystem() {
        checkInMap = new HashMap<>();
        routeMap = new HashMap<>();
    }
    
    public void checkIn(int id, String stationName, int t) {
                checkInMap.put(id, new Pair(stationName, t));

    }
    
    public void checkOut(int id, String stationName, int t) {
         Pair p = checkInMap.get(id);
        checkInMap.remove(id);

        String key = p.station + "-" + stationName;
        int travelTime = t - p.time;

        Stats stat = routeMap.getOrDefault(key, new Stats());
        stat.totalTime += travelTime;
        stat.count += 1;

        routeMap.put(key, stat);
    }
    
    public double getAverageTime(String startStation, String endStation) {
        String key = startStation + "-" + endStation;
        Stats stat = routeMap.get(key);
        return (double) stat.totalTime / stat.count;
    }
    class Pair {
        String station;
        int time;

        Pair(String station, int time) {
            this.station = station;
            this.time = time;
        }
    }
    class Stats {
        int totalTime = 0;
        int count = 0;
    }
} {
    
}
