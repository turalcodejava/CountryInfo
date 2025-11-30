package countryEntity;

import interfaces.CountryAreaInterface;
import interfaces.CountryInformationInterface;
import interfaces.ReligionInterface;

public class Turkey implements CountryInformationInterface, ReligionInterface, CountryAreaInterface {
    @Override
    public String countryName() {
        return "Turkey";
    }

    @Override
    public String capital() {
        return "Ankara";
    }

    @Override
    public String language() {
        return "Turk";
    }

    @Override
    public String palatePleaser() {
        return "Kebab";
    }

    @Override
    public String race() {
        return "Turk";
    }

    @Override
    public String religion() {
        return "Islam";
    }

    @Override
    public double en() {
        return 105;
    }

    @Override
    public double uzunluq() {
        return 193;
    }

    @Override
    public double total() {
        return uzunluq()*en();
    }
}
