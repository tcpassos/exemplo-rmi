package br.unisinos.rmi;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Classe responsável por iniciar o servidor RMI.
 * Ela cria o registro RMI na porta desejada, instancia a implementação
 * do serviço e registra o objeto remoto com um nome lógico.
 */
public class ServidorRMI {

    // Nome lógico que o serviço será exposto no registro
    public static final String NOME_SERVICO = "CalculadoraService";

    // Porta padrão do registry RMI
    public static final int PORTA = 1099;

    public static void main(String[] args) {
        try {
            // Cria um registro RMI rodando localmente na porta especificada
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(PORTA);
                System.out.println("[Servidor] Registro RMI criado na porta " + PORTA);
            } catch (RemoteException e) {
                // Se já existir, apenas obtém referência
                registry = LocateRegistry.getRegistry(PORTA);
                System.out.println("[Servidor] Registro RMI já existente encontrado na porta " + PORTA);
            }

            // Instancia a implementação do serviço remoto
            Calculadora calculadora = new CalculadoraImpl();
            System.out.println("[Servidor] Objeto CalculadoraImpl instanciado e exportado.");

            // Registra o objeto com um nome. Sobrescreve se já existir
            registry.rebind(NOME_SERVICO, calculadora);
            System.out.println("[Servidor] Serviço registrado com nome: " + NOME_SERVICO);

            // Mantém o servidor ativo
            System.out.println("[Servidor] Servidor RMI pronto");
        } catch (RemoteException e) {
            System.err.println("[Servidor] Erro remoto: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
