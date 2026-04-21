/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2;

import Patron.Logger;

/**
 *
 * @author Angel
 */
public class Ejercicio2 {

    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        logger1.registrar("INFO", "Usuario inicio sesion");

        // Módulo Transferencia
        Logger logger2 = Logger.getInstance();
        logger2.registrar("INFO", "Transferencia realizada por S/500");

        // Módulo Retiro
        Logger logger3 = Logger.getInstance();
        logger3.registrar("ADVERTENCIA", "Retiro de efectivo S/200");

        // Imprimir todo el historial
        Logger loggerFinal = Logger.getInstance();
        loggerFinal.imprimirHistorial();

    }
}
