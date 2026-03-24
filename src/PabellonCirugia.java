public class PabellonCirugia {
    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia() {}
    public PabellonCirugia(int num, String especialidad) {
        this.numero = num;
        this.especialidad = especialidad;
        this.estado = Estado.DISPONIBLE;
    }
    public int  getNumero() {
        return numero;
    }
    public String  getEspecialidad() {
        return especialidad;
    }
    public void  setEstado(Estado estado) {
        this.estado = estado;
    }
    @Override
    public String toString(){
        String estadoEnMinus = estado.name().toLowerCase();
    return "Numero: "+ numero + "," + " Especialidad: " + especialidad + "," + " Estado: " + estadoEnMinus;
    }
    @Override
    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (otro == null || getClass() != otro.getClass()) return false;
        PabellonCirugia pabellon = (PabellonCirugia) otro;
        return numero == pabellon.numero;
    }
}
