package org.kurokami.examples;

public class StringExamples {

    public void createNewStrings() {

        // Creamos una instancia nueva con la palabra reservada new
        var ejemplo1 = new String();

        // Creamos una nueva instancia utilizando directamente el valor a asignar
        String ejemplo2 = "Esto es un String de ejemplo";

        // Esto es un string resultante de una operacion
        var ejemplo3 = ejemplo2 + " de nuevo";

        // Para poder crear un String desde un dato que no sea del mismo tipo necesita
        // ser convertido a este tipo de dato
        // String ejemplo4 = 45;
        String ejemplo4 = Integer.toString(45);

        System.out.println(
                "Valor de la variable ejemplo1: " + ejemplo1 + " | Tipo de dato: " + ejemplo1.getClass().getName());

        System.out.println(
                "Valor de la variable ejemplo2: " + ejemplo2 + " | Tipo de dato: " + ejemplo2.getClass().getName());

        System.out.println(
                "Valor de la variable ejemplo3: " + ejemplo3 + " | Tipo de dato: " + ejemplo3.getClass().getName());

        System.out.println(
                "Valor de la variable ejemplo4: " + ejemplo4 + " | Tipo de dato: " + ejemplo4.getClass().getName());
    }

    public void createNewTextBlocks() {

        // Creamos un string con salto de linea como se hacia antes

        String ejemplo1 = "Linea 1\n" +
                "Linea 2\n" +
                "Linea 3";

        // Creamos un String utilizando el metodo join, este recibe como primer
        // parametro el delimitador y luego
        // recibe nos n valores tipo string que tenga que concatenar y formatear
        // var ejemplo2 = String.join("\n", "Linea 1", "Linea 2", "Linea3");

        var ejemplo3 = """
                    Linea 1
                    Linea 2
                    Linea 3
                """;

        System.out.println("Valor de la variable ejemplo1: \n" + ejemplo1 + " \n Tipo de dato: "
                + ejemplo1.getClass().getName() + "\n");

        // System.out.println("Valor de la variable ejemplo2: \n" + ejemplo2 + " \n Tipo
        // de dato: " + ejemplo2.getClass().getName() + "\n");

        System.out.println("Valor de la variable ejemplo3: \n" + ejemplo3 + " \n Tipo de dato: "
                + ejemplo3.getClass().getName() + "\n");

    }

    public void exampleModifiyingStrings() {

        String ejemploString = "Modificacion 1";
        System.out.println(
                "Direccion String: " + getMemoryDirection(ejemploString) + "  | Valor de cadena: " + ejemploString);
        ejemploString += "Modificacion 2";
        System.out.println(
                "Direccion String: " + getMemoryDirection(ejemploString) + "  | Valor de cadena: " + ejemploString);
        ejemploString = "Modificacion 3";
        System.out.println(
                "Direccion String: " + getMemoryDirection(ejemploString) + "  | Valor de cadena: " + ejemploString);

        System.out.println("=================");
        StringBuilder ejempStringBuilder = new StringBuilder("Modificacion 1");
        System.out.println("Direccion StringBuilder: " + getMemoryDirection(ejempStringBuilder)
                + "  | Valor de cadena: " + ejempStringBuilder.toString());
        ejempStringBuilder.append("Modificacion 2");
        System.out.println("Direccion StringBuilder: " + getMemoryDirection(ejempStringBuilder)
                + "  | Valor de cadena: " + ejempStringBuilder.toString());
        ejempStringBuilder.delete(0, ejempStringBuilder.length());
        ejempStringBuilder.append("Modificacion 3");
        System.out.println("Direccion StringBuilder: " + getMemoryDirection(ejempStringBuilder)
                + "  | Valor de cadena: " + ejempStringBuilder.toString());

    }

    public void executeStringMemoryExample() {

        // Creamos nuestras literales y constantes
        String literal1 = "Hola Mundo";

        String literal2 = "Hola Mundo";

        String literal3 = "Hola mundo";

        String literal4 = "Hola";

        String literal5 = " Mundo";

        // Creamos una string en runtime

        String variable1 = literal4 + literal5;

        // Validamos el uso de memoria
        System.out.println("Direccion Literal1: " + getMemoryDirection(literal1));
        System.out.println("Direccion Literal2: " + getMemoryDirection(literal2));
        System.out.println("Comparacion Entre Literal 1 y Literal 2 : " + (literal1 == literal2));

        System.out.println("=================");
        System.out.println("Direccion Literal1: " + getMemoryDirection(literal1));
        System.out.println("Direccion Literal3: " + getMemoryDirection(literal3));
        System.out.println("Comparacion Entre Literal 1 y Literal 3: " + (literal1 == literal3));

        System.out.println("=================");
        System.out.println("Direccion Literal1: " + getMemoryDirection(literal1));
        System.out.println("Direccion Variable1: " + getMemoryDirection(variable1));
        System.out.println("Comparacion Entre Literal 1 y Variable1:: " + (literal1 == variable1));
        System.out.println("Comparacion Entre Contenido Literal 1 y Variable1: " + (literal1.equals(variable1)));

        // Obligamos a java a ingresar nuestra variable al pool
        String variable2 = (literal4 + literal5).intern();

        // Validamos
        System.out.println("=================");
        System.out.println("Direccion Literal1: " + getMemoryDirection(literal1));
        System.out.println("Direccion Variable2: " + getMemoryDirection(variable2));
        System.out.println("Comparacion Entre Literal 1 y Variable2: " + (literal1 == variable2));
        System.out.println("Comparacion Entre Contenido Literal 1 y Variable2: " + (literal1.equals(variable2)));

    }

    private String getMemoryDirection(String cadena) {
        int direccionMemoria = System.identityHashCode(cadena);
        return Integer.toHexString(direccionMemoria);
    }

    private String getMemoryDirection(StringBuilder cadena) {
        int direccionMemoria = System.identityHashCode(cadena);
        return Integer.toHexString(direccionMemoria);
    }

}
