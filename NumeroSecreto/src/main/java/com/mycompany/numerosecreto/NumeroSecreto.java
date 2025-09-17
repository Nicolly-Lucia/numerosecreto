/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numerosecreto;

/**
 *
 * @author FATEC ZONA LESTE
 */

import java.util.Random;
import java.util.Scanner;

public class NumeroSecreto {
    public static void main(String[] args) {
        
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        
        try {
        
        int numeroSecreto = random.nextInt(10) + 1; // Gera número entre 1 e 10
        int tentativas = 0;
        int palpite;
        boolean acertou = false;
        
        System.out.println("Adivinhe o número secreto!");
        System.out.println("Adivinhe o número entre 1 e 10!");
        
        // Usando do e while para fazer um loop
        do {
            System.out.print("Seu palpite: ");
            palpite = scanner.nextInt();
            tentativas++; // substitui o tentativas = tentativas + 1, por preferência mesmo
            
            // Usando if para verificar o palpite
            if (palpite < 1 || palpite > 10) {
                System.out.println("Por favor, digite um número entre 1 e 10.");
            } else if (palpite < numeroSecreto) {
                System.out.println("Muito baixo! Tente novamente.");
            } else if (palpite > numeroSecreto) {
                System.out.println("Muito alto! Tente novamente.");
            } else {
                acertou = true;
            }
        } while (!acertou); // Continua até o usuário acertar
        
        // Usando switch-case para mensagens diferentes dependendo das tentativas
        switch (tentativas) {
            case 1:
                System.out.println("\nParabéns! Você acertou de primeira!");
                break;
            case 2:
            case 3:
                System.out.println("\nParabéns! Você acertou em pouquíssimas tentativas!");
                break;
            case 4:
            case 5:
                System.out.println("\nParabéns! Você poderia ter sido melhor!");
                break;
            default:
                System.out.println("\nFinalmente você conseguiu!");
                break;
        }
        
        System.out.println("O número era " + numeroSecreto + " e você acertou em " + tentativas + " tentativas.");
        
        
        } catch (Exception e) {
            System.out.println("Número inválido, digite números inteiros de 1 a 10!");
        } finally {


        scanner.close();
        }
    }
}