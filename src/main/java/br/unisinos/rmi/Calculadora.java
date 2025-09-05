package br.unisinos.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface remota de um serviço de Calculadora exposta via RMI.
 */
public interface Calculadora extends Remote {

    /**
     * Soma dois inteiros.
     * @param a primeiro operando
     * @param b segundo operando
     * @return soma de a + b
     * @throws RemoteException se ocorrer erro de comunicação remota
     */
    int somar(int a, int b) throws RemoteException;

    /**
     * Subtrai dois inteiros.
     * 
     * @param a primeiro operando
     * @param b segundo operando
     * @return resultado de a - b
     * @throws RemoteException se ocorrer erro de comunicação remota
     */
    int subtrair(int a, int b) throws RemoteException;

    /**
     * Multiplica dois inteiros.
     * @param a primeiro operando
     * @param b segundo operando
     * @return resultado de a * b
     * @throws RemoteException se ocorrer erro de comunicação remota
     */
    int multiplicar(int a, int b) throws RemoteException;

    /**
     * Divide dois inteiros (divisão inteira). Lança ArithmeticException se b == 0
     * que será propagada ao cliente encapsulada por RemoteException em alguns casos,
     * ou diretamente como exceção da aplicação.
     * @param a primeiro operando
     * @param b segundo operando
     * @return resultado de a / b
     * @throws RemoteException se ocorrer erro de comunicação remota
     */
    int dividir(int a, int b) throws RemoteException;
}
