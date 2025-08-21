import java.io.IOException;
import java.util.Scanner;

public class ClassePrincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Votacao2021 vt21 = new Votacao2021();
        Votacao vt[] = new Votacao[200];
        String file = "";
        int opc = 0;
        
        try{
            while(opc!= 9){
                System.out.println("Escolha uma opção: \n1-Carregar seção/número do eleitor \n2-Classificar por seção \n3-Gravar registros \n4-Mostrar indicadores \n9-Finalizar");
                opc = sc.nextInt();
    
                switch (opc) {
                    case 1:
                        vt = vt21.CarregaVotacao(vt);
                        break;
                    case 2:
                        vt = vt21.ClassificaVotacao(vt);
                        break;
                    case 3:
                        file = vt21.GravarVotacao(vt);
                        break;
                    case 4:
                        vt21.MenuVotacao(file);
                        break;
                    case 9:
                        System.out.println("Fim!");
                        break;
                    default:
                        System.out.println("Valor inválido!");
                        break;
                }
            }  
        }
        catch(IOException e){
            e.getMessage();
        }
        sc.close();
    }
}
