package service;

import countryEntity.Turkey;
import interfaces.ResultInterface;

public class TurkeyService implements ResultInterface {

    private Turkey turkey;

    public TurkeyService(Turkey turkey) {
        this.turkey = turkey;
    }

    @Override
    public void result() {
        System.out.println("Ölkə : " + turkey.countryName());
        System.out.println("Paytaxt : " + turkey.capital());
        System.out.println("Ölkənin dili : " + turkey.language());
        System.out.println("DIN : " + turkey.religion());
        System.out.println("Agiz dadi : " + turkey.palatePleaser());
        System.out.println("Irqi : " + turkey.race());
        System.out.println("Erazi : " + turkey.total() + " km²");
        System.out.println("-----------------------------------------------------");
    }
}
