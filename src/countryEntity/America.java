package countryEntity;

import interfaces.CountryAreaInterface;
import interfaces.CountryInformationInterface;
import interfaces.ReligionInterface;

public class America implements CountryInformationInterface, CountryAreaInterface, ReligionInterface {
    @Override
    public double en() {
        return 68;
    }

    @Override
    public double uzunluq() {
        return 57.6;
    }

    @Override
    public double total() {
        return uzunluq()*en();
    }

    @Override
    public String countryName() {
        return "America";
    }

    @Override
    public String capital() {
        return "Washington";
    }

    @Override
    public String language() {
        return "English";
    }

    @Override
    public String palatePleaser() {
        return "Hamburger";
    }

    @Override
    public String race() {
        return "qarisiq";
    }

    @Override
    public String religion() {
        return "xristian";
    }
}
