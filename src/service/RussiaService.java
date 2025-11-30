package service;

import countryEntity.Russia;
import interfaces.ResultInterface;

public class RussiaService implements ResultInterface {

    Russia russia;

    public RussiaService(Russia russia) {
        this.russia = russia;
    }

    @Override
    public void result() {
        System.out.println("Ölkə : " + russia.countryName());
        System.out.println("Paytaxt : " + russia.capital());
        System.out.println("Ölkənin dili : " + russia.language());
        System.out.println("DIN : " + russia.religion());
        System.out.println("Agiz dadi : " + russia.palatePleaser());
        System.out.println("Irqi : " + russia.race());
        System.out.println("Erazi : " + russia.total() + " km²");
        System.out.println("-----------------------------------------------------");
    }
}
