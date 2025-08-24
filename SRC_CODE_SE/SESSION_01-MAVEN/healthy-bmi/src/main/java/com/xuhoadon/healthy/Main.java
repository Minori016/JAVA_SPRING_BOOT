package com.xuhoadon.healthy;

import com.xuhoadon.health.core.BmiCalculator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Bmi 82KG 1M7: "+
        new BmiCalculator().getBmi(82,1.7));
    }
}