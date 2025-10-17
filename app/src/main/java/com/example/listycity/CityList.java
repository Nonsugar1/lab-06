package com.example.listycity;
import com.example.listycity.City;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * This is a class that keeps track of a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();
    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }
    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether a given city already exists in the list.
     *
     * @param city the city to check
     * @return true if the city exists, false otherwise
     * @throws NullPointerException if city is null
     */
    public boolean hasCity(City city) {
        if (city == null) throw new NullPointerException("city is null");
        return cities.contains(city);
    }

    /**
     * Removes a city from the list if it exists.
     *
     * <p>If the city is not in the list, this method throws an IllegalArgumentException.</p>
     *
     * @param city the city to remove
     * @throws NullPointerException if city is null
     * @throws IllegalArgumentException if the city does not exist in the list
     */
    public void delete(City city) {
        if (city == null) throw new NullPointerException("city is null");
        if (!hasCity(city)) {
            throw new IllegalArgumentException("City does not exist: " + city);
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities in the list.
     *
     * @return the size of the list
     */
    public int countCities() {
        return cities.size();
    }


}