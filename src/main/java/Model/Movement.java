package Model;

import java.time.LocalDateTime;

/**
 * Represents a movement displayed in the movements history.
 *
 * @author kevin
 */
public class Movement {

    private Long MovementCode;
    private String MovementType;
    private String MovementOperation;
    private int MovementProducts;
    private String MovementResponsible;
    private LocalDateTime MovementDate;

    /**
     * Default constructor.
     */
    public Movement() {
    }

    public Movement(Long MovementCode, String MovementType, 
            String MovementOperation, int MovementProducts, 
            String MovementResponsible, LocalDateTime MovementDate) {
        this.MovementCode = MovementCode;
        this.MovementType = MovementType;
        this.MovementOperation = MovementOperation;
        this.MovementProducts = MovementProducts;
        this.MovementResponsible = MovementResponsible;
        this.MovementDate = MovementDate;
    }

    // --- Getters and Setters ---

    public Long getMovementCode() {
        return MovementCode;
    }

    public void setMovementCode(Long MovementCode) {
        this.MovementCode = MovementCode;
    }

    public String getMovementType() {
        return MovementType;
    }

    public void setMovementType(String MovementType) {
        this.MovementType = MovementType;
    }

    public String getMovementOperation() {
        return MovementOperation;
    }

    public void setMovementOperation(String MovementOperation) {
        this.MovementOperation = MovementOperation;
    }

    public int getMovementProducts() {
        return MovementProducts;
    }

    public void setMovementProducts(int MovementProducts) {
        this.MovementProducts = MovementProducts;
    }

    public String getMovementResponsible() {
        return MovementResponsible;
    }

    public void setMovementResponsible(String MovementResponsible) {
        this.MovementResponsible = MovementResponsible;
    }

    public LocalDateTime getMovementDate() {
        return MovementDate;
    }

    public void setMovementDate(LocalDateTime MovementDate) {
        this.MovementDate = MovementDate;
    }
    
}

