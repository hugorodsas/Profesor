public class TestProfesor {
    static void main() {
        //Creamos al profesor y mostramos informacion
        Profesor profesor = new Profesor("Javier", "Programacion", 256.50);

        System.out.println(profesor);

        profesor.setSalario(-200);
        System.out.println(profesor);
    }
}
