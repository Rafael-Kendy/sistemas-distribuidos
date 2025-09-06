//Rafael Kendy Naramoto Lopes, 2478544

package lab2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.*;
import java.security.SecureRandom;
import java.util.*;

public class Servidor {

    private static Socket socket;
    private static ServerSocket server;

    private static DataInputStream entrada; 
    private static DataOutputStream saida;

    private int porta = 5000;
    public final static Path path = Paths.get("fortune-br");
    private final List<String> fortunes = new ArrayList<>();
    private final SecureRandom rand = new SecureRandom();
    
    public String lerFortuna() {
        try (BufferedReader br = Files.newBufferedReader(path)) {
            StringBuilder msg = new StringBuilder();
            String linha;

            while ((linha=br.readLine()) != null) {
                if (linha.equals("%")) {
                    if (msg.length() > 0) {
                        fortunes.add(msg.toString().trim());
                        msg.setLength(0);
                    }
                } else {
                    msg.append(linha).append("\n");
                }
            }
            //caso nao termine com %
            if (msg.length() > 0) {
                fortunes.add(msg.toString().trim());
            }

            if (fortunes.isEmpty()) {
                return "Nenhuma fortuna disponível.";
            }
            int idx = rand.nextInt(fortunes.size());
            return fortunes.get(idx);
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
            return null;
        }
    }//lerFortuna
    
    public String escreverFortuna(String msg){
        String arq = "fortune-br";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arq, true))) {
            writer.write("\n%\n"); //separador de fortunas
            writer.write(msg.trim() + "\n");
            return (msg.trim() + "\n");
        } catch (IOException e) {
            System.out.println("Erro ao escrever arquivo: " + e.getMessage());
            return null;
        }
    }//escreverFortuna

    public void iniciar() {            
        System.out.println("Servidor iniciado na porta: " + porta);
        try {
            // Criar porta de recepcao
            server = new ServerSocket(porta);
            socket = server.accept();  //Processo fica bloqueado, ah espera de conexoes

            System.out.println("Conexão recebida.");

            // Criar os fluxos de entrada e saida
            entrada = new DataInputStream(socket.getInputStream());
            saida = new DataOutputStream(socket.getOutputStream());

            // Recebimento do valor inteiro
            String json = entrada.readUTF();
            System.out.println(json);

            String msg="";
            String resp = "\n{\n\"resul\": \"false\"\n}\n";
            if(json.contains("\"method\": \"read\"")){
                msg = this.lerFortuna();
                if(msg!=null){
                    resp = "{\n\"resul\": \""+msg+"\"\n{\n";
                }
                
            }else if(json.contains("\"method\": \"write\"")){
                int start = json.indexOf("[\"")+2;
                int end = json.indexOf("\"]");
                
                if (start>1 && end>start) {
                    String fortuna = json.substring(start, end);
                    msg = this.escreverFortuna(fortuna);
                }
                if(msg!=null){
                    resp = "{\n\"resul\": \""+msg+"\"\n{\n";
                }
            }
            
            saida.writeUTF(resp);
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Servidor().iniciar();
    }

}