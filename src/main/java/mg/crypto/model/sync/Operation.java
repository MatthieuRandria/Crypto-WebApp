package mg.crypto.model.sync;


import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;
import mg.utils.dao.utils.Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Table
public class Operation extends Dao {
    @Column(isPK = true)
    int id_operation;
    @Column
    String table_type;
    @Column
    int table_id;
    @Column
    String action;
    @Column
    String data;
    @Column
    boolean isprocessed;

    public Operation() {
    }

    public Operation(int id, String table_type, int table_id, String action, String data, boolean isprocessed) {
        this.id_operation = id;
        this.table_type = table_type;
        this.table_id = table_id;
        this.action = action;
        this.data = data;
        this.isprocessed = isprocessed;
    }

    public Operation(String table_type, int table_id, String action, String data, boolean isprocessed) {
        this.table_type = table_type;
        this.table_id = table_id;
        this.action = action;
        this.data = data;
        this.isprocessed = isprocessed;
    }

    public int getId_operation() {
        return id_operation;
    }

    public void setId_operation(int id) {
        this.id_operation = id;
    }

    public String getTable_type() {
        return table_type;
    }

    public void setTable_type(String table_type) {
        this.table_type = table_type;
    }

    public int getTable_id() {
        return table_id;
    }

    public void setTable_id(int table_id) {
        this.table_id = table_id;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public boolean getIsprocessed() {
        return isprocessed;
    }

    public void setProcessed(boolean processed) {
        isprocessed = processed;
    }


    public void del(Connection connection) throws Exception{
        String sql="delete from operation where id_operation=?";
        PreparedStatement statement=null;
        try {
            statement=connection.prepareStatement(sql);
            statement.setInt(1, id_operation);
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Operation[] findAllByisProcessed(boolean isprocessed,Connection con) throws Exception {
        List<Operation> operations=new ArrayList<>();
        String sql = "Select * from Operation where isprocessed= ?";
        PreparedStatement statement=null;
        try {
            statement = con.prepareStatement(sql);
            statement.setBoolean(1, isprocessed);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                Operation operation=new Operation();
                operation.setId_operation(rs.getInt("id_operation"));
                operation.setTable_type(rs.getString("table_type"));
                operation.setTable_id(rs.getInt("table_id"));
                operation.setAction(rs.getString("action"));
                operation.setData(rs.getString("data"));
                operation.setProcessed(rs.getBoolean("isprocessed"));
                operations.add(operation);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return operations.toArray(new Operation[]{});

    }
}
