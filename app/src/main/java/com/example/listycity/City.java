package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Constructs a city with a name and a province/territory.
     *
     * @param city     the city name (e.g., "Edmonton")
     * @param province the province/territory (e.g., "Alberta")
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     *
     * @return the city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Sets the city name.
     */
    public void setCity(){
        this.city = city;
    }

    /**
     * Returns the province/territory name.
     *
     * @return the province/territory
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Sets the province/territory.
     */
    public void setProvince() {
        this.province = province;
    }

    /**
     * Compares this city with another by city name (lexicographic order).
     *
     * @param o the other city
     * @return a negative, zero, or positive number as this city name
     *         is less than, equal to, or greater than the other
     */
    @Override
    public int compareTo(City o) {
        //City city = (City) o;
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Indicates whether some other object is "equal to" this one.
     * Equality is based on both city and province fields.
     *
     * @param o the reference object with which to compare
     * @return {@code true} if this object is the same as the {@code o} argument; {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    /**
     * Returns a hash code value for the object consistent with {@link #equals(Object)}.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        int result = city != null ? city.hashCode() : 0;
        result = 31 * result + (province != null ? province.hashCode() : 0);
        return result;
    }

}
