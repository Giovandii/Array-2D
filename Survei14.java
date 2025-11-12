import java.util.Scanner;

public class Survei14{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        int [][] survei = new int [10][6];
        int totalkeseluruhan=0;
        
        for(int i =0; i<10; i++){
            System.out.println("Data dari responden ke-"+(i+1));
            for(int j=0; j<6; j++ ){
                System.out.println("Masukan Nilai dalam rentan 1-5 untuk pertanyaan ke-"+(j+1)+": ");
                survei[i][j] =sc.nextInt();
            }
        }
        for (int i=0; i<10; i++){
            int totalresponden =0;
            for(int j=0; j<6; j++){
                totalresponden += survei[i][j];
                totalkeseluruhan+=survei[i][j];
            }
            double ratarataResponden = totalresponden/6;
            System.out.println("Rata-rata responden "+(i+1)+(": ")+ratarataResponden);
        }
        for(int j=0; j<6; j++){
            int totalPertanyaan =0;
            for(int i=0; i<10; i++){
                totalPertanyaan+=survei[i][j];
            }
            double ratarataPertanyaan = totalPertanyaan/10;
            System.out.println("Rata-rata Pertanyaan "+(j+1)+(": ")+ratarataPertanyaan);
        }
        double ratarataKeseluruhan = totalkeseluruhan/60;
        System.out.println("Rata-rata Keseluruhan survei: "+ratarataKeseluruhan);
        sc.close();
    }
}
    
