import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MahasiswaDAO dao = new MahasiswaDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah");
            System.out.println("2. Lihat");
            System.out.println("3. Hapus");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            int pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    sc.nextLine();

                    System.out.print("Nama: ");
                    String nama = sc.nextLine();

                    System.out.print("NIM: ");
                    String nim = sc.nextLine();

                    System.out.print("Jurusan: ");
                    String jurusan = sc.nextLine();

                    dao.insert(new Mahasiswa(nama, nim, jurusan));
                    break;

                case 2:
                    dao.read();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    dao.delete(id);
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}