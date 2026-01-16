package com.algorithm.region;

public class Zhejiang implements Region {
    @Override
    public String getName() {
        return "浙江";
    }

    public static void main(String[] args) {
        Zhejiang zhejiang = new Zhejiang();
        System.out.println("Region: " + zhejiang.getName());
    }
}
