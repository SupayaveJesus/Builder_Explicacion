public interface Builder {

    Builder nombre(String nombre);
    Builder carrera(String carrera);
    Builder semestre(int semestre);
    Builder correo(String correo);
    Builder tieneBeca(boolean tieneBeca);
    Builder modalidad(String modalidad);

    // Builder lugarNacimiento(String lugarNacimiento);

    Estudiante build();
    
}
