import java.util.Scanner;

public class Survei14{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int [][] survei = new int [10][6];      //insisalisasi array 2
        int totalkeseluruhan=0;                 //deklarasi total keseluruhan
        System.out.println("");
        
        for(int i =0; i<10; i++){                                   //outer loop 10=jumlah responden
            System.out.println("Data dari responden ke-"+(i+1));
            for(int j=0; j<6; j++ ){        //inner loop memasukan nilai dari suatu pertanyaan dan dimasukan kedalam array
                System.out.print("Masukan Nilai dalam rentan 1-5 untuk pertanyaan ke-"+(j+1)+": ");
                survei[i][j] =sc.nextInt();
                if(survei[i][j]<1 || survei[i][j]>5){       //untuk membatasi user agar menginput dalam rentan 1-5
                    System.out.println("Nilai tidak valid masukan nilai kembali!");
                    j--;
                } 
                
            }
            System.out.println("");
        }
        System.out.println("============================================");
        for (int i=0; i<10; i++){
            int totalresponden =0;      //deklarasi total responden
            for(int j=0; j<6; j++){
                totalresponden += survei[i][j];     //menghitung keseluruhan total responden dari array
                totalkeseluruhan+=survei[i][j];     //menghitung total keseluruhan pertanyaan dari array
            }
            double ratarataResponden = totalresponden/6;    //Menghitung rata-rata responden
            System.out.println("Rata-rata responden "+(i+1)+(": ")+ratarataResponden);
        }
        System.out.println("=============================================");
        for(int j=0; j<6; j++){     //menghitung total responden
            int totalPertanyaan =0;
            for(int i=0; i<10; i++){    //menghitung nilai input responden dari suatu pertanyaan 
                totalPertanyaan+=survei[i][j];
            }
            double ratarataPertanyaan = totalPertanyaan/10;     //menghitung rata-rata nilai per pertanyaan 
            System.out.println("Rata-rata Pertanyaan "+(j+1)+(": ")+ratarataPertanyaan);
        }
        System.out.println("============================================");
        double ratarataKeseluruhan = totalkeseluruhan/60;   //menghitung rata-rata nilai keseluruhan pertanyaan dari setiap responden
        System.out.println("Rata-rata Keseluruhan survei: "+ratarataKeseluruhan);
        System.out.println("");
        sc.close();
    }
}
    
