import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Votacao2021 {
    public Votacao[] CarregaVotacao(Votacao[] vt){
        Random r = new Random();

        for(int i = 0; i < 200; i++){
            vt[i] = new Votacao();
        }

        for(int i = 0; i < 200; i++){
            vt[i].NumeroSecao = r.nextInt(10);
            vt[i].Candidato.Numero = r.nextInt(300);
        }
        System.out.println("Carregado com sucesso!");
        return vt;
    }

    public Votacao[] ClassificaVotacao(Votacao[] vt){
        Votacao aux = new Votacao();

        for(int i = 0; i < 200; i++){
            for(int j = i + 1; j < 200; j++){
                if(vt[i].NumeroSecao > vt[j].NumeroSecao){
                    aux = vt[j];
                    vt[j] = vt[i];
                    vt[i] = aux;
                }
            }
        }
        System.out.println("Classificada com sucesso!");
        return vt;
    }

    public String GravarVotacao(Votacao[] vt) throws IOException{
        String file = "Votação2021.txt";
        BufferedWriter gravador = new BufferedWriter(new FileWriter(file));

        for(int i = 0; i < 200; i++){
            gravador.write(Integer.toString(vt[i].NumeroSecao));
            gravador.newLine();
            gravador.write(Integer.toString(vt[i].Candidato.Numero));
            gravador.newLine();
        }
        System.out.println("Gravado com sucesso!");
        gravador.close();
        return file;
    }

    public void MenuVotacao(String file){
        Scanner sc = new Scanner(System.in);
        Votacao[] vt = new Votacao[200];
        int[] eleitoresSecao = new int[10];
        Candidato[] candidatos = new Candidato[300];
        int opc = 0;
        try{
            vt = LerVotacao(file);
            candidatos = CriarCandidatos(candidatos);
            while(opc!= 9){
                System.out.println("Escolha uma opção: \n1-Quantidade de eleitores por seção\n2-Número da Seção com maior e menor números de eleitores \n3-Quantidade de votos por candidato \n4-Exibir os 10 candidatos mais votados e suas quantidades \n9-Finalizar");
                opc = sc.nextInt();
    
                switch (opc) {
                    case 1:
                        eleitoresSecao = QtdEleitorSecao(vt, eleitoresSecao);
                        break;
                    case 2:
                        SecaoMaiorMenor(eleitoresSecao);
                        break;
                    case 3:
                        QtdVotosCandidato(vt, candidatos);
                        break;
                    case 4:
                        MaisVotados(vt, candidatos);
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
    }

    public Votacao[] LerVotacao(String file) throws IOException{
        Votacao[] vt = new Votacao[200];
        BufferedReader leitor = new BufferedReader(new FileReader(file));

        for(int i = 0; i < 200; i++){
            vt[i] = new Votacao();
        }
        for(int i = 0; i < 200; i++){
            vt[i].NumeroSecao = Integer.parseInt(leitor.readLine());
            vt[i].Candidato.Numero = Integer.parseInt(leitor.readLine());
        }
        leitor.close();
        return vt;
    }

    public Candidato[] CriarCandidatos(Candidato[] candidatos){
        for(int i = 0; i < 300; i++){
            candidatos[i] = new Candidato();
            candidatos[i].Numero = i;
        }
        return candidatos;
    }

    public int[] QtdEleitorSecao(Votacao[] vt, int[] eleitoresSecao){
        int secAnt = 0;
        int qtdSec = 0;

        for(int i = 0; i < 200; i++){
            if(i == 0){
                secAnt = vt[i].NumeroSecao;
                qtdSec++;
            }
            else if(vt[i].NumeroSecao == secAnt){
                qtdSec++;
            }
            else{
                eleitoresSecao[secAnt] = qtdSec;
                secAnt = vt[i].NumeroSecao;
                qtdSec = 0;
            }
            if(i == 199){
                eleitoresSecao[secAnt] = qtdSec;
            }
        }

        for(int i = 0; i < 10; i++){
            System.out.println("Eleitores na seção " + i + ": " + eleitoresSecao[i]);
        }
        return eleitoresSecao;
    }

    public void SecaoMaiorMenor(int[] eleitoresSecao){
        int maior = 0;
        int menor = 0;
        int numMaior = 0;
        int numMenor = 0;

        for(int i = 0; i < 10; i++){
            if(i == 0){
                maior = eleitoresSecao[i];
                menor = eleitoresSecao[i];
                numMaior = i;
                numMenor = i;
            }
            else if(eleitoresSecao[i] >= maior){
                maior = eleitoresSecao[i];
                numMaior = i;
            }
            else if(eleitoresSecao[i] <= menor){
                menor = eleitoresSecao[i];
                numMenor = i;
            }
        }
        System.out.println("Seção com maior nº de eleitores: " + numMaior + " Votos: " +maior);
        System.out.println("Seção com menor nº de eleitores: " + numMenor + " Votos: " + menor);
    }

    public void QtdVotosCandidato(Votacao[] vt, Candidato[] candidatos){
        for(int i = 0; i < 200; i++){
            candidatos[vt[i].Candidato.Numero].Votos++;
        }
        for(int i = 0; i < 300; i++){
            System.out.println("Votos do candidato " + i + ": " + candidatos[i].Votos);
        }
    }

    public void MaisVotados(Votacao[] vt, Candidato[] candidatos){
        Candidato aux = new Candidato();

        for(int i = 0; i < 300; i++){
            for(int j = i + 1; j < 300; j++){
                if(candidatos[i].Votos < candidatos[j].Votos){
                    aux = candidatos[i];
                    candidatos[i] = candidatos[j];
                    candidatos[j] = aux;
                }
            }
        }
        System.out.println("Candidatos mais votados:");
        for(int i = 0; i < 10; i++){
            System.out.println((i+1) + "º lugar: \nCandidato: " + candidatos[i].Numero + " \nVotos: " + candidatos[i].Votos);
        }

    }
}
