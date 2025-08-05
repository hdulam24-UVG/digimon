class Entrenador{
    private String nombre;
    private Digimon[] digimones = new Digimon[3];

    public Entrenador(String nombre){
        this.nombre = nombre;
        digimones[0] = new Digimon();
        digimones[1] = new Digimon();
        digimones[2] = new Digimon();
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Digimon[] getDigimones() {
        return digimones;
    }
    public Digimon getDigimon(int i){
        return digimones[i];
    }
    public boolean crearDigimon(int digimonSeleccionado, int numeroDigimon) {
        Digimon digimon = null;
            if(digimonSeleccionado == 1 && noRepetir(digimonSeleccionado)){
                digimon = new Digimon("Fuegomon", 1, 70, 40);
            } else if(digimonSeleccionado == 2 && noRepetir(digimonSeleccionado)) {
                digimon = new Digimon("Aguamon", 2, 60, 50);
            } else if(digimonSeleccionado == 3 && noRepetir(digimonSeleccionado)) {
                digimon = new Digimon("Plantamon", 3, 80, 30);
            } else if(digimonSeleccionado == 4 && noRepetir(digimonSeleccionado)) {
                digimon = new Digimon("Electromon", 4, 90, 20);
            } else if(digimonSeleccionado == 5 && noRepetir(digimonSeleccionado)) {
                digimon = new Digimon("Volcamon", 1, 50, 60);
            } else if(digimonSeleccionado == 6 && noRepetir(digimonSeleccionado)) {
                digimon = new Digimon("Riomon", 2, 70, 50);
            }
        if(digimon != null){
            digimones[numeroDigimon] = digimon;
            return true;
        }else{
            return false;
        }
    }
    public boolean noRepetir(int digimonSeleccionado) {
        if(digimones[0] == null){
            return(true);
        }
        for (Digimon digimon : digimones) {
            if (digimon.getTipo() == digimonSeleccionado) {
                return false;
            }
        }
        return true;
    }
}