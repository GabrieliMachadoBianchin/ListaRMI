import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class StringClient {
    public static void main(String[] args) {
        // Validação básica de argumentos
        if (args.length < 2) {
            System.out.println("Uso: java StringClient <Operacao> <String> [ParametroExtra]");
            System.out.println("Operacoes: P, 1, +, -, V, C, A, Z, W, F");
            return;
        }

        try {
            // Conecta ao registro na máquina local (localhost)
            Registry registry = LocateRegistry.getRegistry("localhost");
            // Busca o objeto remoto
            StringService stub = (StringService) registry.lookup("StringService");

            String operacao = args[0];
            String texto = args[1];
            
            // Variáveis auxiliares
            String resultadoStr;
            int resultadoInt;
            boolean resultadoBool;

            switch (operacao) {
                case "P": // Palíndromo
                    resultadoBool = stub.verificarPalindromo(texto);
                    System.out.println("Resposta: " + resultadoBool);
                    break;
                case "1": // Inverter 
                case "I":
                    resultadoStr = stub.inverterString(texto);
                    System.out.println("Resposta: " + resultadoStr);
                    break;
                case "+": // Maiúsculas
                    resultadoStr = stub.paraMaiusculas(texto);
                    System.out.println("Resposta: " + resultadoStr);
                    break;
                case "-": // Minúsculas
                    resultadoStr = stub.paraMinusculas(texto);
                    System.out.println("Resposta: " + resultadoStr);
                    break;
                case "V": // Contar Vogais
                    resultadoInt = stub.contarVogais(texto);
                    System.out.println("Resposta: " + resultadoInt);
                    break;
                case "C": // Contar Consoantes
                    resultadoInt = stub.contarConsoantes(texto);
                    System.out.println("Resposta: " + resultadoInt);
                    break;
                case "A": // Apenas Vogais
                    resultadoStr = stub.apenasVogais(texto);
                    System.out.println("Resposta: " + resultadoStr);
                    break;
                case "Z": // Apenas Consoantes
                    resultadoStr = stub.apenasConsoantes(texto);
                    System.out.println("Resposta: " + resultadoStr);
                    break;
                case "W": // Localizar Caractere
                    if (args.length < 3) {
                        System.out.println("Erro: A operacao W requer um terceiro argumento (caractere).");
                        return;
                    }
                    char car = args[2].charAt(0);
                    resultadoInt = stub.localizarCaractere(texto, car);
                    System.out.println("Resposta: " + resultadoInt);
                    break;
                case "F": // Localizar Substring
                    if (args.length < 3) {
                        System.out.println("Erro: A operacao F requer um terceiro argumento (substring).");
                        return;
                    }
                    String sub = args[2];
                    resultadoInt = stub.localizarSubstring(texto, sub);
                    System.out.println("Resposta: " + resultadoInt);
                    break;
                default:
                    System.out.println("Operacao desconhecida: " + operacao);
            }

        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.toString());
            e.printStackTrace();
        }
    }
}