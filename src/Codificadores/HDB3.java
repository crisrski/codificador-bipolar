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
public class HDB3 {
    
    public String[] CalcularHDB3(int[] arreglo){
        return CalcularHDB3(arreglo, "-", 0);
    }

    public String[] CalcularHDB3(int[] arreglo, String ultimoSignoInicial, int paridadInicial){
        String[] arregloHDB3 = new String[arreglo.length];
        Arrays.fill(arregloHDB3, "0");

        int contadorUnos = paridadInicial;
        String ultimoSigno = ultimoSignoInicial;

        int i = 0;

        while(i < arreglo.length){

            if(arreglo[i] == 1){
                ultimoSigno = Signos.resultado(ultimoSigno);
                arregloHDB3[i] = ultimoSigno;

                contadorUnos++;
                i++;

            } else {
                int ceros = 0;

                while(i + ceros < arreglo.length 
                        && arreglo[i + ceros] == 0 
                        && ceros < 4){
                    ceros++;
                }

                if(ceros == 4){

                    if(contadorUnos % 2 == 0){
                        ultimoSigno = Signos.resultado(ultimoSigno);

                        arregloHDB3[i] = ultimoSigno;
                        arregloHDB3[i + 3] = ultimoSigno;
                    } else {
                        arregloHDB3[i + 3] = ultimoSigno;
                    }

                    contadorUnos = 0;
                    i += 4;

                } else {
                    i++;
                }
            }
        }

        return arregloHDB3;
    }
    
}
