/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;


/**
 *
 * @author criski
 */
public class RandomMio {
    public String Random(){
        StringBuilder resultado = new StringBuilder();
        
        for (int i = 0; i < 18; i++) {
            int bit = (Math.random() < 0.75) ? 0 : 1;
            resultado.append(bit);
        }
        
        return resultado.toString();
    }
}
