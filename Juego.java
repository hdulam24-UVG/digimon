class Juego{
    public Juego(Digimon digimon1, Digimon digimon2){

    }
    public float atacar(Digimon atacante, Digimon defensor) {
        if(atacante.getTipo() == 1 && defensor.getTipo() == 3){
            return(atacante.getAtaque() + 20f);
        }else if(atacante.getTipo() == 3 && defensor.getTipo() == 2){
            return(atacante.getAtaque() + 20f);
        }else if(atacante.getTipo() == 2 && defensor.getTipo() == 1){
            return(atacante.getAtaque() + 20f);
        }else if(atacante.getTipo() == 4 && defensor.getTipo() == 1){
            return(atacante.getAtaque() + 20f);
        }else if(atacante.getTipo() == 1 && defensor.getTipo() == 3){
            return(atacante.getAtaque() - 10f);
        }else if(atacante.getTipo() == 2 && defensor.getTipo() == 3){
            return(atacante.getAtaque() - 10f);
        }else if(atacante.getTipo() == 1 && defensor.getTipo() == 2){
            return(atacante.getAtaque() - 10f);
        }else if(atacante.getTipo() == 5 && defensor.getTipo() == 4){
            return(atacante.getAtaque() - 10f);
        }else{
            return(atacante.getAtaque());
        }
    }
}