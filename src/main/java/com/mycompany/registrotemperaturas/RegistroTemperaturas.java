package com.mycompany.registrotemperaturas;
public class RegistroTemperaturas {
    public static void main(String[] args) {
        // definir lista de ciudades
        String[] ciudades = {"Quito", "Guayaquil"};

        // definir lista de días
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        // definir lista de semanas
        int numSemanas = 2;

        // definir matriz 3D de temperaturas [ciudad][día][semana]
        double[][][] temperaturas = new double[ciudades.length][dias.length][numSemanas];

        // Llenar temperaturas
        // Quito - Semana 1
        temperaturas[0][0][0] = 18.5;
        temperaturas[0][1][0] = 19.0;
        temperaturas[0][2][0] = 17.8;
        temperaturas[0][3][0] = 18.2;
        temperaturas[0][4][0] = 19.1;
        temperaturas[0][5][0] = 20.0;
        temperaturas[0][6][0] = 19.5;

        // Quito - Semana 2
        temperaturas[0][0][1] = 19.2;
        temperaturas[0][1][1] = 18.8;
        temperaturas[0][2][1] = 18.5;
        temperaturas[0][3][1] = 19.0;
        temperaturas[0][4][1] = 19.7;
        temperaturas[0][5][1] = 20.3;
        temperaturas[0][6][1] = 20.1;

        // Guayaquil - Semana 1
        temperaturas[1][0][0] = 28.0;
        temperaturas[1][1][0] = 27.5;
        temperaturas[1][2][0] = 28.3;
        temperaturas[1][3][0] = 27.8;
        temperaturas[1][4][0] = 29.0;
        temperaturas[1][5][0] = 29.5;
        temperaturas[1][6][0] = 29.2;

        // Guayaquil - Semana 2
        temperaturas[1][0][1] = 28.5;
        temperaturas[1][1][1] = 28.0;
        temperaturas[1][2][1] = 28.7;
        temperaturas[1][3][1] = 28.2;
        temperaturas[1][4][1] = 29.3;
        temperaturas[1][5][1] = 29.8;
        temperaturas[1][6][1] = 29.5;

        // Calcular promedios
        for (int ciudad = 0; ciudad < ciudades.length; ciudad++) {
            System.out.println("Ciudad: " + ciudades[ciudad]);

            for (int semana = 0; semana < numSemanas; semana++) {
                double suma = 0.0;

                for (int dia = 0; dia < dias.length; dia++) {
                    suma += temperaturas[ciudad][dia][semana];
                }

                double promedio = suma / dias.length;
                System.out.printf("  Semana %d: Promedio = %.2f °C%n", semana + 1, promedio);
            }
            System.out.println();
        }
    }
}
