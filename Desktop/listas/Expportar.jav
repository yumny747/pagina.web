Expportar.jav

public class exportar {
    public void Exportararchivo (LinkedList<objEstudianteing> lista){
if (lista.isEmpty ()) {
    System.out.println("la lista vacia no se puede exportar");
    
    return;
    else {
        try(Filewriter e =new Filewriter(fileName:"estudiantes.txt")) {

            e.writer("cedula:"+objin: lista")
        } 

