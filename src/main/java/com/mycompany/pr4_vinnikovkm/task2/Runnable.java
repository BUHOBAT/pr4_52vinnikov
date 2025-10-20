/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_vinnikovkm.task2;

/**
 *
 * @author student
 */
class Runnable implements java.lang.Runnable {
    private final String name;

    Runnable(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " -> " + i);
            try {
                java.lang.Thread.sleep(300);
            } catch (InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        new java.lang.Thread(new Runnable("Поток-A")).start();
        new java.lang.Thread(new Runnable("Поток-B")).start();
        new java.lang.Thread(new Runnable("Поток-C")).start();
    }
}