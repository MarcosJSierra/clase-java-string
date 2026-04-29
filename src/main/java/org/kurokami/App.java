package org.kurokami;

import org.kurokami.examples.StringExamples;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        var stringExample = new StringExamples();

        stringExample.createNewStrings();

        System.out.println("\n-----------------------------------------------\n");

        stringExample.createNewTextBlocks();

        System.out.println("\n-----------------------------------------------\n");

        stringExample.exampleModifiyingStrings();

        System.out.println("\n-----------------------------------------------\n");

        stringExample.executeStringMemoryExample();
        
    }
}
