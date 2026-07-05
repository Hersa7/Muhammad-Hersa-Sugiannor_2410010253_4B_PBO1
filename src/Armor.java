public class Armor extends ItemGame {
    private int defensePower;
    private String bagianTubuh; 

    public Armor(String idItem, String namaItem, String kelangkaan, int levelMinimal,
                 int defensePower, String bagianTubuh) {
        super(idItem, namaItem, kelangkaan, levelMinimal);
        this.defensePower = defensePower;
        this.bagianTubuh = bagianTubuh;
    }

    @Override
    public String tampilkanDetail() {
        return super.tampilkanDetail() + "\nDEF Power: " + defensePower + "\nSlot: " + bagianTubuh;
    }
}
