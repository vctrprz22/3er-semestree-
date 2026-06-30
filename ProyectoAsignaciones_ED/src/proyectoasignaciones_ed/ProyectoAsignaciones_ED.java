/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoasignaciones_ed;
import java.util.Scanner;
/**
 *
 * @author perez
 */
class Estudiante { //clase estudiante y sus atributos
    int carnet;
    String nombre;
    String telefono;
    String correo;
    boolean activo;
    
    public Estudiante(int c, String nom, String tel, String correo, boolean act){//constructor de estudiante
      this.carnet = c;
      this.nombre = nom;
      this.telefono = tel;
      this.correo = correo;
      this.activo = act;
    }
    String getEstadoTexto(){ // devuelve el estado en texto
        if (activo ){
            return "Activo";
        }else {
            return "Inactivo";
        }
     
    } //inmprimir los datos del estudiante
    public void mostrar(){
        System.out.println("Carnet" + carnet);
        System.out.println("Nombre " + nombre);
        System.out.println("Telefono " + telefono);
        System.out.println("Correo " + correo);
        System.out.println("Estado "+ getEstadoTexto());
        System.out.println();
    }
}


class Curso { //clase curso y sus atributos
    int codigo;
    String nombre;
    int creditos;
    boolean activo; //controlar si se puede usar el curso y no volver a asignar
    
    public Curso (int cod, String n, int cred, boolean act){ //constructor
        this.codigo = cod;
        this.nombre = n;
        this.creditos = cred;
        this.activo = act;
        
    }
    String getEstadoTexto(){ //devuelve el estado en texto
        if(activo){
            return "Activo";
        }else {
            return "Inactivo";
        }
    }
    
    public void mostrar(){ //imorimir los datos del cuerso
        System.out.println("Codigo " + codigo);
        System.out.println("Nombre " + nombre);
        System.out.println("Creditos " + creditos);
        System.out.println("Estado " + getEstadoTexto());
        System.out.println();
    }
}

class NodoAsignacion{
    int carnet;
    // columnas de la matriz
    // 0 = codigo curso
    // 1 = primer parcial
    // 2 = segundo parcial
    // 3 = actividades
    // 4 = examen final 
    // 5 = exmaen recuperacion
    // 6 = notal final 
    
    
    double[][] matriz; //matriz donde se guardan los cursos , cada fila es un curso
    int filasUsadas;// cuantas cuersos tiene un estudiante
    NodoAsignacion izq;
    NodoAsignacion der;
    
    public NodoAsignacion (int carnet){
        this.carnet = carnet;
        this.matriz = new double[20][7]; //maximo 20 cuersos
        this.filasUsadas = 0;
        this.izq  = null;
        this.der = null;
        
        inicializarMatriz();
    }
    
    public void inicializarMatriz(){ //llena toda la matriz de -1, que significa sin datos
        int i = 0;
        int j = 0;
        
      for (i = 0; i < 20; i++) {
            for (j = 0; j < 7; j++) {
                matriz[i][j] = -1;
            }
        }   
       
    }
}


class ArbolAsignaciones {
    NodoAsignacion raiz;
    
    public ArbolAsignaciones(){
        raiz = null;
    }
    
    NodoAsignacion agregarNodo (int carnet){ //agrega o busca un nodo, si existe lo devuelve
        if ( raiz == null){
            raiz = new NodoAsignacion(carnet);
            return raiz;
        }else {
            return agregarNodoRec(raiz, carnet);
        }
    }
    //Ingreso de datos tipo arbol binario
    NodoAsignacion agregarNodoRec (NodoAsignacion actual, int carnet){
        if (actual.carnet == carnet){
            return actual; // si el carnet ya existe se regresa al mismo nodo
        }
        if(carnet < actual.carnet){// si el carnet es mennor, se trabaja por la izquierda
            if (actual.izq == null){
                actual.izq = new NodoAsignacion(carnet); // si no hay hijo izquierdo , se crea ahi
                return actual.izq;
            }else{
                return agregarNodoRec(actual.izq, carnet);// si ya existe, sigue buscando por la izquierda
            }
        }else {
            if(actual.der == null){ // si el carnet ees mayor, se trabaja por la derecha
                actual.der = new NodoAsignacion(carnet); // si no hay hijo derecho se crea
                return actual.der;
            }else{
                return agregarNodoRec(actual.der, carnet); //si ya existe hijo , se sigue buscando por la derecha
            }
        }
    }
    
    NodoAsignacion buscar (int carnet){ //inicia la busqueda desde la raiz
        return buscarRec(raiz, carnet);
    }
    
    NodoAsignacion buscarRec(NodoAsignacion actual, int carnet){
        if (actual == null){ //si llega a null, no existe ese carnet
            return null;
        }
        
        if (actual.carnet == carnet){ //si el carnet es igual, se eencontro el nodo
            return actual;
        }
        if(carnet < actual.carnet){ //si es menor se busca por la izq
            return buscarRec(actual.izq, carnet);
        }else{
            return buscarRec(actual.der, carnet); //si es mayor se busca por la der
        }
    }
}

class SistemaAsignaciones {
    Estudiante[] estudiantes;//arreglo estudiantes
    Curso[] cursos; //arreglo cursos
    
    int contadorEstudiantes; //contadores de posiciones usadas
    int contadorCursos; //arbol de asignaciones
    
    ArbolAsignaciones arbol;
    
    public SistemaAsignaciones(){
        estudiantes = new Estudiante[20]; //se crean los arreglos
        cursos = new Curso[20];
        contadorEstudiantes = 0; // se inicia con 0 ya que no hay datos
        contadorCursos = 0;
        arbol = new ArbolAsignaciones();
    }
    
    void precargarDatos(){ //se agregan los datos
        precargarCursos();
        precargarEstudiantes();
        precargarAsignaciones();
    }
    
    void precargarCursos(){
        agregarCursoPrecarga(1, "Precalculo", 6);
        agregarCursoPrecarga(2, "Calculo 1", 6);
        agregarCursoPrecarga(3, "Fisica 1", 4);
        agregarCursoPrecarga(4, "Calculo 2", 6);
        agregarCursoPrecarga(5, "Fisica 2", 4);
    }
    
     void precargarEstudiantes() {
        agregarEstudiantePrecarga(3001, "Monica Paz", "22334451", "mpaz@url.edu.gt");
        agregarEstudiantePrecarga(3002, "Mateo Moscoso", "22334452", "mmoscoso@url.edu.gt");
        agregarEstudiantePrecarga(3003, "Daniela Rodriguez", "22334453", "drodriguez@url.edu.gt");
        agregarEstudiantePrecarga(3004, "Luisa Rodas", "22334454", "lrodas@url.edu.gt");
        agregarEstudiantePrecarga(3005, "Rodrigo Villatoro", "22334455", "rvillatoro@url.edu.gt");
    }

    void precargarAsignaciones() {
        precargarAsignacionConNotas(3003, 1, 10, 15, 30, 30);
        precargarAsignacionConNotas(3003, 2, 15, 10, 20, 10);
        precargarAsignacionConNotas(3003, 3, 10, 10, 20, 10);
        precargarAsignacionConNotas(3001, 1, 10, 15, 30, 30);
        precargarAsignacionConNotas(3002, 1, 10, 15, 30, 30);
        precargarAsignacionConNotas(3002, 2, 15, 10, 20, 10);
        precargarAsignacionConNotas(3004, 1, 10, 15, 30, 30);
        precargarAsignacionConNotas(3005, 1, 10, 15, 30, 30);
        precargarAsignacionConNotas(3005, 2, 15, 10, 20, 10);
        precargarAsignacionConNotas(3005, 3, 10, 10, 20, 10);
    }
    
    void agregarCursoPrecarga(int codigo, String nombre, int creditos){
        cursos[contadorCursos] = new Curso(codigo, nombre, creditos, true);
        contadorCursos = contadorCursos + 1; // se agregan los cursos precargados
    }
    
    void agregarEstudiantePrecarga(int carnet, String nombre, String telefono, String correo){
        estudiantes[contadorEstudiantes]= new Estudiante(carnet, nombre, telefono, correo, true);
        contadorEstudiantes = contadorEstudiantes + 1; //se agregan los estudiantees precargados
    }
    
    void precargarAsignacionConNotas(int carnet, int codigoCurso, double pp, double sp, double act, double ef){
        NodoAsignacion nodo = arbol.agregarNodo(carnet); // se agregan las asignacionees precargadas
        
        int fila = nodo.filasUsadas;
        
        nodo.matriz[fila][0] = codigoCurso;
        nodo.matriz[fila][1] = pp;
        nodo.matriz[fila][2] = sp;
        nodo.matriz[fila][3] = act;
        nodo.matriz[fila][4] = ef;
        nodo.matriz[fila][5] = -1;
        nodo.matriz[fila][6] = pp + sp + act + ef; // se ordenan los datos

        nodo.filasUsadas = nodo.filasUsadas + 1; //se aumenta el total de filas uadas
        
    }
    
    void ingresarCurso(Scanner sc){
        if(contadorCursos >= 20){ //verrifica si hau espacio para mas cursos
            System.out.println("ya no hay espacio para mas cursos");
            return;
        }
        
        System.out.print("ingrese el codigo del curso: ");
        int codigo = sc.nextInt();
        sc.nextLine();
        
        if(buscarCursoPorCodigo(codigo) != null){ // valida que no exista el codigo ya
            System.out.println("Ese codigo ya esta registrado");
            return;
        }
        
        System.out.print("Ingrese el nombre del curso: ");
        String nombre = sc.nextLine();
        
        System.out.print("Ingrese los creditos que otorga el curso: ");
        int creditos =sc.nextInt();
        sc.nextLine();
        
        // guarda el nuevo curso en la posicion siguiente
        cursos[contadorCursos] = new Curso(codigo, nombre, creditos, true);
        contadorCursos = contadorCursos + 1;
        System.out.println("Curso ingreesado correctamente");
    }
    
    void ingresarEstudiante(Scanner sc){
        if(contadorEstudiantes >= 20){ //verifica si aun hay espacio
            System.out.println("Ya no hay espacio para mas estudiantes");
            return;
        }
        
        System.out.print("Ingrese carnet: ");
        int carnet = sc.nextInt();
        sc.nextLine();
        
        if(buscarEstudiantePorCarnet(carnet) != null){ //valida que no exista el mismo carnet
            System.out.println("Este carnet ya esta registradi");
            return;
        }
        
        System.out.print("ingrese el nombre: ");
        String nombre = sc.nextLine();
        
        System.out.print("Ingrese el telefono: ");
        String telefono = sc.nextLine();
        
        System.out.print("Ingrese el correo: ");
        String correo = sc.nextLine();
        // guarda el nuevo estudiante en la siguieente posicion
        estudiantes[contadorEstudiantes] = new Estudiante(carnet, nombre, telefono, correo, true);
        contadorEstudiantes = contadorEstudiantes + 1;
        
        System.out.println("Estudiante ingresado correctamente ");
    }
    
    void ingresarAsignaciones(Scanner sc){
        System.out.print("Ingrese el carnet del estudiante: ");
        int carnet = sc.nextInt();
        
        Estudiante estudiante = buscarEstudiantePorCarnet(carnet);// busca el estudiante en el arreglo
        if (estudiante == null){
            System.out.println("El estudiante no existe");
            return;
        }
        if(estudiante.activo == false){ //verifica si esta activo el eestudiante
            System.out.println("2El estudiante esta inactivo");
            return;
        }
        
        System.out.print("ingrese el codigo del curso: ");
        int codigoCurso = sc.nextInt();
        sc.nextLine();
        
        Curso curso = buscarCursoPorCodigo(codigoCurso); //busca el cuerso
        if ( curso == null){
            System.out.println("El curso no existe");
            return;
        }
        
        if(curso.activo == false){ //verifica que este activo
            System.out.println("El curso esta inactivo");
            return;
        }
        
        NodoAsignacion nodo = arbol.agregarNodo(carnet);
        // verifica si aun hay espacio
        if(nodo.filasUsadas >=20){
            System.out.println("No se pueden agregar mas asignacionees en ese nodo");
            return;
        }
        //valida si ese curso se puede volver a asignar
        if(puedeAsignarseCurso(nodo, codigoCurso) == false){
            System.out.println("No se puede asignar a ese curso por que ya existe una asigancion valida o en proceso");
            return;
        }
        
        int fila = nodo.filasUsadas;
        
        nodo.matriz[fila][0] = codigoCurso;
        nodo.matriz[fila][1] = -1;
        nodo.matriz[fila][2] = -1;
        nodo.matriz[fila][3] = -1;
        nodo.matriz[fila][4] = -1;
        nodo.matriz[fila][5] = -1;
        nodo.matriz[fila][6] = 0;

        nodo.filasUsadas = nodo.filasUsadas + 1;// se aumenta la cantidad de filas usadas 

        System.out.println("Asignacion realizada correctamente.");
   
    }
    
    boolean puedeAsignarseCurso(NodoAsignacion nodo, int codigoCurso){
        int i;
        //revisa topdas las asignaciones del estudianyte
        for (i = 0; i < nodo.filasUsadas; i++) {
            if ((int) nodo.matriz[i][0] == codigoCurso) { //si se encuentra el mismo curso
                if (asignacionEnProceso(nodo, i)) { //no permite otra asignacion si aun esta en proceso
                    return false;
                }

                if (nodo.matriz[i][6] >= 61) { // tampoco repetirlo si ya fue aprobado
                    return false;
                }
            }
        }

        return true; //si no hay problema si puede
    }
    
    boolean asignacionEnProceso(NodoAsignacion nodo, int fila){
        double examenFinal = nodo.matriz[fila][4]; //toma las notas clave de esa fila
        double recuperacion = nodo.matriz[fila][5];
        double notaFinal = nodo.matriz[fila][6];
        
        if(examenFinal == -1){ //si aun no tiene exmane final, sigue en proceso
            return true;
        }
        
        if(notaFinal < 61 && recuperacion == -1){ //si perdio y no tiene recuperacion sigue
            return true;
        }
        return false; // en cualquier otro caso ya no esta en proceso
    }
    
    void desactivarEstudiante(Scanner sc){
        System.out.print("Ingrse el carnet del estudiante: ");
        int carnet = sc.nextInt();
        sc.nextLine();
        
        Estudiante estudiante = buscarEstudiantePorCarnet(carnet);
        if(estudiante == null){ //buca al estudiante
            System.out.println("El estudiante no existe");
            return;
        }
        
        if(estudiante.activo == false){ //verifica si ya estsaba inactivo
            System.out.println("El estudiante ya esta inactivo");
            return;
        }
        
        if(tieneAsignacionEnProceso(carnet)){ //no permite si tiene procesos pendientes
            System.out.println("No se puede desactivar por que tiene asignaciones en proceso");
            return;
        }
        
        estudiante.activo = false; //cambia el estado del estudiante
        System.out.println("Estudiante desactivado correctamente");
    }
    
    void activarEstudiante(Scanner sc){
        System.out.print("Ingrese carnet del estudiante: ");
        int carnet = sc.nextInt();
        sc.nextLine();
        
        Estudiante estudiante = buscarEstudiantePorCarnet(carnet); //busca al estudiante
        if(estudiante == null){
            System.out.println("El estudiante no existe");
            return;
        }
        
        if(estudiante.activo == true){ //verifica si a estaba activo
            System.out.println("El eestudiante ya esta activo");
            return;
        }
        estudiante.activo = true; //cambia el estado
        System.out.println("Estudiante activado correctamente");
       
           
    }
    
    boolean tieneAsignacionEnProceso(int carnet){
        NodoAsignacion nodo = arbol.buscar(carnet); //busca el nodo del estudiante en el arbol
        
        if(nodo == null){ //si no existe no tiene asignaciones pendientes
            return false;
        }
        int i;
        for(i = 0; i< nodo.filasUsadas; i++){ //revisa cada una de las filas
            if (asignacionEnProceso(nodo,i)){
                return true;
            }
        }
        return false;
    }
    
    void ingresarNotas(Scanner sc){
        System.out.print("Ingrese el carnetl del estudiante: ");
        int carnet = sc.nextInt();
        
        System.out.print(("Ingrese el codigo del curso: "));
        int codigoCurso = sc.nextInt();
        sc.nextLine();
        
        NodoAsignacion nodo = arbol.buscar(carnet); //busca al estudiante en el arbol
        if(nodo == null){
            System.out.println("No existe asignacion para este estudiante");
            return;
        }
        
        int fila = buscarFilaDelCurso(nodo, codigoCurso);//busca la fila del curso dentro de la matriz
        if(fila == -1){
            System.out.println("No se encontro curso en las asignaciones");
            return;
        }
        
        if(nodo.matriz[fila][1] == -1){ //i ngresa la nota del 1er parcial si aun no existe
            ingresarPrimerParcial(sc, nodo, fila);
            return;
        }
        
        if(nodo.matriz[fila][2] == -1){ //ingresa la nota del 2do parcial si no existe
            ingresarSegundoParcial(sc, nodo, fila);
            return;
        }
        
        if(nodo.matriz[fila][3] == -1){ //ingresa la nota de actividades si no existe
            ingresarActividades(sc, nodo, fila);
            return;
        }
        
        if(nodo.matriz[fila][4] == -1){ //ingresa la nota del exmane final si aun no existe
            ingresarExamenFinal(sc, nodo, fila);
            return;
        }
        
        if(nodo.matriz[fila][6] < 61 && nodo.matriz[fila][5] == -1){ //ingresa la nota de recuperacion solo si perdio y aun no existe
            ingresarRecuperacion(sc, nodo, fila);
            return;
        }
        System.out.println("Esta asignacion ya tiene todad las notas necesarias");
    }
    
    void ingresarPrimerParcial(Scanner sc, NodoAsignacion nodo, int fila){
        System.out.print("Ingrese primer parcial: ");
        double nota = sc.nextDouble();
        sc.nextLine();
        
        if(nota <0 || nota > 15){ //valida el rango permitido
            System.out.println("Nota invalida");
            return;
        }
        
        nodo.matriz[fila][1] = nota; //cuarda la nota y la recalcula
        recalcularNotaFinal(nodo, fila);
        System.out.println("Nota del primer parcial ingresado");
    }
     void ingresarSegundoParcial(Scanner sc, NodoAsignacion nodo, int fila) {
        System.out.print("Ingrese segundo parcial: ");
        double nota = sc.nextDouble();
        sc.nextLine();

        if (nota < 0 || nota > 15) {
            System.out.println("Nota invalida.");
            return;
        }

        nodo.matriz[fila][2] = nota;
        recalcularNotaFinal(nodo, fila);
        System.out.println("Segundo parcial ingresado.");
    }

    void ingresarActividades(Scanner sc, NodoAsignacion nodo, int fila) {
        System.out.print("Ingrese actividades: ");
        double nota = sc.nextDouble();
        sc.nextLine();

        if (nota < 0 || nota > 35) {
            System.out.println("Nota invalida.");
            return;
        }

        nodo.matriz[fila][3] = nota;
        recalcularNotaFinal(nodo, fila);
        System.out.println("Actividades ingresadas.");
    }

    void ingresarExamenFinal(Scanner sc, NodoAsignacion nodo, int fila) {
        System.out.print("Ingrese examen final: ");
        double nota = sc.nextDouble();
        sc.nextLine();

        if (nota < 0 || nota > 35) {
            System.out.println("Nota invalida.");
            return;
        }

        nodo.matriz[fila][4] = nota;
        recalcularNotaFinal(nodo, fila);
        System.out.println("Examen final ingresado.");
    }

    void ingresarRecuperacion(Scanner sc, NodoAsignacion nodo, int fila) {
        System.out.print("Ingrese examen de recuperacion: ");
        double nota = sc.nextDouble();
        sc.nextLine();

        if (nota < 0 || nota > 35) {
            System.out.println("Nota invalida.");
            return;
        }

        nodo.matriz[fila][5] = nota;
        recalcularNotaFinal(nodo, fila);
        System.out.println("Recuperacion ingresada.");
    }
    
    int buscarFilaDelCurso(NodoAsignacion nodo,  int codigoCurso){
        int i;
        //recorre desde la ultima fila usada hacia atras
        for(i = nodo.filasUsadas -1; i>= 0 ; i--){
            //Si encuentra el curso , devuelve esa posicion
            if((int) nodo.matriz[i][0] == codigoCurso){
                return i;
            }
        }
        return -1 ; //si no lo encuentra devuelve -1
    }

    void recalcularNotaFinal(NodoAsignacion nodo, int fila){
        //convierte notas vacias a 0 para poder sumar
    double pp = convertirNota(nodo.matriz[fila][1]);
        double sp = convertirNota(nodo.matriz[fila][2]);
        double act = convertirNota(nodo.matriz[fila][3]);
        double ef = nodo.matriz[fila][4];
        double er = nodo.matriz[fila][5];

        if (ef == -1) { //si aun no hay examen final, solo suma lo disponible
            nodo.matriz[fila][6] = pp + sp + act;
        } else {
            //calcula la nota con examen final 
            double notaConFinal = pp + sp + act + ef;

            if (notaConFinal >= 61) { //si aprueba, esa sera la final
                nodo.matriz[fila][6] = notaConFinal;
            } else {
                if (er == -1) { //si perdio y no hay recuperacion, se deja esa nota
                    nodo.matriz[fila][6] = notaConFinal;
                } else {//si hay recuperacion se recalcula esa nota
                    nodo.matriz[fila][6] = pp + sp + act + er;
                }
            }
        }
    }

    double convertirNota(double nota) {
        if (nota == -1) { // si la nota no existe, devuelve 0
            return 0;
        } else {
            return nota;
        }
    }
    
    void listarCursosPorEstudiante(Scanner sc) {
        System.out.print("Ingrese carnet del estudiante: ");
        int carnet = sc.nextInt();
        sc.nextLine();

        Estudiante estudiante = buscarEstudiantePorCarnet(carnet); //busca al estudiante
        if (estudiante == null) {
            System.out.println("El estudiante no existe");
            return;
        }
            //busca el nodo de asignaciones del estudiante
        NodoAsignacion nodo = arbol.buscar(carnet);
        if (nodo == null || nodo.filasUsadas == 0) {
            System.out.println("El estudiante no tiene asignaciones");
            return;
        }

        System.out.println();
        System.out.println("Estudiante: " + estudiante.nombre);
        System.out.println("Carnet: " + estudiante.carnet);

        int i;
        //Recorre todas las asignaciones del estudiante
        for (i = 0; i < nodo.filasUsadas; i++) {
            int codigoCurso = (int) nodo.matriz[i][0];
            Curso curso = buscarCursoPorCodigo(codigoCurso);

            String nombreCurso;
            if (curso != null) { //obtiene el nombre del curso si existe
                nombreCurso = curso.nombre;
            } else {
                nombreCurso = "No encontrado";
            }
            //muestra los datos de la asignacion
            System.out.println("Curso: " + codigoCurso + " - " + nombreCurso);
            System.out.println("Primer parcial: " + mostrarNota(nodo.matriz[i][1]));
            System.out.println("Segundo parcial: " + mostrarNota(nodo.matriz[i][2]));
            System.out.println("Actividades: " + mostrarNota(nodo.matriz[i][3]));
            System.out.println("Examen final: " + mostrarNota(nodo.matriz[i][4]));
            System.out.println("Recuperacion: " + mostrarNota(nodo.matriz[i][5]));
            System.out.println("Nota final: " + nodo.matriz[i][6]);
        }
    }

    String mostrarNota(double nota) {
        if (nota == -1) { // si no hay nota devuele texto
            return "Sin nota";
        } else {
            return String.valueOf(nota);
        }
    }

    Estudiante buscarEstudiantePorCarnet(int carnet) {
        int i;
        //recorre el arreglo de estudiantes
        for (i = 0; i < contadorEstudiantes; i++) {
            if (estudiantes[i].carnet == carnet) {
                return estudiantes[i];
            }
        }

        return null;
    }

    Curso buscarCursoPorCodigo(int codigo) {
        int i;
        //recorre el arreglo de cursos
        for (i = 0; i < contadorCursos; i++) {
            if (cursos[i].codigo == codigo) {
                return cursos[i];
            }
        }

        return null;
    }

    void mostrarEstudiantes() {
        int i;

        System.out.println();
        System.out.println("----- ESTUDIANTES -----");
        //muestra todos los estudiabtes guardados
        for (i = 0; i < contadorEstudiantes; i++) {
            estudiantes[i].mostrar();
        }
    }

    void mostrarCursos() {
        int i;
        //muestra todos los cursos guardados
        System.out.println();
        System.out.println("----- CURSOS -----");

        for (i = 0; i < contadorCursos; i++) {
            cursos[i].mostrar();
        }
    }
}




public class ProyectoAsignaciones_ED {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in); 
        SistemaAsignaciones sistema = new SistemaAsignaciones(); //se crea el sisteema principal
        
        sistema.precargarDatos(); // se cargan los datos iniciales
        
        int opcion = -1; //variable para controlar el menu
        
        while(opcion !=0){ //Menu que se repite mientras no sea 0
            System.out.println();
            System.out.println("---MENU DE ASIGNACIONES---");
            System.out.println("1. Ingresar cursos");
            System.out.println("2. Ingresar estudiante");
            System.out.println("3. Ingresar una asignacion");
            System.out.println("4. Desactivar un estudiante");
            System.out.println("5. Activar un estudiante");
            System.out.println("6. Ingrear notas");
            System.out.println("7. Llistado de cursos asignados por estudiantes");
            System.out.println("8. Mostrar estudiantes");
            System.out.println("9. Mostrar cursos");
            System.out.println("0. Salir");
            System.out.println("Ingrese una opcion: ");
            
            opcion = sc.nextInt(); //lee la opcion del usuario
            sc.nextLine();
            
            switch (opcion){
                case 1:
                    sistema.ingresarCurso(sc);
                    break;
                    
                case 2:
                    sistema.ingresarEstudiante(sc);
                    break;
                    
                case 3:
                    sistema.ingresarAsignaciones(sc);
                    break;
                    
                case 4:
                    sistema.desactivarEstudiante(sc);
                    break;
                    
                case 5:
                    sistema.activarEstudiante(sc);
                    break;
                    
                case 6:
                    sistema.ingresarNotas(sc);
                    break;
                    
                case 7:
                    sistema.listarCursosPorEstudiante(sc);
                    break;
                    
                case 8:
                    sistema.mostrarEstudiantes();
                    break;
                    
                case 9:
                    sistema.mostrarCursos();
                    break;
                    
                case 0:
                    System.out.println("Fin del programa");
                    break;
                    
                default:
                    System.out.println("Opcion invalida");
                    break;
                 
                    
                    
            }
        }
        sc.close();
    }
    
}
