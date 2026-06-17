public abstract class Amenda {

    private String cnpCetatean;
    private String tipAmenda;

    public Amenda(String cnpCetatean, String tipAmenda){
        this.cnpCetatean = cnpCetatean;
        this.tipAmenda = tipAmenda;
    }
    
    public abstract int calculAmenda();

    public String getCnpCetatean() {
        return cnpCetatean;
    }

    public void setCnpCetatean(String cnpCetatean) {
        this.cnpCetatean = cnpCetatean;
    }

    public String getTipAmenda() {
        return tipAmenda;
    }
    
    public String infoAmenda() {
        return "Amenda:\nCNP_Cetatean: " + cnpCetatean + "\n";
    }

    
    
}
