public class DistrugereaBunurilorDinParcuri extends Amenda {
    private int valoareBun;
    private static final int valoareAmenda = 30;


    public DistrugereaBunurilorDinParcuri(String cnpCetatean, String tipAmenda, int valoareBun){
        super(cnpCetatean, tipAmenda);
        this.valoareBun = valoareBun;
    }

    public int getValoareBun() {
        return valoareBun;
    }

    public int calculAmenda(){
        return valoareAmenda * getValoareBun();
    }

    public String infoAmenda() {
        return super.infoAmenda() + "Tip amenda: " + getTipAmenda() + "\nValoare amenda: " + calculAmenda() + "\n";
    }
}
