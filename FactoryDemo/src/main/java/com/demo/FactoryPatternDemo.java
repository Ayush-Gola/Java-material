package com.demo;
public class FactoryPatternDemo {
    public static void main(String[] args) {
        PlanFactory planFactory = new PlanFactory();

        Plan plan = planFactory.getPlan("DOMESTIC");
        plan.getRate();
        plan.calculateBill(250);

        Plan plan2 = planFactory.getPlan("COMMERCIAL");
        plan2.getRate();
        plan2.calculateBill(250);
    }
}
 