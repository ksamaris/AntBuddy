package Persistence;

import Model.UnitMeasure;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kevin
 */
public class UnitMeasureRepository {
    
    /**
    * Retrieves the units of measurement stored in the database. 
    *
    * @return a list of units of measurement, sorted by type and name. 
    */
    public List<UnitMeasure> getUnitMeasures() {

        ConnectionDB objcon = new ConnectionDB();
        
        String sql = "SELECT unit_measure_id, unit_measure_name, unit_measure_type "
                   + "FROM app.unit_measure ORDER BY unit_measure_type, unit_measure_name";

        List<UnitMeasure> unitMeasuresList = new ArrayList<>();

        try (Connection conn = objcon.establishConnection(); 
                Statement st = conn.createStatement(); 
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                UnitMeasure unitMeasure = new UnitMeasure();
                unitMeasure.setUnitMeasureID(rs.getLong("unit_measure_id"));
                unitMeasure.setUnitMeasureName(rs.getString("unit_measure_name"));
                unitMeasure.setUnitMeasureType(rs.getString("unit_measure_type"));
                unitMeasuresList.add(unitMeasure);
            }

        } catch (SQLException e) {
            System.err.println("ERROR : " + e.toString());
        }

        return unitMeasuresList;
    }
}
