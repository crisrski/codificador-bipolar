/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codificadores;

import java.util.Arrays;

/**
 *
 * @author criski
 */
public class B8ZS {
    public String[] CalcularB8ZS(int[] arreglo){
        String[] arregloB8ZS = new String[arreglo.length];
        Arrays.fill(arregloB8ZS, "0");

        String ultimoSigno = "-";
        int i = 0;

        while(i < arreglo.length){

            if(arreglo[i] == 1){
                ultimoSigno = Signos.resultado(ultimoSigno);
                arregloB8ZS[i] = ultimoSigno;
                i++;

            } else {
                int ceros = 0;

                while(i + ceros < arreglo.length
                        && arreglo[i + ceros] == 0
                        && ceros < 8){
                    ceros++;
                }

                if(ceros == 8){
                    String[] arregloSustituto = resultadoB8ZS(ultimoSigno);

                    System.arraycopy(arregloSustituto, 0, arregloB8ZS, i, 8);

                    ultimoSigno = arregloSustituto[7];
                    i += 8;

                } else {
                    i++;
                }
            }
        }

        return arregloB8ZS;
    }

    private String[] resultadoB8ZS(String signo){
        String[] arregloResultado;

        switch(signo){
            case "+":
                arregloResultado = new String[]{"0","0","0","+","-","0","-","+"};
                break;

            case "-":
                arregloResultado = new String[]{"0","0","0","-","+","0","+","-"};
                break;

            default:
                throw new IllegalArgumentException("Signo no válido");
        }

        return arregloResultado;
    } 
}
