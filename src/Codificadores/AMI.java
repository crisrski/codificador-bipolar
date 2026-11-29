/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codificadores;

/**
 *
 * @author criski
 */
public class AMI {
    public String[] CalcularAMI(int[] arreglo){
        String[] arregloAMI = new String[arreglo.length];
        String ultimoSigno = "-";

        for(int i = 0; i < arreglo.length; i++){
            if(arreglo[i] == 1){
                ultimoSigno = Signos.resultado(ultimoSigno);
                arregloAMI[i] = ultimoSigno;
            } else {
                arregloAMI[i] = "0";
            }
        }

        return arregloAMI;
    }
}
