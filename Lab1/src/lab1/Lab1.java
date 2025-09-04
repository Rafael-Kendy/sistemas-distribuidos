//Rafael Kendy Naramoto Lopes, 2478544

package lab1;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Lab1 {

    public final static Path path = Paths.get("fortune-br.txt");
    private int NUM_FORTUNES = 0;

    public class FileReader {

        public int countFortunes() throws FileNotFoundException {
            int lineCount = 0;
            InputStream is = new BufferedInputStream(new FileInputStream(path.toString()));
            
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                String line = "";
                while (!(line == null)) {
                    if (line.equals("%"))
                        lineCount++;
                        line = br.readLine();
                    }// fim while
                    System.out.println("Quantidade de fortunas encontradas:");
                    System.out.println(lineCount);
                    
                    } catch (IOException e) {
                        System.out.println("SHOW: Excecao na leitura do arquivo.");
                    }
                    return lineCount;
		}

	public void parser(HashMap<Integer, String> hm) throws FileNotFoundException {
            InputStream is = new BufferedInputStream(new FileInputStream(path.toString()));
            
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
                int lineCount = 0;
                String line = "";
                    
                while (!(line == null)) {
                    if (line.equals("%")) lineCount++;

                    line = br.readLine();
                    StringBuffer fortune = new StringBuffer();
                    while (!(line == null) && !line.equals("%")) {
                        fortune.append(line + "\n");
                        line = br.readLine();
                        // System.out.print(lineCount + ".");
                    }

                    hm.put(lineCount, fortune.toString());
                    //System.out.println(fortune.toString());
                    //System.out.println(lineCount);
                }// fim while

            } catch (IOException e) {
                System.out.println("SHOW: Excecao na leitura do arquivo.");
            }
        }

        
	public void read(HashMap<Integer, String> hm) throws FileNotFoundException {
            //exercicio 1
            if(NUM_FORTUNES==0){
                System.out.println("Nenhuma fortuna foi encontrada.");
                return;
            }
                        
            SecureRandom rand = new SecureRandom();
            int num = rand.nextInt(NUM_FORTUNES);
                        
            String msg = hm.get(num);
            System.out.println("\n\nFortuna aleatória:\n" + msg);     
	}

        
	public void write(HashMap<Integer, String> hm) throws FileNotFoundException {
            //exercicio 2
            Scanner scanner = new Scanner(System.in);
            StringBuilder msg = new StringBuilder();
            String linha;
            
            System.out.println("\nEscreva uma nova fortuna (ENTER+% para finalizar):");
            while(true){
                linha = scanner.nextLine();
                if(linha.equals("%")){ break; }
                msg.append(linha).append("\n");
            }
            
            String arq = "fortune-br.txt";
            try(BufferedWriter writer = new BufferedWriter(new FileWriter(arq, true))){
                writer.write("\n%\n");
                writer.write(msg.toString());
                System.out.println("\nFortuna salva em "+arq);
            }catch (IOException e){
                System.out.println("Erro ao salvar arquivo: "+e.getMessage());
            }
            scanner.close();
            
            
	}
    }//FileReader

	public void iniciar() {

		FileReader fr = new FileReader();
		try {
			NUM_FORTUNES = fr.countFortunes();
			HashMap hm = new HashMap<Integer, String>();
			fr.parser(hm);
			fr.read(hm);
			fr.write(hm);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		new Lab1().iniciar();
	}

}

