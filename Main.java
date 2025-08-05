import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        boolean salir = false;
        Entrenador entrenador1 = null;
        Entrenador entrenador2 = null;
        while(!salir){
            System.out.println("Bienvenido al juego de Digimones");
            System.out.println("1. Registrar entrenador");
            System.out.println("2. Jugar partida");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            Scanner scanner = new Scanner(System.in);
            int opcion = scanner.nextInt();
            if(opcion == 1) {
                System.out.print("Ingrese el nombre del entrenador: ");
                String nombre = scanner.next();
                Entrenador entrenador = new Entrenador(nombre);
                for (int i = 0; i < 3; i++) {
                    System.out.println("Ingrese el Digimon a agregar ");
                    System.out.println("1. Fuegomon. Ataque: 70, Defensa: 40, Tipo: Fuego, Digievolución: +15% de ataque con 30% de probabilidad.");
                    System.out.println("2. Aguamon. Ataque: 60, Defensa: 50, Tipo: Agua, Digievolución: +10% de defensa con 20% de probabilidad.");
                    System.out.println("3. Plantamon. Ataque: 80, Defensa: 30, Tipo: Planta, Digievolución: +20% de ataque con 25% de probabilidad.");
                    System.out.println("4. Electromon. Ataque: 90, Defensa: 20, Tipo: Eléctrico, Digievolución: +25% de ataque con 15% de probabilidad.");
                    System.out.println("5. Volcamon. Ataque: 50, Defensa: 60, Tipo: Fuego, Digievolución: +10% de defensa con 20% de probabilidad.");
                    System.out.println("6. Riomon. Ataque: 70, Defensa: 50, Tipo: Agua, Digievolución: +15% de ataque con 30% de probabilidad.");
                    System.out.print("Seleccione el número del Digimon:");
                    int digimonSeleccionado = scanner.nextInt();
                    if (entrenador.crearDigimon(digimonSeleccionado, i)) {
                        System.out.println("Digimon agregado exitosamente. Presione Enter para continuar.");
                        scanner.nextLine();
                        scanner.nextLine();
                    } else {
                        System.out.println("No se pudo agregar el Digimon. Asegúrese de que no se repita el tipo. Presione Enter para intentar otra vez.");
                        i--;
                        scanner.nextLine();
                        scanner.nextLine();
                    }
                }
                if(entrenador1 == null){
                    entrenador1 = entrenador;
                    System.out.println("Entrenador 1 registrado exitosamente.");
                }else{
                    entrenador2 = entrenador;
                    System.out.println("Entrenador 2 registrado exitosamente.");
                }
            } else if(opcion == 2) {
                if(entrenador1 != null && entrenador2 != null) {
                    System.out.println(entrenador1.getNombre() + " vs " + entrenador2.getNombre());
                    System.out.println("Selecciona el Digimon de " + entrenador1.getNombre() + ":");
                    for (int i = 0; i < 3; i++) {
                        Digimon digimon = entrenador1.getDigimon(i);
                        System.out.println((i + 1) + ". " + digimon.getNombre() + " (Tipo: " + digimon.getTipo() + ", Ataque: " + digimon.getAtaque() + ", Defensa: " + digimon.getDefensa() + ")");
                    }
                    System.out.print("Selecciona el número del Digimon: ");
                    int digimonSeleccionado1 = scanner.nextInt() - 1;
                    Digimon digimon1 = entrenador1.getDigimon(digimonSeleccionado1);

                    System.out.println("Selecciona el Digimon de " + entrenador2.getNombre() + ":");
                    for (int i = 0; i < 3; i++) {
                        Digimon digimon = entrenador2.getDigimon(i);
                        System.out.println((i + 1) + ". " + digimon.getNombre() + " (Tipo: " + digimon.getTipo() + ", Ataque: " + digimon.getAtaque() + ", Defensa: " + digimon.getDefensa() + ")");
                    }
                    System.out.print("Selecciona el número del Digimon: ");
                    int digimonSeleccionado2 = scanner.nextInt() - 1;
                    Digimon digimon2 = entrenador2.getDigimon(digimonSeleccionado2);

                    System.out.println(entrenador1.getNombre() + ", ¿deseas atacar o evolucionar? (1. Atacar, 2. Evolucionar)");
                    int accion = scanner.nextInt();
                    if (accion == 2) {
                        digimon1.evolucionar();
                        System.out.println("Tu digimon ahora se llama" + digimon1.getNombre() + "y ha evolucionado. Tiene un nuevo ataque: " + digimon1.getAtaque() + ", y una nueva defensa: " + digimon1.getDefensa());
                    }

                    float digitAtaqueTotal1 = 0f;
                    float digitAtaqueTotal2 = 0f;

                    if(accion == 1){
                        Juego juego = new Juego(digimon1, digimon2);
                        digitAtaqueTotal1 = juego.atacar(digimon1, digimon2);
                    }

                    System.out.println(entrenador1.getNombre() + ", ¿deseas atacar o evolucionar? (1. Atacar, 2. Evolucionar)");
                    int accion2 = scanner.nextInt();
                    if (accion2 == 2) {
                        digimon1.evolucionar();
                        System.out.println("Tu digimon ahora se llama" + digimon1.getNombre() + "y ha evolucionado. Tiene un nuevo ataque: " + digimon1.getAtaque() + ", y una nueva defensa: " + digimon1.getDefensa());
                    }

                    if(accion2 == 1){
                        Juego juego = new Juego(digimon1, digimon2);
                        digitAtaqueTotal2 = juego.atacar(digimon2, digimon1);
                    }

                    System.out.println("Pelea con " + digimon1.getNombre() + " contra " + digimon2.getNombre());
                    if(accion == 2 && accion2 ==2){
                        Juego juego = new Juego(digimon1, digimon2);
                        digitAtaqueTotal1 = juego.atacar(digimon1, digimon2);
                        digitAtaqueTotal2 = juego.atacar(digimon2, digimon1);
                    }
                    if(digitAtaqueTotal1 > digitAtaqueTotal2){
                        System.out.println(digimon1.getNombre() + " gana la pelea contra " + digimon2.getNombre() + "!");
                    } else if(digitAtaqueTotal2 > digitAtaqueTotal1){
                        System.out.println(digimon1.getNombre() + " gana la pelea contra " + digimon2.getNombre() + "!");
                    } else {
                        System.out.println("La pelea termina en empate.");
                    }
                    System.out.println("Resumen: " + digimon1.getNombre() + " (Ataque: " + digitAtaqueTotal1 + ") vs " + digimon2.getNombre() + " (Ataque: " + digitAtaqueTotal2 + ")");
                    
                }else{
                    System.out.println("Debe registrar dos entrenadores antes de jugar.");
                }
            } else if(opcion == 3) {
                salir = true;
                System.out.println("Saliendo del juego...");
            } else {
                System.out.println("Opción no válida, por favor intenta otra vez.");
            }
            System.out.println();
        }
    }
}