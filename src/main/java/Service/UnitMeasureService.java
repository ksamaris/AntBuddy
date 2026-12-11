package Service;

import Model.UnitMeasure;
import Persistence.UnitMeasureRepository;
import java.util.List;

/**
 *
 * @author kevin
 */
public class UnitMeasureService {
    
    private final UnitMeasureRepository unitMeasureRepository = new UnitMeasureRepository();
    
    /**
    * Lists all units of measurement from the database.
    *
    * @return registered units of measurement.
    */
    public List<UnitMeasure> uistUnitMeasures(){
        return unitMeasureRepository.getUnitMeasures();
    }
}
