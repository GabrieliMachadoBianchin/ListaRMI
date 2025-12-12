import java.rmi.server.UnicastRemoteObject;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.RemoteException;

public class StringServer extends UnicastRemoteObject implements StringService {

    protected StringServer() throws RemoteException {
        super();
    }

    private boolean isVogal(char c) {
        return "AEIOUaeiou".indexOf(c) != -1;
    }

    @Override
    public boolean verificarPalindromo(String s) throws RemoteException {
        String invertida = new StringBuilder(s).reverse().toString();
        // Remove espaços e ignora case para verificação real, ou compara direto dependendo do rigor
        return s.replaceAll("\\s+", "").equalsIgnoreCase(invertida.replaceAll("\\s+", ""));
    }

    @Override
    public String inverterString(String s) throws RemoteException {
        return new StringBuilder(s).reverse().toString();
    }

    @Override
    public String paraMaiusculas(String s) throws RemoteException {
        return s.toUpperCase();
    }

    @Override
    public String paraMinusculas(String s) throws RemoteException {
        return s.toLowerCase();
    }

    @Override
    public int contarVogais(String s) throws RemoteException {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (isVogal(c)) count++;
        }
        return count;
    }

    @Override
    public int contarConsoantes(String s) throws RemoteException {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c) && !isVogal(c)) count++;
        }
        return count;
    }

    @Override
    public String apenasVogais(String s) throws RemoteException {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (isVogal(c)) sb.append(c);
        }
        return sb.toString();
    }

    @Override
    public String apenasConsoantes(String s) throws RemoteException {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c) && !isVogal(c)) sb.append(c);
        }
        return sb.toString();
    }

    @Override
    public int localizarCaractere(String s, char c) throws RemoteException {
        int index = s.indexOf(c);
        return (index == -1) ? -1 : index + 1;
    }

    @Override
    public int localizarSubstring(String s, String sub) throws RemoteException {
        int index = s.indexOf(sub);
        return (index == -1) ? -1 : index + 1;
    }

    public static void main(String[] args) {
        try {
            // Cria o registro RMI na porta padrão 1099, instancia o servidor e registra o serviço
            Registry registry = LocateRegistry.createRegistry(1099);
            StringServer server = new StringServer();
            registry.rebind("StringService", server);
            System.out.println("Servidor RMI pronto e aguardando conexões...");
        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.toString());
            e.printStackTrace();
        }
    }
}