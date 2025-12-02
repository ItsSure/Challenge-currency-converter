package main.java.conversor;

import java.util.Objects;

public class Currency {
    private String code;
    private String name;
    private String country;

    public Currency(String code, String name, String country) {
        this.code = code;
        this.name = name;
        this.country = country;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return code + " - " + name + " (" + country + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Currency))
            return false;
        Currency other = (Currency) o;
        return code.equalsIgnoreCase(other.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code.toUpperCase());
    }
}
