package service;

import countryEntity.America;
import interfaces.ResultInterface;

public class AmericaService implements ResultInterface {
    America america;

    public AmericaService(America america) {
        this.america = america;
    }

    @Override
    public void result() {
        System.out.println("Ölkə : " + america.countryName());
        System.out.println("Paytaxt : " + america.capital());
        System.out.println("Ölkənin dili : " + america.language());
        System.out.println("DIN : " + america.religion());
        System.out.println("Agiz dadi : " + america.palatePleaser());
        System.out.println("Irqi : " + america.race());
        System.out.println("Erazi : " + america.total() + " km²");
        System.out.println("-----------------------------------------------------");
    }
}
