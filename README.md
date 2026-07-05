# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi sederhana Sistem Manajemen Inventaris RPG menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa jumlah item, jenis item (Senjata atau Armor), beserta detail masing-masing seperti ID, nama, rarity, level minimal, attack power/defense power, dan tipe serang/slot armor. Aplikasi ini menampilkan detail seluruh item yang dimasukkan ke gudang, serta menyimpan laporannya ke dalam sebuah file teks.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Constructor, Mutator, Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `ItemGame`, `Senjata`, `Armor`, dan `InventarisBeraksi` adalah contoh dari class.

```bash
public abstract class ItemGame {
    ...
}

public class Senjata extends ItemGame {
    ...
}

public class Armor extends ItemGame {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `gudangItem[i] = new Senjata(id, nama, rarity, level, atk, tipe);` adalah contoh pembuatan object.

```bash
gudangItem[i] = new Senjata(id, nama, rarity, level, atk, tipe);
gudangItem[i] = new Armor(id, nama, rarity, level, def, slot);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `idItem`, `namaItem`, `kelangkaan`, `levelMinimal` adalah contoh atribut di `ItemGame`, sedangkan `attackPower`, `tipeSerang` di `Senjata` dan `defensePower`, `bagianTubuh` di `Armor` adalah atribut tambahan.

```bash
private String idItem;
private String namaItem;
private String kelangkaan;
private int levelMinimal;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `ItemGame`, `Senjata`, dan `Armor`, menggunakan `super(...)` untuk mewariskan data ke constructor induk.

```bash
public Senjata(String idItem, String namaItem, String kelangkaan, int levelMinimal,
               int attackPower, String tipeSerang) {
    super(idItem, namaItem, kelangkaan, levelMinimal);
    this.attackPower = attackPower;
    this.tipeSerang = tipeSerang;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNamaItem`, `setKelangkaan`, `setIdItem`, dan `setLevelMinimal` adalah contoh method mutator.

```bash
public void setNamaItem(String namaItem) { this.namaItem = namaItem; }
public void setKelangkaan(String kelangkaan) { this.kelangkaan = kelangkaan; }
public void setIdItem(String idItem) { this.idItem = idItem; }
public void setLevelMinimal(int levelMinimal) { this.levelMinimal = levelMinimal; }
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getIdItem`, `getNamaItem`, `getKelangkaan`, dan `getLevelMinimal` adalah contoh method accessor.

```bash
public String getIdItem() { return idItem; }
public String getNamaItem() { return namaItem; }
public String getKelangkaan() { return kelangkaan; }
public int getLevelMinimal() { return levelMinimal; }
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, seluruh atribut di `ItemGame`, `Senjata`, dan `Armor` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String idItem;
private int attackPower;
private int defensePower;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Senjata` dan `Armor` mewarisi `ItemGame` dengan sintaks `extends`.

```bash
public class Senjata extends ItemGame {
    ...
}
public class Armor extends ItemGame {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Pada kode ini, method `tampilkanDetail(int buffKaisar)` di `Senjata` merupakan overloading, dan method `tampilkanDetail()` di `Senjata` dan `Armor` merupakan override dari method `tampilkanDetail()` di `ItemGame`.

```bash
// Overriding
@Override
public String tampilkanDetail() {
    return super.tampilkanDetail() + "\nATK Power: " + attackPower + "\nTipe: " + tipeSerang;
}

// Overloading
public String tampilkanDetail(int buffKaisar) {
    int totalAtk = this.attackPower + buffKaisar;
    return super.tampilkanDetail() + "\nBase ATK: " + attackPower + " (Buffed: " + totalAtk + ")\nTipe: " + tipeSerang;
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `main` untuk menentukan jenis item yang dibuat.

```bash
if (pilihan.equals("1")) {
    ...
} else if (pilihan.equals("2")) {
    ...
} else {
    ...
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk meminta input dan menampilkan data item.

```bash
for (int i = 0; i < gudangItem.length; i++) {
    ...
}

for (ItemGame item : gudangItem) {
    System.out.println(item.tampilkanDetail());
}
```

12. **IO Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.print`/`println` untuk menampilkan output.

```bash
Scanner scanner = new Scanner(System.in);
System.out.print("Masukkan Nama Item: ");
String nama = scanner.nextLine();
```

13. **IO Stream** adalah pengembangan dari IO sederhana, digunakan untuk menulis data ke dalam file menggunakan package `java.io`. Pada kode ini, digunakan `BufferedWriter` dan `FileWriter` untuk menyimpan laporan seluruh item ke dalam file `laporan_inventaris.txt`.

```bash
try (BufferedWriter writer = new BufferedWriter(new FileWriter("laporan_inventaris.txt"))) {
    for (ItemGame item : gudangItem) {
        writer.write(item.tampilkanDetail());
        writer.newLine();
    }
    System.out.println("Laporan berhasil disimpan ke laporan_inventaris.txt");
} catch (IOException e) {
    System.out.println("Gagal menyimpan laporan: " + e.getMessage());
}
```

14. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `ItemGame[] gudangItem = new ItemGame[jumlah];` adalah contoh penggunaan array yang bersifat polimorfik, karena bisa menampung object `Senjata` maupun `Armor`.

```bash
ItemGame[] gudangItem = new ItemGame[jumlah];
gudangItem[i] = new Senjata(id, nama, rarity, level, atk, tipe);
gudangItem[i] = new Armor(id, nama, rarity, level, def, slot);
```

15. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani `NumberFormatException` pada saat input angka, dan `IOException` pada saat penyimpanan file.

```bash
try {
    jumlah = Integer.parseInt(scanner.nextLine());
} catch (NumberFormatException e) {
    System.out.println("Error: Jumlah harus berupa angka bulat! Set default ke 2.");
    jumlah = 2;
}
```

## Usulan Nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Muhammad Hersa Sugiannor
NPM: 2410010253
