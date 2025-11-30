import countryEntity.*;
import service.*;


public class Main {
    public static void main(String[] args) {
        Azerbaijan azerbaijan = new Azerbaijan();
        AzerbaijanService azerbaijanService = new AzerbaijanService(azerbaijan);
        Russia russia = new Russia();
        RussiaService russiaService = new RussiaService(russia);
        Turkey turkey = new Turkey();
        TurkeyService turkeyService = new TurkeyService(turkey);
        Japan japan = new Japan();
        JapanService japanService = new JapanService(japan);
        America america = new America();
        AmericaService americaService = new AmericaService(america);

        MainProcess mainProcess = new MainProcess(azerbaijanService, azerbaijan, russiaService, russia, turkeyService,turkey, japanService, japan, americaService, america);
        mainProcess.mainProcess();
    }
}   