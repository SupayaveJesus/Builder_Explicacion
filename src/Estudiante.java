public class Estudiante {
    private final String nombre;
    private final String carrera;
    private final int semestre;
    private final String correo;
    private final boolean tieneBeca;
    private final String modalidad;

    // private final String lugarNacimiento;

    public Estudiante(
            String nombre,
            String carrera,
            int semestre,
            String correo,
            boolean tieneBeca,
            String modalidad)
    {
        this.nombre = nombre;
        this.carrera = carrera;
        this.semestre = semestre;
        this.correo = correo;
        this.tieneBeca = tieneBeca;
        this.modalidad = modalidad;

        // this.lugarNacimiento = lugarNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean isTieneBeca() {
        return tieneBeca;
    }

    public String getModalidad() {
        return modalidad;
    }

    // public String getLugarNacimiento() {
    //     return lugarNacimiento;
    // }

    @Override
    public String toString (){
        return "Estudiante {" +
                "\n  Nombre: " + nombre +
                "\n  Carrera: " + carrera +
                "\n  Semestre: " + semestre +
                "\n  Correo: " + correo +
                "\n  Tiene beca: " + tieneBeca +
                "\n  Modalidad: " + modalidad +
                // "\n  Lugar de nacimiento: " + lugarNacimiento +
                "\n}";
    }
}
