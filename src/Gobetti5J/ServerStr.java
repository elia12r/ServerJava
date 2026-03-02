/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gobetti5J;
import java.io.*;
import java.net.*;
import java.util.*;
/**
 *
 * @author Administrator
 */
public class ServerStr 
{
    ServerSocket server = null;
    Socket client = null;
    String stringaRicevuta = null;
    String stringaModificata = null;
    BufferedReader inDalClient;
    DataOutputStream outVersoClient;
    
    public Socket attendi()
    {
        try
                {
                    System.out.println("1 SERVER partito in esecuzione...");
                    //creo un server sulla porta 6789
                    server = new ServerSocket (6789);
                    //rimane in attesa di un client
                    client = server.accept();
                    //chiudo il server per inibire altri client
                    server.close();
                    //associo due oggetti al socket del client per effettuare la scrittura e la lettura
                    inDalClient = new BufferedReader(new InputStreamReader(client.getInputStream()));
                    outVersoClient = new DataOutputStream(client.getOutputStream());
                } 
        catch (Exception e)
                {
                    System.out.println(e.getMessage());
                    System.out.println("Errore durante l'istanza del server!");
                    System.exit(1);
                }
        return client;                
    }
    public void comunica()
    {
        try
            {
                //rimango in attesa della riga trasmessa dal client
                System.out.println("3 benvenuto client, scrivi una frase e la trasformo in maiuscolo. Attendo...");
                stringaRicevuta = inDalClient.readLine();
                System.out.println("6 ricevuta la stringa dal cliente:" + stringaRicevuta);
            
                //la modifica e la rispedisco al client
                stringaModificata = stringaRicevuta.toUpper();
                System.out.println("7 invioi la stringa modificata al client...");
                outVersoClient.writeBytes(stringaModificata + '\n');
            
                System.out.println("9 Server: fne elaborazione...nuona notte!");
                client.close();         
            }
        catch (Exception e)
                {
                    System.out.println(e.getMessage());
                    System.out.println("Errore durante l'istanza del server!");
                    System.exit(1);
                }
    }
}
