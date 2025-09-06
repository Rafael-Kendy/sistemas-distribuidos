//Rafael Kendy Naramoto Lopes, 2478544

package lab2;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    
    private static Socket socket;
    private static DataInputStream entrada;
    private static DataOutputStream saida;
    
    private int porta=5000;
    
    public void iniciar(){
    	System.out.println("Cliente iniciado na porta: "+porta);
    	
    	try {
            //Recebe do usuario algum valor
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            
            int valor = 0;
            System.out.println("Escolha uma das opções a seguir:");
            System.out.println("\t1 - Receber uma fortuna.\n\t2 - Escrever fortuna.");
            while(valor!=1 && valor!=2){
                valor = Integer.parseInt(br.readLine());
                
                if(valor!=1 && valor!=2){
                    System.out.println("Por favor, digite uma das opções disponíveis.");
                }
            }
            if(valor==1){
                this.read();
            }else if(valor==2){
                this.write();
            }
            
            //Recebe-se o resultado do servidor
            //String resultado = entrada.readUTF();
            
            //Mostra o resultado na tela
            //System.out.println(resultado);
            
            //socket.close();
            
        } catch(Exception e) {
        	e.printStackTrace();
        }
    }//iniciar
    
    public void read(){
        try{
            socket = new Socket("127.0.0.1", porta);
            entrada = new DataInputStream(socket.getInputStream());
            saida = new DataOutputStream(socket.getOutputStream());
            
            String json = "{\"method\": \"read\", \"args\": [\"\"] }";
            saida.writeUTF(json);
            
            String resul = entrada.readUTF();
            System.out.println("Resposta do servidor:\n"+resul);
            
            socket.close();
        } catch(Exception e) {
        	e.printStackTrace();
        }
    }//read
    
    public void write(){
        try{
            socket = new Socket("127.0.0.1", porta);
            entrada = new DataInputStream(socket.getInputStream());
            saida = new DataOutputStream(socket.getOutputStream());
            
            Scanner scanner = new Scanner(System.in);
            StringBuilder msg = new StringBuilder();
            String linha;
            
            System.out.println("\nEscreva uma nova fortuna (ENTER+% para finalizar):");
            while(true){
                linha = scanner.nextLine();
                if(linha.equals("%")){ break; }
                msg.append(linha).append("\n");
            }
            
            String json = "{\"method\": \"write\", \"args\": [\""+msg+"\"] }";
            saida.writeUTF(json);
            
            String resul = entrada.readUTF();
            System.out.println("\nResposta do servidor:\n"+resul);
            
            socket.close();
        } catch(Exception e) {
        	e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        new Cliente().iniciar();
    }
    
}
