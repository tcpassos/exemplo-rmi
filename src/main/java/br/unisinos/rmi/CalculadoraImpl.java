package br.unisinos.rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementação da interface remota Calculadora.
 * Ao estender UnicastRemoteObject, o objeto é automaticamente exportado para receber
 * chamadas remotas.
 */
public class CalculadoraImpl extends UnicastRemoteObject implements Calculadora {

    /**
     * O construtor precisa declarar RemoteException porque a superclasse pode lançar
     * ao tentar exportar o objeto.
     */
    public CalculadoraImpl() throws RemoteException {
        super();
    }

    @Override
    public int somar(int a, int b) throws RemoteException {
        return a + b;
    }

    @Override
    public int subtrair(int a, int b) throws RemoteException {
        return a - b;
    }

    @Override
    public int multiplicar(int a, int b) throws RemoteException {
        return a * b;
    }

    @Override
    public int dividir(int a, int b) throws RemoteException {
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return a / b;
    }
}
