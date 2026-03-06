public class ComplejoHabitacional {

    public static void main(String[] args) {

        int torres = 7;
        int pisos = 20;
        int apartamentos = 6;

       
        int[][][] complejo = new int[torres][pisos][apartamentos];

        int totalHabitantes = 0;
        int totalDisponibles = 0;

     
        for (int t = 0; t < torres; t++) {
            for (int p = 0; p < pisos; p++) {
                for (int a = 0; a < apartamentos; a++) {

                    int habitantes = (int)(Math.random() * 6); 
                    complejo[t][p][a] = habitantes;

                    totalHabitantes += habitantes;

                    if (habitantes == 0) {
                        totalDisponibles++;
                    }
                }
            }
        }

        System.out.println("===== REPORTE COMPLEJO HABITACIONAL =====");

    
        for (int t = 0; t < torres; t++) {

            System.out.println("\n=================================");
            System.out.println("TORRE " + (t+1));
            System.out.println("=================================");

            int sumaTorre = 0;

            
            for (int p = 0; p < pisos; p++) {

                System.out.println("\nPiso " + (p+1));

                int sumaPiso = 0;

                
                for (int a = 0; a < apartamentos; a++) {

                    int habitantes = complejo[t][p][a];

                    int numeroApartamento = (p+1) * 100 + (a+1);

                    if (habitantes == 0) {

                        System.out.println("Apartamento " + numeroApartamento +
                                " -> EN ALQUILER");

                    } else {

                        System.out.println("Apartamento " + numeroApartamento +
                                " -> Habitantes: " + habitantes);

                    }

                    sumaPiso += habitantes;
                    sumaTorre += habitantes;
                }

                int promedioPiso = sumaPiso / apartamentos;

                System.out.println("Promedio de habitantes en este piso: " + promedioPiso);

            }

            int promedioTorre = sumaTorre / (pisos * apartamentos);

            System.out.println("\nPromedio de habitantes en la Torre " + (t+1) + ": " + promedioTorre);

        }

        
        System.out.println("\n=================================");
        System.out.println("TOTALES DEL COMPLEJO");
        System.out.println("=================================");

        System.out.println("Total de habitantes del complejo: " + totalHabitantes);

        System.out.println("Total de apartamentos disponibles: " + totalDisponibles);

    }
}