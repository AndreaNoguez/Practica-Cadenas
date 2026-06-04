public class Cadena {
    public static void main(String[] args) {
        String mensaje = "Hola Andrea programadora";
        var cadena1 = "Andrea";
        var cadena2 = "Andrea";
        var cadena3 = new String("Andrea");
        var cadena4 = "Hola Mundo";
        String nombrePersona = "Andrea Noguez Almaguer";
        String nombreEmpresa = "Tamales Veganos Charly";
        String extensionDominio = ".com.mx";

        int longitud = mensaje.length();
        System.out.println("La longitud es: " +longitud);

        String mayusculas = mensaje.toUpperCase();
        System.err.println("El mensaje corregido es: " +mayusculas);

        String subcadena = mensaje.substring(2);
        System.out.println("La subcadena es: " +subcadena);

        String reemplazar = mensaje.replace("programadora", "del futuro");
        System.out.println("Remplazada es: " +reemplazar);

        //comparaciòn de cadenas en referencia
        System.out.print("La cadena1 es igual en referencia a la cadena2: ");
        System.out.println(cadena1 == cadena2);

        //comparacion de cadenas en contenido
        System.out.print("La cadena1 es igual en contenido a la cadena2: ");
        System.out.println(cadena1.equals(cadena2));

        //comparacion de cadenas en referencia
        System.out.print("La cadena1 es igual en referencia a la cadena3: ");
        System.out.println(cadena1 == cadena3);

        //comparacion de cadenas en contenido
        System.out.print("La cadena1 es igual en contenido a la cadena3: ");
        System.out.println(cadena1.equals(cadena3));

        //metodo indexOf
        var indice1 = cadena4.indexOf("Hola");
        System.out.println("Indice1= " + indice1);

        //metodo LastIndexOf
        var indice2 = cadena4.lastIndexOf("andres");
        System.out.println("Indice2= " + indice2);

        //aqui creo un correo electronico
        String nombrePersonaNormalizado = nombrePersona.toLowerCase().replace(" ", ".");
        System.out.println("El nombre normalizado es: " + nombrePersonaNormalizado);

        String nombreEmpresaNormalizado = nombreEmpresa.toLowerCase().replace(" ", ".");
        System.out.println("El nombre de la empresa normalizado es: " + nombreEmpresaNormalizado);

        System.out.println("El correo electronico es: "+nombrePersonaNormalizado+"@"+nombreEmpresaNormalizado+extensionDominio);
    }
}
