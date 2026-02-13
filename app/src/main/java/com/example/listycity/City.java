package com.example.listycity;

/**
 * Represents a City with a name and province.
 *
 * <p>A City object supports alphabetical comparison based on its name.
 * Two City objects are considered equal if both their city name and
 * province are the same.</p>
 */
public class City implements Comparable<City> {

    /** Name of the city */
    private String city;

    /** Province where the city is located */
    private String province;

    /**
     * Constructs a City object.
     *
     * @param city     Name of the city
     * @param province Province of the city
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the province of the city.
     *
     * @return the province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city with another city alphabetically by name.
     *
     * @param other the city to compare with
     * @return a negative integer if this city comes before the other,
     *         zero if equal,
     *         or a positive integer if it comes after
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Determines whether two City objects are equal.
     *
     * @param o the object to compare with
     * @return true if both city name and province match, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        City other = (City) o;

        return city.equals(other.city) &&
                province.equals(other.province);
    }

    /**
     * Generates a hash code based on city name and province.
     *
     * @return hash code value
     */
    @Override
    public int hashCode() {
        return 31 * city.hashCode() + province.hashCode();
    }
}