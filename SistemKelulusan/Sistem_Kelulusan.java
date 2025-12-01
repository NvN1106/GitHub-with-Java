package SistemKelulusan;
import java.util.Scanner;

public class Sistem_Kelulusan {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukan Jumlah Data Mahasiswa :");
        int jumlah = in.nextInt();
        in.nextLine();

        String[] nim = new String[jumlah];
        double[] nilai_uts = new double[jumlah];
        double[] nilai_uas = new double[jumlah];
        double[] nilai_total = new double[jumlah];
        String[] grade = new String[jumlah];
        String[] keterangan = new String[jumlah];

        for (int i = 0; i<jumlah; i++){
            System.out.println("Data ke - " + (i+1));
            System.out.print("Masukan NIM Mahasiswa :");
            nim[i]=in.next();
            
            System.out.print("Masukan Nilai UTS Mahasiswa:");
            nilai_uts[i]=in.nextDouble();
            
            System.out.print("Masukan Nilai UAS Mahasiswa:");
            nilai_uas[i]=in.nextDouble();
            in.nextLine();
            
            nilai_total[i] = (nilai_uts[i]+nilai_uas[i])/2.0;

            if(nilai_total[i]>=90) grade[i]="A";
            else if (nilai_total[i]>=80) grade[i]="B+";
            else if (nilai_total[i]>=70) grade[i]="B";
            else if (nilai_total[i]>=60) grade[i]="C+";
            else if (nilai_total[i]>=50) grade[i]="C";
            else if (nilai_total[i]>=40) grade[i]="D";
            else if (nilai_total[i]>=30) grade[i]="E";
            else if (nilai_total[i]<29) grade[i]="F";

            if(nilai_total[i]>=50) keterangan[i]="Lulus";
            else keterangan[i]="Tidak Lulus";

        }
        System.out.println("=======================================================================================");
        System.out.println("NIM\t\tNilai UTS\tNilai UAS\tTotal\t\tGrade\tKeterangan");
        System.out.println("=======================================================================================");

        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%s\t%.0f\t\t%.0f\t\t%.6f\t%s\t%s\n",
                    nim[i], nilai_uts[i], nilai_uas[i], nilai_total[i], grade[i], keterangan[i]);
        }

        


    }

    
}