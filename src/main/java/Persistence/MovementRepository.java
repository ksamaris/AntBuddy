package Persistence;

import Model.Movement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kevin
 */
public class MovementRepository {
    public List<Movement> getAllMovements() {

        List<Movement> movementsList = new ArrayList<>();

        String sql = "SELECT * "
                + "FROM reportes.v_movement_history "
                + "ORDER BY movement_date DESC";

        try (Connection conn = new ConnectionDB().establishConnection()) {

            if (conn == null) {
                return movementsList;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Movement movement = new Movement();

                    movement.setMovementCode(
                            rs.getLong("movement_code")
                    );

                    movement.setMovementType(
                            rs.getString("movement_type")
                    );

                    movement.setMovementOperation(
                            rs.getString("movement_operation")
                    );

                    movement.setMovementProducts(
                            rs.getInt("movement_products")
                    );

                    movement.setMovementResponsible(
                            rs.getString("movement_responsible")
                    );

                    Timestamp timestamp = rs.getTimestamp("movement_date");

                    if (timestamp != null) {
                        movement.setMovementDate(
                                timestamp.toLocalDateTime()
                        );
                    }

                    movementsList.add(movement);
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "ERROR loading movements: " + e.getMessage()
            );
        }

        return movementsList;
    }
}
