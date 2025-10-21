import java.util.LinkedList;
import java.util.Scanner;

public class metodoo {


 public  LinkedList<objEstudianteing> registrodeprestamo(LinkedList<objEstudianteing>lista){
    return lista;
    
     }
     public  LinkedList<objEstudianteing> exportar(LinkedList<objEstudianteing>lista){
        return lista;
        
         }
    // Método para llenar registros de estudiantes
    public  LinkedList<objEstudianteing> registrodeestudiante(LinkedList<objEstudianteing>lista){

        boolean continua = true;
        Scanner sc = new Scanner(System.in);
        int opt = 0;
        


        while (continua) {
            objEstudianteing objin = new objEstudianteing();
            objportatil objP = new objportatil();

            System.out.println("Ingrese sus datos");
            System.out.println("Ingrese su cedula");
            objin.setCedula(sc.nextInt());
            System.out.println("Ingrese su nombre");
            objin.setNombre(sc.next());
            System.out.println("Ingrese su apellido");
            objin.setApellido(sc.next());
            System.out.println("Ingrese su direccion");
            objin.setDireccion(sc.next());
            System.out.println("Ingrese su numero de semestre");
            objin.setNumerodesemestre(sc.nextInt());
            System.out.println("Ingrese su promedio");
            objin.setPromedioacumulado(sc.nextFloat());

            System.out.println("Escoja su carrera: 1. Ingeniería  2. Diseño");
            opt = sc.nextInt();

            if (opt == 1) {
                // Menú para Ingeniería
                System.out.println("1 Registrar préstamo de equipo."); 
                System.out.println("2 Modificar préstamo de equipo (Por serial o cédula).");
                System.out.println("3 Devolución de equipo (se elimina el registro). (Por serial o cédula).");
                System.out.println("4 Buscar equipo (Por serial o cédula).");
                System.out.println("5 Volver al menú principal.");
                opt = sc.nextInt();

                if (opt == 1) {
                    // Registrar préstamo de equipo
                    System.out.println("Ingrese el Serial: cadena de texto, no se permiten caracteres especiales.");
                    objP.setSerial(sc.next());
                    System.out.println("Ingrese la Marca: no se permiten números ni caracteres especiales");
                    objP.setMarca(sc.next());
                    System.out.println("Ingrese el Tamaño:");
                    objP.setTamaño(sc.nextFloat());
                    System.out.println("Ingrese el Precio:");
                    objP.setPrecio(sc.nextFloat());
                    System.out.println("Sistema operativo: A: Windows 7 B: Windows 10 C: Windows 11.");
                    objP.setSistemaoperativo(sc.next());
                    System.out.println("Escoja su Procesador: A: AMD Ryzen B: Intel® Core™ i5.");
                    objP.setProcesador(sc.next());
                    // Aquí puedes agregar el objeto `objP` a una lista o realizar alguna acción necesaria.
                }
            } else if (opt == 2) {
                // Menú para Diseño (Puedes agregar el código específico aquí si es necesario)
                System.out.println("1 Registrar préstamo de equipo.");
                System.out.println("2 Modificar préstamo de equipo. (Por serial o cédula).");
                System.out.println("3 Devolución de equipo (se elimina el registro). (Por serial o cédula).");
                System.out.println("4 Buscar equipo (Por serial o cédula).");
                System.out.println("5 Volver al menú principal.");
                opt = sc.nextInt();
            }

            lista.add(objin); // Se agrega el objeto `objin` a la lista de estudiantes

            System.out.println("¿Desea ingresar más registros? 1: Sí  2: No");
            opt = sc.nextInt();

            if (opt == 2) {
                continua = false;  // Finaliza el ciclo si el usuario elige no ingresar más datos
            }
        }

        return lista;  // Retorna la lista de estudiantes con los datos ingresados
    }

    // Método para mostrar los registros de estudiantes
    public void mostrarregistro(LinkedList<objEstudianteing> lista) {
        for (objEstudianteing o : lista) {
            System.out.println("La cédula es: " + o.getCedula());
            System.out.println("El nombre es: " + o.getNombre());
            System.out.println("El apellido es: " + o.getApellido());
            System.out.println("La dirección es: " + o.getDireccion());
            System.out.println("El número de semestre es: " + o.getNumerodesemestre());
            System.out.println("El promedio acumulado es: " + o.getPromedioacumulado());
        }
    }



//metodo buscar 

    // Método para buscar un estudiante por cédula
    public objEstudianteing buscar(LinkedList<objEstudianteing> lista, int cedula) {
        // Recorremos la lista de estudiantes
        for (objEstudianteing estudiante : lista) {
            // Comparamos la cédula de cada estudiante con la cédula proporcionada
            if (estudiante.getCedula() == cedula) {
                return estudiante;  // Si encontramos el estudiante, lo retornamos
            }
        }
        return null;  // Si no encontramos ningún estudiante con esa cédula, retornamos null
    }

    // Método para mostrar los datos de un estudiante
    public void mostrarEstudiante(objEstudianteing estudiante) {
        if (estudiante != null) {
            System.out.println("Cédula: " + estudiante.getCedula());
            System.out.println("Nombre: " + estudiante.getNombre());
            System.out.println("Apellido: " + estudiante.getApellido());
            System.out.println("Dirección: " + estudiante.getDireccion());
            System.out.println("Número de semestre: " + estudiante.getNumerodesemestre());
            System.out.println("Promedio acumulado: " + estudiante.getPromedioacumulado());
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }

    public static void main(String[] args) {
        // Crear una lista de estudiantes (puedes llenarla con datos reales)
        LinkedList<objEstudianteing> listaEstudiantes = new LinkedList<>();
        
        // Crear algunos estudiantes
        objEstudianteing estudiante1 = new objEstudianteing();
        estudiante1.setCedula(12345678);
        estudiante1.setNombre("Juan");
        estudiante1.setApellido("Pérez");
        estudiante1.setDireccion("Calle Falsa 123");
        estudiante1.setNumerodesemestre(3);
        estudiante1.setPromedioacumulado(8.5f);
        
        objEstudianteing estudiante2 = new objEstudianteing();
        estudiante2.setCedula(87654321);
        estudiante2.setNombre("María");
        estudiante2.setApellido("Gómez");
        estudiante2.setDireccion("Avenida Siempre Viva 456");
        estudiante2.setNumerodesemestre(5);
        estudiante2.setPromedioacumulado(9.2f);
        
        // Agregar estudiantes a la lista
        listaEstudiantes.add(estudiante1);
        listaEstudiantes.add(estudiante2);
        
        // Crear objeto de la clase Metodo para llamar a los métodos
        metodoo metodo = new metodoo();
        
        // Buscar un estudiante por cédula
        objEstudianteing encontrado = metodo.buscar(listaEstudiantes, 12345678); // Buscar por cédula 12345678
        
        // Mostrar el estudiante encontrado (o no encontrado)
        metodo.mostrarEstudiante(encontrado);
    }

    @Override
    public String toString() {
        return "metodoo []";
    }
}