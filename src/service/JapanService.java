package service;

import countryEntity.Japan;
import interfaces.ResultInterface;

public class JapanService implements ResultInterface {

    Japan japan;

    public JapanService(Japan japon) {
        this.japan = japon;
    }


    @Override
    public void result() {
        System.out.println("Ölkə : " + japan.countryName());
        System.out.println("Paytaxt : " + japan.capital());
        System.out.println("Ölkənin dili : " + japan.language());
        System.out.println("Agiz dadi : " + japan.palatePleaser());
        System.out.println("Irqi : " + japan.race());
        System.out.println("Erazi : " + japan.total() + " km²");
        System.out.println("-----------------------------------------------------");
    }
}
