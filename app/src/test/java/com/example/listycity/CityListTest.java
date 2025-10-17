package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCityTrue() {
        CityList cityList = mockCityList(); // which contains new City("Edmonton","Alberta")
        // create a new but not same City
        City same = new City("Edmonton", "Alberta");
        assertTrue(cityList.hasCity(same));
    }

    @Test
    void testHasCityFalse() {
        CityList cityList = mockCityList();
        City notInList = new City("Calgary", "Alberta");
        assertFalse(cityList.hasCity(notInList));
    }

    @Test
    void testDeleteRemovesExistingCity() {
        CityList cityList = mockCityList(); // the list has: Edmonton, Alberta
        assertEquals(1, cityList.getCities().size());

        // add one more city
        City regina = new City("Regina", "Saskatchewan");
        cityList.add(regina);
        assertTrue(cityList.hasCity(regina));
        assertEquals(2, cityList.getCities().size());

        // delete the city we just add
        cityList.delete(new City("Regina", "Saskatchewan"));
        assertFalse(cityList.hasCity(regina));
        assertEquals(1, cityList.getCities().size());
    }

    @Test
    void testDeleteThrowsWhenCityNotPresent() {
        CityList cityList = mockCityList(); // the list has: Edmonton, Alberta
        City notInList = new City("Calgary", "Alberta");

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(notInList);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList(); // should be 1 at first
        assertEquals(1, cityList.countCities());

        cityList.add(new City("Charlottetown", "Prince Edward Island"));
        assertEquals(2, cityList.countCities());

        // delete 1 city, and count cities again
        cityList.delete(new City("Charlottetown", "Prince Edward Island"));
        assertEquals(1, cityList.countCities());
    }

}