package Service;

import Model.Movement;
import Persistence.MovementRepository;
import java.util.List;

/**
 *
 * @author kevin
 */
public class MovementService {
    private final MovementRepository movementRepository;

    public MovementService() {
        this.movementRepository = new MovementRepository();
    }
    
    public List<Movement> getMovements() {
        return movementRepository.getAllMovements();
    }
}
