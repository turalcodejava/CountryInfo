package service;

import countryEntity.*;
import enums.Country;

import java.util.Scanner;

public class MainProcess {
    {
        System.out.println("Olkeler haqqinda melumat elde edin");
    }
    AzerbaijanService azerbaijanService;
    Azerbaijan azerbaijan;
    RussiaService russiaService;
    Russia russia;
    TurkeyService turkeyService;
    Turkey turkey;
    JapanService japanService;
    Japan japan;
    AmericaService americaService;
    America america;


    public MainProcess(AzerbaijanService azerbaijanService, Azerbaijan azerbaijan, RussiaService russiaService, Russia russia, TurkeyService turkeyService, Turkey turkey, JapanService japanService, Japan japan, AmericaService americaService, America america) {
        this.azerbaijanService = azerbaijanService;
        this.azerbaijan = azerbaijan;
        this.russiaService = russiaService;
        this.russia = russia;
        this.turkeyService = turkeyService;
        this.turkey = turkey;
        this.japanService = japanService;
        this.japan = japan;
        this.americaService = americaService;
        this.america = america;
    }


    public void mainProcess() {

        Scanner input = new Scanner(System.in);

        boolean flag = true;
        while (flag) {
            System.out.println("Choose Country : ");
            int i = 1;
            for (Country country : Country.values()) {
                System.out.println(i + ". " + country);
                i++;
                if (i == Country.values().length+1) {
                    System.out.println(i + ". " + "Exit");
                }
            }
            int choose = input.nextInt();
            switch (choose) {
                case 1:
                    azerbaijanService.result();
                    break;
                case 2:
                    turkeyService.result();
                    break;
                case 3:
                    russiaService.result();
                    break;
                case 4:
                    japanService.result();
                    break;
                case 5:
                    americaService.result();
                    break;
                case 6:
                    flag = false;
                    break;
                default:
                    System.out.println("Wrong input");
                    break;
            }
        }
    }
}
