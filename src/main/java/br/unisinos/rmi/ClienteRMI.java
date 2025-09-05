package br.unisinos.rmi;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Cliente simples que consome o serviço remoto de Calculadora.
 */
public class ClienteRMI {

    public static void main(String[] args) {
        String host = "localhost";
        int porta = ServidorRMI.PORTA; // Mesma porta usada pelo servidor

        try {
            // Obtém referência ao registry remoto
            Registry registry = LocateRegistry.getRegistry(host, porta);
            System.out.println("[Cliente] Conectado ao registro RMI em " + host + ":" + porta);

            // Faz lookup do serviço pelo nome lógico
            Calculadora calculadora = (Calculadora) registry.lookup(ServidorRMI.NOME_SERVICO);
            System.out.println("[Cliente] Serviço '" + ServidorRMI.NOME_SERVICO + "' encontrado.");

            // Invoca métodos remotos como se fossem locais
            int a = 10, b = 5;
            System.out.println("[Cliente] somar(" + a + "," + b + ") = " + calculadora.somar(a, b));
            System.out.println("[Cliente] subtrair(" + a + "," + b + ") = " + calculadora.subtrair(a, b));
            System.out.println("[Cliente] multiplicar(" + a + "," + b + ") = " + calculadora.multiplicar(a, b));
            System.out.println("[Cliente] dividir(" + a + "," + b + ") = " + calculadora.dividir(a, b));
            try {
                calculadora.dividir(1, 0);
            } catch (ArithmeticException ex) {
                System.out.println("[Cliente] Exceção de aplicação recebida do servidor: " + ex.getMessage());
            }

        } catch (RemoteException e) {
            System.err.println("[Cliente] Erro de comunicação RMI: " + e.getMessage());
            e.printStackTrace();
        } catch (NotBoundException e) {
            System.err.println("[Cliente] Serviço não encontrado no registro: " + e.getMessage());
        }
    }
}
