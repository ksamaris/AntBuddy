package Model;

/**
 *
 * @author kevin
 */
public class UnitMeasure {

    private long UnitMeasureID;
    private String UnitMeasureName;
    private String UnitMeasureType;

    public UnitMeasure() {
    }

    public UnitMeasure(long UnitMeasureID, String UnitMeasureName, String UnitMeasureType) {
        this.UnitMeasureID = UnitMeasureID;
        this.UnitMeasureName = UnitMeasureName;
        this.UnitMeasureType = UnitMeasureType;
    }

    // --- Getters and Setters --

    public long getUnitMeasureID() {
        return UnitMeasureID;
    }

    public void setUnitMeasureID(long UnitMeasureID) {
        this.UnitMeasureID = UnitMeasureID;
    }

    public String getUnitMeasureName() {
        return UnitMeasureName;
    }

    public void setUnitMeasureName(String UnitMeasureName) {
        this.UnitMeasureName = UnitMeasureName;
    }

    public String getUnitMeasureType() {
        return UnitMeasureType;
    }

    public void setUnitMeasureType(String UnitMeasureType) {
        this.UnitMeasureType = UnitMeasureType;
    }

    @Override
    public String toString() {
        return UnitMeasureName;
    }
}
