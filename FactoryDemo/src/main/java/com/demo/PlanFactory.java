package com.demo;
public class PlanFactory {
    public Plan getPlan(String planType) {
        if (planType == null) return null;

        if (planType.equalsIgnoreCase("DOMESTIC")) {
            return new DomesticPlan();
        } else if (planType.equalsIgnoreCase("COMMERCIAL")) {
            return new CommercialPlan();
        }

        return null;
    }
}

