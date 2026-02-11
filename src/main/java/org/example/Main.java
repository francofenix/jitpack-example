package org.example;

import com.soundicly.jnanoidenhanced.jnanoid.NanoIdUtils;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String id = NanoIdUtils.randomNanoId();
        System.out.println(id);


    }
}