class Digimon{
    String nombre;
    int tipo;
    float ataque;
    float defensa;
    int evolucion;

    public Digimon() {
        this.nombre = "";
        this.tipo = -1;
        this.ataque = 0;
        this.defensa = 0;
        this.evolucion = 0;
    }
    public Digimon(String nombre, int tipo, float ataque, float defensa){
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.evolucion = 0;
    }

    public String getNombre(){
        return nombre;
    }
    public int getTipo(){
        return tipo;
    }
    public float getAtaque(){
        return ataque;
    }
    public float getDefensa(){
        return defensa;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setTipo(int tipo){
        this.tipo = tipo;
    }
    public void setAtaque(float ataque){
        this.ataque = ataque;
    }
    public void setDefensa(float defensa){
        this.defensa = defensa;
    }
    public int getEvolucion(){
        return evolucion;
    }
    public void evolucionar(){
        this.evolucion++;
        if(evolucion == 1){
            this.ataque += 15;
            this.nombre += " Adult";
        } else if(evolucion == 2){
            this.defensa += 20;
            this.nombre += " Mega";
        }
    }
}