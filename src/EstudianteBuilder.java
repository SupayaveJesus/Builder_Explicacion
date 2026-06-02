public class EstudianteBuilder implements Builder {
    private String nombre;
    private String carrera;
    private int semestre;
    private String correo;
    private boolean tieneBeca;
    private String modalidad;

    // private String lugarNacimiento;

    @Override
    public EstudianteBuilder nombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    @Override
    public EstudianteBuilder carrera(String carrera) {
        this.carrera = carrera;
        return this;
    }

    @Override
    public EstudianteBuilder semestre(int semestre) {
        this.semestre = semestre;
        return this;
    }

    @Override
    public EstudianteBuilder correo(String correo) {
        this.correo = correo;
        return this;
    }

    @Override
    public EstudianteBuilder tieneBeca(boolean tieneBeca) {
        this.tieneBeca = tieneBeca;
        return this;
    }

    @Override
    public EstudianteBuilder modalidad(String modalidad) {
        this.modalidad = modalidad;
        return this;
    }

    // public EstudianteBuilder lugarNacimiento(String lugarNacimiento) {
    //     this.lugarNacimiento = lugarNacimiento;
    //     return this;
    // }

    @Override
    public Estudiante build() {
        // return new Estudiante(nombre, carrera, semestre, correo, tieneBeca, modalidad, lugarNacimiento);
        return new Estudiante(nombre, carrera, semestre, correo, tieneBeca, modalidad);
    }
}
