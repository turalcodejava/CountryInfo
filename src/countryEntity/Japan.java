package countryEntity;

import interfaces.CountryAreaInterface;
import interfaces.CountryInformationInterface;

public class Japan implements CountryInformationInterface, CountryAreaInterface {
    @Override
    public double en() {
        return 96;
    }

    @Override
    public double uzunluq() {
        return 56;
    }

    @Override
    public double total() {
        return uzunluq()*en();
    }

    @Override
    public String countryName() {
        return "Japon";
    }

    @Override
    public String capital() {
        return "Tokio";
    }

    @Override
    public String language() {
        return "Japan";
    }

    @Override
    public String palatePleaser() {
        return "Sea foods";
    }

    @Override
    public String race() {
        return "qiyiq goz";
    }
}
