/*
* File: Storage.java
* Author: Pásztor László
* Copyright: 2026, Pásztor László
* Group: Szoft/II/E
* Date: 2026-03-30
* Github: https://github.com/pasztorlaszlozoltan9/haromher
* Licenc: MIT
*/

package com.example;

import java.io.FileWriter;
import java.io.IOException;

public class Storage {
    public static void writeContent(String areaStr){
        try {
            tryWriteContent(areaStr);
        } catch (IOException e) {
            System.err.println("Hiba! A fájl nem írható!");
            System.err.println(e.getMessage());
        }
    }
    private static void tryWriteContent(String areaStr) throws IOException{
        FileWriter fileWriter = new FileWriter("teruletek.txt", true);
        fileWriter.write(areaStr + "\n");
        fileWriter.close();
    }
}
