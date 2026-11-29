/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codificadores;

/**
 *
 * @author criski
 */
public class Signos {
    public static String resultado(String signo){
        String simbolo = "";

        switch(signo){
            case "+":
                simbolo = "-";
                break;
            case "-":
                simbolo = "+";
                break;
        }

        return simbolo;
    }
    
}
