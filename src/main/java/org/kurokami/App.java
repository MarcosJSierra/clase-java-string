package org.kurokami;

import org.kurokami.examples.StringExamples;
import org.kurokami.examples.StringMethodsExamples;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        var stringExample = new StringExamples();
        var stringMethodsExamples = new StringMethodsExamples();

        stringExample.createNewStrings();

        System.out.println("\n-----------------------------------------------\n");

        stringExample.createNewTextBlocks();

        System.out.println("\n-----------------------------------------------\n");

        stringMethodsExamples.methodsExamples();

        System.out.println("\n-----------------------------------------------\n");

        stringExample.exampleModifiyingStrings();


        System.out.println("\n-----------------------------------------------\n");

        stringExample.exampleModifiyingStrings();

        System.out.println("\n-----------------------------------------------\n");

        stringExample.executeStringMemoryExample();


        
    }
}
