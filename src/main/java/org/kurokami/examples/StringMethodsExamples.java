package org.kurokami.examples;

public class StringMethodsExamples {
    public void methodsExamples() {

        specialCharacterExample();

        concatExample();

        equalsExample();

        formattedExample();

        containsExample();

        isBlankExample();

        indexExample1();

        ejemploSubString();

        replaceExample();

        starrtWithExample();

        formattingExample();

        ejemploStringBuilder();
    }

    private void concatExample() {
        var variable1 = "esto es un ejemplo";

        System.out.println("Estado String: " + variable1);

        variable1 = variable1.concat(" al que le agregamos");

        System.out.println("Estado String: " + variable1);

        variable1 += " mas texto";

        System.out.println("Estado String: " + variable1);

    }

    private void specialCharacterExample() {

        var string1 = "Aqui vamos a estar probanto \t tabulares, \n saltos de linea, insertart \" o incluso agregar caracteres especiales como \u0398, \u071C, \u18D9";

        System.out.println("=================");
        System.out.println(string1);
    }

    private void equalsExample() {
        var variable1 = "Esto es un ejemplo";
        var variable2 = "Esto es un ejemplo";
        var variable3 = "ESTO ES UN EJEMPLO";
        var variable4 = "Esto tambien es un ejemplo";

        System.out.println("=================");
        System.out.println("Resultado comparación: " + variable1.equals(variable2));
        System.out.println("Resultado comparación: " + variable1.equals(variable3));
        System.out.println("Resultado comparación: " + variable1.equalsIgnoreCase(variable3));
        System.out.println("Resultado comparación: " + variable1.equals(variable4));
    }

    private void containsExample() {
        String texto = "El código de error es 404 y es crítico";

        // ¿El texto contiene un número de 3 dígitos?
        // \\d{3} busca 3 dígitos consecutivos.
        // .* al principio y al final permite texto antes y después.
        // boolean contieneNumerosMatch = texto.matches(".*\\d{3}.*");

        // Busca dentro de la cadena si el texto que recibe la funcion esta presente
        boolean contieneNumerosContains = texto.contains("404");

        System.out.println("=================");
        // System.out.println("Resultado validación con matches: " + contieneNumerosMatch);

        System.out.println("Resultado validación con contains: " + contieneNumerosContains);
    }

    private void isBlankExample() {

        String texto1 = "";
        String texto2 = " ";
        String texto3 = "Esto es un ejemplo";

        System.out.println("Pruebas con is Empty");
        System.out.println(
                "Texto1: " + texto1.isEmpty() + "| Texto2: " + texto2.isEmpty() + "| Texto3: " + texto3.isEmpty());

        System.out.println("Pruebas con is Blank");
        System.out.println(
                "Texto1: " + texto1.isBlank() + "| Texto2: " + texto2.isBlank() + "| Texto3: " + texto3.isBlank());

        System.out.println("Pruebas con length");
        System.out.println(
                "Texto1: " + texto1.length() + "| Texto2: " + texto2.length() + "| Texto3: " + texto3.length());

    }

    private void indexExample1() {

        var cadena1 = "Esto es un ejemplo";

        System.out.println("=================");
        System.out.println("Carácter en posicion 3: " + cadena1.charAt(3));
        // System.out.println("carácter en posicion 19 (Out of index): " +
        // cadena1.charAt(19));

        System.out.println("++++++++++++++");
        System.out.println("Posicion de cadena 'ejemplo': " + cadena1.indexOf("ejemplo"));
        System.out.println("Posicion de cadena 'e': " + cadena1.indexOf("e"));
        System.out.println("Posicion de cadena 'xorg': " + cadena1.indexOf("xorg"));

        System.out.println("++++++++++++++");
        System.out.println("Posicion de cadena 'ejemplo'(lastIndexOf): " + cadena1.lastIndexOf("ejemplo"));
        System.out.println("Posicion de cadena 'e'(lastIndexOf): " + cadena1.lastIndexOf("e"));
        System.out.println("Posicion de cadena 'xorg'(lastIndexOf): " + cadena1.lastIndexOf("xorg"));

    }

    private void ejemploSubString() {
        var cadena1 = "Esto es un string algo largo para poder obtener una cadena";

        var substring1 = cadena1.substring(12);
        var substring2 = cadena1.substring(4, 9);

        int longitudCadena1 = cadena1.length() / 2;
        var substring3 = cadena1.substring(longitudCadena1, longitudCadena1 + 3);

        System.out.println("=================");
        System.out.println("Substring 1: " + substring1);
        System.out.println("Substring 2: " + substring2);
        System.out.println("Substring 3: " + substring3);

    }

    private void replaceExample() {

        var cadena1 = "Esto es una string algo largo para poder obtener una String, de nuevo una string";

        System.out.println("=================");
        System.out.println("Original: " + cadena1);
        cadena1 = cadena1.replace("string", "cadena");
        System.out.println("Resultado1: " + cadena1);
        cadena1 = cadena1.replace('o', 'a');
        System.out.println("Resultado2: " + cadena1);
        cadena1 = cadena1.replace("una", "un");
        System.out.println("Resultado3: " + cadena1);

        System.out.println("+++++++++++++++++++++++++++++++++");
        String cadena2 = "Java22 es 100% mejor que Java11.";
        // Reemplazar todos los dígitos (\d) por un asterisco
        String resultado = cadena2.replaceAll("\\d", "*");

        System.out.println("Original: " + cadena2);
        System.out.println("Resultado replace all: " + resultado);

        String resultado2 = cadena2.replaceFirst("\\d", "*");
        System.out.println("Resultado replaceFirst: " + resultado2);

    }

    private void starrtWithExample() {
        var string1 = "Caso A: esto es un string";

        System.out.println("=================");
        System.out.println("Original: " + string1);
        System.out.println("Validador de startWith:" + string1.startsWith("Caso A"));
        System.out.println("Validador de startWith con indice:" + string1.startsWith("A", 5));
        System.out.println("Validador de endwith string:" + string1.endsWith("string"));
        System.out.println("Validador de wndWith String:" + string1.endsWith("String"));
    }

    private void formattingExample() {
        var string1 = " Una cadena para formatear ";

        System.out.println("=================");
        System.out.println("Original: " + string1);
        var modificado = string1.toUpperCase();
        System.out.println("ejemplo toUpperCase:" + modificado + "|");

        modificado = string1.toLowerCase();
        System.out.println("ejemplo toLowerCase:" + modificado + "|");

        modificado = string1.trim();
        System.out.println("ejemplo trim: |" + modificado + "|");

        modificado = string1.strip();
        System.out.println("ejemplo strip: |" + modificado + "|");

        modificado = string1.stripLeading();
        System.out.println("ejemplo stripLeading: |" + modificado + "|");

        modificado = string1.stripTrailing();
        System.out.println("ejemplo stripTrailing: |" + modificado + "|");
    }

    private void formattedExample() {
        String nombre = "Juan";
        String producto = "Manzana";
        int cantidad = 5;

        // La s significa String y la d significa decimal (entero)
        String mensaje = String.format("Hola %s, has comprado %d unidades de %s.", nombre, cantidad, producto);

        System.out.println(mensaje);
        // Salida: Hola Juan, has comprado 5 unidades de Manzana.

        String saludo = "Hola, %s. Hoy es %s.".formatted("Ana", "Lunes");
        System.out.println(saludo);

        String a = "A";
        String b = "B";

        // 2$s toma el segundo argumento, 1$s el primero
        String resultado = String.format("Primero %2$s, luego %1$s, y de nuevo %2$s", a, b);

        System.out.println(resultado);
        // Salida: Primero B, luego A, y de nuevo B

    }

    private void ejemploStringBuilder(){
        var ejemplo = new StringBuilder();
        var ejemplo1 = new StringBuilder("Hola Mundo");

        ejemplo1.append(12);
        ejemplo1.append("  Esto siegue siendo una prueba");

        System.out.println("Ejemplo1: " + ejemplo1.toString());

        ejemplo1.delete(0, ejemplo1.length());
        ejemplo1.append("Hola mundo final");

        System.out.println("Ejemplo1: " + ejemplo1.toString());

        System.out.println("Ejemplo: " + ejemplo.toString());
    }
}
