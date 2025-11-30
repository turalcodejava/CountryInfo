package countryEntity;

import interfaces.CountryAreaInterface;
import interfaces.CountryInformationInterface;
import interfaces.ReligionInterface;

public class Azerbaijan implements CountryInformationInterface, ReligionInterface, CountryAreaInterface {
    @Override
    public String countryName() {
        return "Azerbaijan";
    }

    @Override
    public String capital() {
        return "Baku";
    }

    @Override
    public String language() {
        return "Azerbaijan";
    }

    @Override
    public String palatePleaser() {
        return "xengel";
    }

    @Override
    public String race() {
        return "turk";
    }

    @Override
    public double en() {
        return 100;
    }

    @Override
    public double uzunluq() {
        return 200;
    }

    @Override
    public double total() {
        return uzunluq()*en();
    }

    @Override
    public String religion() {
        return "Islam";
    }
}
