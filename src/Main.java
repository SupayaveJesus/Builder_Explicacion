public class Main {
    public static void main(String[] args) {
        Estudiante estudiante = new EstudianteBuilder()
                .nombre("Pedro Perez")
                .carrera("Ingenieria de Sistemas")
                .semestre(6)
                .correo("pedro.perez@universidad.edu")
                .tieneBeca(true)
                .modalidad("Presencial")
                // .lugarNacimiento("Bogota")
                .build();
        System.out.println(estudiante);
    }
}
