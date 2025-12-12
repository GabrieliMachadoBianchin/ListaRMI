import java.rmi.Remote;
import java.rmi.RemoteException;

public interface StringService extends Remote {
    // P: verifica se é palíndromo
    boolean verificarPalindromo(String s) throws RemoteException;
    
    // I: inverte a string
    String inverterString(String s) throws RemoteException;
    
    // +: converte para maiúsculas
    String paraMaiusculas(String s) throws RemoteException;
    
    // -: converte para minúsculas 
    String paraMinusculas(String s) throws RemoteException;
    
    // V: conta vogais
    int contarVogais(String s) throws RemoteException;
    
    // C: conta consoantes
    int contarConsoantes(String s) throws RemoteException;
    
    // A: retorna apenas vogais
    String apenasVogais(String s) throws RemoteException;
    
    // Z: retorna apenas consoantes
    String apenasConsoantes(String s) throws RemoteException;
    
    // W: localiza caractere (retorna índice ou -1)
    int localizarCaractere(String s, char c) throws RemoteException;
    
    // F: localiza substring (retorna índice ou -1)
    int localizarSubstring(String s, String sub) throws RemoteException;
}