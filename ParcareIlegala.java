public class ParcareIlegala extends Amenda {
    private static final int valoareAmenda = 500;

    public ParcareIlegala(String cnpCetatean, String tipAmenda){
        super(cnpCetatean, tipAmenda);
    }
    
    
    public int calculAmenda(){
        return valoareAmenda;
    }   

    public String infoAmenda() {
        return super.infoAmenda() + "Tip amenda: " + getTipAmenda() + "\nValoare amenda: " + calculAmenda() + "\n";
    }


    
}
