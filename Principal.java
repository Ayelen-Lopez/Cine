import java.util.Scanner;
public class Principal{
    public static void main (String[] args){
        Scanner entrada = new Scanner(System.in);

        int nump;


            System.out.println("Bienvenido");
            System.out.println("Ingrese su nombre: ");
            String name = entrada.next();

            String [] pelis = {"1. Crepusculo Amancer", "2. La Monja", "3. 50 sombras de grey", "4. 365 dias","5. Lalaland", "6. Payaso It", "7. El Aro", "8. Choki", "9. Las tortugas Ninja", "10. Barnie"};

            System.out.println("¿Cuantas personas votaras?");
            nump = entrada.nextInt();
            entrada.nextLine();

            int [][] votos = new int [nump][pelis.length];
        //columnoas
            for (int i = 0; i < nump; i++){
            //filas
            System.out.println("Numero votantes -"+(i+1));
            for (int j = 0; j < pelis.length; j++){
                int voto;
                do{
                    System.out.println("Agrega la puntuacion q le daras a la peli" + pelis[j]+"(1 / 5)");
                    voto = entrada.nextInt();
                }while (voto < 1 || voto > 5);
                votos[i][j] = voto;
            }
            }
            int [] total = new 
            int [pelis.length];
            double [] prom = new
            double [pelis.length];
            for (int j = 0; j < pelis.length; j++){
                int suma = 0;
                for (int i = 0; i < nump; i++){
                    suma += votos [i][j];
                }
                total [j] = suma;
                prom[j] = (double) suma / nump;
            }
        int max = 0, min = 0;
        for (int j = 1; j < pelis.length; j++){
            if (total[j] > total [max]) max = j;
            if (total[j] < total [min]) min = j;
        }
        System.out.println("** Reporte Final**");
        System.out.println("Nombre del encuestado: "+name);
        for (int i = 0; i < nump; i++){
            System.out.println("Votante # "+(i+1)+": ");
            for (int j = 0; j < pelis.length; j++){
                System.out.println(pelis[j] += "=" + votos [i][j] + " ");
            }
            int mejor = 0; 
            int peor = 0;
            for (int j = 1; j < pelis.length; j++){
                if (votos [i][j] > votos [i][mejor]) mejor = j;
                if (votos [i][j] < votos [i][peor]) peor =j;
            }
            System.out.println("Mejor: "+pelis[mejor]+" Peor: "+pelis[peor]);
            System.out.println();
        }
        System.out.println("***** TOTAL DE PROMEDIOS ******");
        for (int j = 0; j < pelis.length; j++){
            System.out.println(pelis[j] + "= Total Votos: "+ total[j]+"\nPROMEDIO: "+ prom[j]);
        }
        System.out.println("Pelicula mas Votada: "+pelis[max]);
        System.out.println("Pelicula menos Votada: "+pelis[min]);
    
        for (int i = 0; i < pelis.length -1; i++){
            for (int j = 0; j < pelis.length -1 -i; j++){
                if (total[j] < total[j + 1]){
                    int n1 = total[j];
                    total[j] = total[j+1];
                    total[j +1] = n1;

                    String n2 = pelis[j];
                    pelis[j] = pelis[j +1];
                    pelis[j +1] = n2;
                }
            }
        }
        System.out.println("*** Peliculas de mayor a menor***");
        for (int j = 0; j < pelis.length; j++){
            System.out.println(pelis[j] + "="+total[j]);
        }
        System.out.println("**** GRAFICA DE VOTOS ****");
        for (int j = 0; j < pelis.length; j++){
            System.out.println(pelis[j]+": ");
            for (int k = 0; k < total[j]; k++){
                System.out.println("*");
            }
             System.out.println("("+ total[j]+ ")");
        }



    }
}