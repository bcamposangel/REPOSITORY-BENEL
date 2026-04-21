/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Patron;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Angel
 */
public class Logger {
    private static Logger instancia;
    private List <String> historial;
    private Logger() {
        historial = new ArrayList<>();
    }
    
     public static Logger getInstance() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }
     
     public void registrar(String nivel, String mensaje) {
        LocalDateTime ahora = LocalDateTime.now();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String registro = "[" + nivel + "] " + ahora.format(formato) + " - " + mensaje;

        historial.add(registro);
    }

    public void imprimirHistorial() {
        for (String registro : historial) {
            System.out.println(registro);
        }
    }
}
