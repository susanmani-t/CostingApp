package com.example.promeddevicescosting;

public class CostCalculator {

    public static CalculationResult calculateCost(BeadwireType type, MonthlyData monthlyData) {
        CalculationResult result = new CalculationResult();

        // Wire rope cost
        double wireRopeCostPerMeter = type.getWireRopeType().equals("7x7") ?
                monthlyData.getCost7x7PerMeter() : monthlyData.getCost1x19PerMeter();
        double wireRopeCost = type.getWireRopeLength() * wireRopeCostPerMeter;

        // Sleeve cost
        double rawMaterialCostPerSleeve = monthlyData.getCostRawMaterialPerKg() /
                type.getSleevesPerKgRod();
        double transportationCostPerSleeve = monthlyData.getTransportationCostPerShipment() /
                monthlyData.getSleevesPerShipment();
        double sleeveCost = rawMaterialCostPerSleeve +
                monthlyData.getCostSleevePerSleeve() +
                transportationCostPerSleeve;

        // Packaging cost
        double boxCostPerBeadwire = monthlyData.getCostBoxPerBox() /
                (type.getBoxReuseCount() * type.getAverageBeadwiresPerBox());
        double lidCostPerBeadwire = monthlyData.getCostLidPerLid() /
                (type.getLidReuseCount() * type.getAverageBeadwiresPerBox());
        double packagingCost = boxCostPerBeadwire + lidCostPerBeadwire;

        // Total cost
        double totalCost = wireRopeCost + sleeveCost + packagingCost;

        result.setBeadwireTypeName(type.getName());
        result.setMonthYear(monthlyData.getMonthYear());
        result.setTimestamp(monthlyData.getTimestamp());
        result.setWireRopeCost(wireRopeCost);
        result.setSleeveCost(sleeveCost);
        result.setPackagingCost(packagingCost);
        result.setCostPerBeadwire(totalCost);

        return result;
    }
}
