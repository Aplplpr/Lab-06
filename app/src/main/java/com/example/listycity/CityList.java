package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Maintains and manages a list of City objects.
 *
 * <p>This class provides operations for adding, deleting,
 * searching, counting, and retrieving cities in sorted order.</p>
 */
public class CityList {

    /** Internal list storing City objects */
    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list.
     *
     * @param city the city to add
     * @throws IllegalArgumentException if the city already exists
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists.");
        }
        cities.add(city);
    }

    /**
     * Returns a sorted list of cities by name.
     *
     * <p>This method returns a new sorted list and does not
     * modify the internal list structure.</p>
     *
     * @return sorted list of City objects
     */
    public List<City> getCities() {
        List<City> sorted = new ArrayList<>(cities);
        Collections.sort(sorted);
        return sorted;
    }

    /**
     * Checks whether a city exists in the list.
     *
     * @param city the city to search for
     * @return true if found, false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city from the list.
     *
     * @param city the city to remove
     * @throws IllegalArgumentException if the city does not exist
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found.");
        }
        cities.remove(city);
    }

    /**
     * Returns the total number of cities in the list.
     *
     * @return number of cities currently stored
     */
    public int countCities() {
        return cities.size();
    }
}