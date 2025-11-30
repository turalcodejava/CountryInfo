package service;

import countryEntity.Azerbaijan;
import interfaces.ResultInterface;

public class AzerbaijanService implements ResultInterface {

   private Azerbaijan azerbaijan;

    public AzerbaijanService(Azerbaijan azerbaijan) {
        this.azerbaijan = azerbaijan;
    }
    @Override
    public void result() {
        System.out.println("Ölkə : " + azerbaijan.countryName());
        System.out.println("Paytaxt : " + azerbaijan.capital());
        System.out.println("Ölkənin dili : " + azerbaijan.language());
        System.out.println("DIN : " + azerbaijan.religion());
        System.out.println("Agiz dadi : " + azerbaijan.palatePleaser());
        System.out.println("Irqi : " + azerbaijan.race());
        System.out.println("Erazi : " + azerbaijan.total() + " km²");
        System.out.println("-----------------------------------------------------");
    }
}
