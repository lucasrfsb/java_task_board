package dio.task_board;

import dio.task_board.persistence.migration.MigrationStrategy;
import dio.task_board.ui.MainMenu;

import java.sql.SQLException;

import static dio.task_board.persistence.config.ConnectionConfig.getConnection;


public class TaskBoardApplication {

    public static void main(String[] args) throws SQLException {
        try(var connection = getConnection()){
            new MigrationStrategy(connection).executeMigration();
        }
        new MainMenu().execute();
    }

}