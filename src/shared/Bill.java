package shared;

import java.time.LocalDate;

public class Bill {
    private final String billNo;
    private final LocalDate issuedOn;
    private final double baseCost;
    private final double totalCost;

    Bill(String rentalId, LocalDate issuedOn, double baseCost, double totalCost) {
        this.billNo = numberFor(rentalId);
        this.issuedOn = issuedOn;
        this.baseCost = baseCost;
        this.totalCost = totalCost;
    }

    public static String numberFor(String rentalId) {
        return "B-" + rentalId;
    }

    public String getBillNo() {
        return billNo;
    }

    public LocalDate getIssuedOn() {
        return issuedOn;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public double getAdjustment() {
        return totalCost - baseCost;
    }

    public String getAdjustmentLabel() {
        return getAdjustment() < 0 ? "Long rental discount" : "Extras (AC / insurance)";
    }

    public double getTotalCost() {
        return totalCost;
    }
}
