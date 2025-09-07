

package com.mycompany.temperaturas;

public class Temperaturas {

    public static void main(String[] args) {
     /*
        Crear una matriz 3D que represente los datos de temperaturas diarias en varias ciudades.
        En una dimensión, puedes tener diferentes ciudades, en otra dimensión,
        días de la semana (Lunes, Martes, Miércoles, etc.), y en la tercera dimensión, semanas.
*/
      
        // Nombres de ciudades, días y semanas
        String[] ciudades = {"Alamor", "Celica", "Machala"};
        String[] semanas = {"Semana 1", "Semana 2", "Semana 3"};
        String[] dias = {"lunes","martes","miercoles","jueves","viernes","sabado","domingo"};

        // temperaturas[ciudad][semana][dia]
        double[][][] temperaturas = {
            {   // Alamor
                {8.3,9.1,7.6,10.2,6.5,9.9,7.4},     // semana 1
                {9.3,15.9,12.7,11.0,9.8,8.4,9.0},  // semana 2
                {10.4,11.3,9.7,12.2,8.6,10.4,9.5}  // semana 3
            },
            {   // Celica
                {15.6,9.7,12.1,13.3,8.4,10.1,7.6}, 
                {15.8,11.0,9.3,13.2,13.0,12.4,9.7},
                {10.8,13.9,6.4,14.3,9.0,12.5,8.3}
            },
            {   // Machala
                {12.5,13.2,14.0,15.1,13.8,14.5,12.9}, 
                {14.0,15.1,13.3,12.1,16.0,14.5,14.0},
                {13.7,14.2,12.9,15.1,14.5,15.1,13.9}
            }
        };

        // Calcular y mostrar resultados
        for (int ciudad = 0; ciudad < ciudades.length; ciudad++) {
            System.out.println("Ciudad: " + ciudades[ciudad]);

            for (int semana = 0; semana < temperaturas[ciudad].length; semana++) {
                double suma = 0;
                for (int dia = 0; dia < temperaturas[ciudad][semana].length; dia++) {
                    suma += temperaturas[ciudad][semana][dia];
                }
                double promedio = suma / temperaturas[ciudad][semana].length;
                System.out.printf("%s: Promedio = %.2f\n", semanas[semana], promedio);
            }
            System.out.println();
        }
    }
}
    
