public abstract class ItemGame {
    private String idItem;
    private String namaItem;
    private String kelangkaan; 
    private int levelMinimal;

    public ItemGame(String idItem, String namaItem, String kelangkaan, int levelMinimal) {
        this.idItem = idItem;
        this.namaItem = namaItem;
        this.kelangkaan = kelangkaan;
        this.levelMinimal = levelMinimal;
    }

    public void setNamaItem(String namaItem) { this.namaItem = namaItem; }
    public void setKelangkaan(String kelangkaan) { this.kelangkaan = kelangkaan; }
    public void setIdItem(String idItem) { this.idItem = idItem; }
    public void setLevelMinimal(int levelMinimal) { this.levelMinimal = levelMinimal; }

    public String getIdItem() { return idItem; }
    public String getNamaItem() { return namaItem; }
    public String getKelangkaan() { return kelangkaan; }
    public int getLevelMinimal() { return levelMinimal; }

    public String tampilkanDetail() {
        return "ID: " + idItem + "\nNama: " + namaItem
             + "\nRarity: " + kelangkaan + "\nMin. Level: " + levelMinimal;
    }
}
