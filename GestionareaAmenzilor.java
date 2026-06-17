import java.util.ArrayList;

public class GestionareaAmenzilor {
    private ArrayList<Amenda> amenzi = new ArrayList<>();

    public void adaugaAmenda(Amenda amenda){
        amenzi.add(amenda);
    }

    public void calculeazaTotalAmenzi(){
        int costtotal = 0;
        for(Amenda amenda : amenzi){
            costtotal += amenda.getTipAmenda().calculAmenda();
            System.out.println(amenda.infoAmenda());
        }
        System.out.println("Cost total al amenzilor: " + costtotal + " lei");
    }

    public void calculeazaTotalAmenziCetatean(String cnpCetatean){
        int costtotal = 0;
        for(Amenda amenda : amenzi){
            if(amenda.getCnpCetatean().equals(cnpCetatean)){
                costtotal += amenda.calculAmenda();
                System.out.println(amenda.infoAmenda());
            }
        }
        System.out.println("Cost total al amenzilor pentru CNP " + cnpCetatean + ": " + costtotal + " lei");
    }


    public static void main(String[] args) {
        GestionareaAmenzilor app = new GestionareaAmenzilor();
        app.adaugaAmenda(new ParcareIlegala("1031274456709", "Parcare Ilegala"));
        app.adaugaAmenda(new AruncatGunoaiePeJos("1031274456709", "Aruncat gunoaie pe jos", FactorulZonal.III));
        app.adaugaAmenda(new DistrugereaBunurilorDinParcuri("1031274456709", "Distrugerea bunurilor din parcuri", 53));
        app.adaugaAmenda(new ParcareIlegala("1928476391453", "Parcare Ilegala"));

        app.calculeazaTotalAmenzi();
        app.calculeazaTotalAmenziCetatean("1031274456709");
    }

}
