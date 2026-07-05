public class Senjata extends ItemGame {
    private int attackPower;
    private String tipeSerang; 

    public Senjata(String idItem, String namaItem, String kelangkaan, int levelMinimal,
                   int attackPower, String tipeSerang) {
        super(idItem, namaItem, kelangkaan, levelMinimal);
        this.attackPower = attackPower;
        this.tipeSerang = tipeSerang;
    }

    public String tampilkanDetail(int buffKaisar) {
        int totalAtk = this.attackPower + buffKaisar;
        return super.tampilkanDetail() + "\nBase ATK: " + attackPower
             + " (Buffed: " + totalAtk + ")\nTipe: " + tipeSerang;
    }

    @Override
    public String tampilkanDetail() {
        return super.tampilkanDetail() + "\nATK Power: " + attackPower + "\nTipe: " + tipeSerang;
    }
}
