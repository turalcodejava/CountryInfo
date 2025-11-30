package countryEntity;

import interfaces.CountryAreaInterface;
import interfaces.CountryInformationInterface;
import interfaces.ReligionInterface;

public class Russia implements CountryInformationInterface, ReligionInterface, CountryAreaInterface {
    @Override
    public String countryName() {
        return "Russia";
    }

    @Override
    public String capital() {
        return "Moskva";
    }

    @Override
    public String language() {
        return "Rus";
    }

    @Override
    public String palatePleaser() {
        return "araq";
    }

    @Override
    public String race() {
        return "sari";
    }


    @Override
    public String religion() {
        return "xristian";
    }

    @Override
    public double en() {
        return 50;
    }

    @Override
    public double uzunluq() {
        return 60;
    }

    @Override
    public double total() {
        return uzunluq()*en();
    }
}
