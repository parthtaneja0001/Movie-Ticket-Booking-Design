package models;

import java.util.ArrayList;
import java.util.List;

public class Theater {
    private final String theaterId;
    private final String name;
    private final City city;
    private final List<Screen> screens = new ArrayList<>();

    public Theater(String theaterId, String name, City city) {
        this.theaterId = theaterId;
        this.name = name;
        this.city = city;
    }

    public String getTheaterId() { return theaterId; }
    public String getName() { return name; }
    public City getCity() { return city; }
    public List<Screen> getScreens() { return screens; }
    public void addScreen(Screen screen) { screens.add(screen); }
}
