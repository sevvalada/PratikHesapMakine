import java.util.Scanner;
public class hesapMakinesi {
    static void main() {
        Scanner input = new Scanner(System.in);
        int a,b,select;
        System.out.println("Bir Sayı Giriniz :");
        a=input.nextInt();
        System.out.println("İkinci Sayıyı Giriniz :");
        b=input.nextInt();
        System.out.println("Seçim Yapınız:");
        System.out.println("1-Toplama\n2-Çıkarma\n3-Bölme\n4-Çarpma\n");
        select = input.nextInt();
        switch (select) {

            case 1:
                System.out.println("Toplama : "+(a+b));
                break;
                case 2:
                    System.out.println("Çıkarma"+(a-b));
                    break;
                    case 3:
                        if(b!=0){

                            System.out.println("Bölme:"+(a/b));

                        }
                        else{
                            System.out.println("Bir Sayı Sıfıra Bölünemez");
                        }

                        break;
                        case 4:
                            System.out.println("Çarpma"+(a*b));
                            break;
            default:
                System.out.println("Yanlış numara girdiniz");
                break;


        }

    }
}

