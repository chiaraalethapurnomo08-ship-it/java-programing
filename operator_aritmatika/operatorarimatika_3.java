import java.io.*;
import javax.print.DocFlavor;

public class operatorarimatika {
    public static void main(string[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Inputkan nilai  a: ");
        int a = Integer.parseInt input.readLine());

        Meminta pengguna untuk memasukkan sebuah angka (a).
        
        Menyimpan angka tersebut dalam variabel a untuk dipakai di perhitungan selanjutnya (mungkin nanti akan ada operasi aritmatika).
        

        System.out.println("Inputkan nilai b:  ");
        int b = Integer.parseInts(input.readline());

        System.out.println("Inputkan nilai c: ");
        int c = Integer.parseInt(input.readline());

        int hasil = a + b * c;
        System.out.println("\(nMaka Hasil perhitunga = " + hasil);
Menerima input tiga buah angka dari user (a, b, c).


Menghitung hasil operasi a + b * c.


Menampilkan hasil perhitungan ke layar.