public class AruncatGunoaiePeJos extends Amenda{
    private FactorulZonal factorulZonal;
    private static final int valoareAmenda = 200;


    public AruncatGunoaiePeJos(String cnpCetatean, String tipAmenda, FactorulZonal factorZonal){
        super(cnpCetatean, tipAmenda);
        this.factorulZonal = factorZonal;
    }

    public FactorulZonal getFactorZonal() {
        return factorulZonal;
    }

    public int calculAmenda(){
        return valoareAmenda * getFactorZonal().getValue();
    }

    public String infoAmenda() {
        return super.infoAmenda() + "Tip amenda: " + getTipAmenda() + "\nValoare amenda: " + calculAmenda() + "\n";
    }

}
