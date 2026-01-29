package mg.utils.dao.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import mg.crypto.model.sync.Operation;
import mg.crypto.model.transaction.TimestampAdapter;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Dao {

   public void syncToFirebase(Connection connection) throws Exception{
      try{
         Reflect reflect = new Reflect();
         // Synchronisation
         Gson gson = new GsonBuilder()
                 .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                 .create();

         Operation operation = new Operation();
         operation.setAction("create");
         operation.setTable_type(reflect.getTableName(this));
         operation.setTable_id(this.getLastInsertedId(connection));
         operation.setData(gson.toJson(this));
         operation.create(connection);
      }
      catch(Exception e){
         e.printStackTrace();
         throw e;
      }
   }

   public void deleteToFirebase(int id,Connection connection) throws Exception{
      try{
         Reflect reflect = new Reflect();
         // Synchronisation
         Gson gson = new GsonBuilder()
                 .registerTypeAdapter(Timestamp.class, new TimestampAdapter())
                 .create();

         Operation operation = new Operation();
         operation.setAction("delete");
         operation.setTable_type(reflect.getTableName(this));
         operation.setTable_id(id);
         operation.setData(gson.toJson(this));
         operation.create(connection);
      }
      catch(Exception e){
         e.printStackTrace();
         throw e;
      }
   }

   public int getLastInsertedId(Connection connection) throws SQLException {
      int lastId = -1;
      Reflect reflect = new Reflect();
      String tableName = reflect.getTableName(this);
      String idColumn=reflect.pkColonneName(reflect.getColonnes(this));
      String query = "SELECT MAX(" + idColumn + ") AS last_id FROM " + tableName;

      try (Statement statement = connection.createStatement();
           ResultSet resultSet = statement.executeQuery(query)) {
         if (resultSet.next()) {
            lastId = resultSet.getInt("last_id");
         }
      } catch (SQLException e) {
          throw new RuntimeException(e);
      }

       return lastId;
   }

   public int getLastInsertedId(String colName,Connection connection) throws SQLException {
      int lastId = -1;
      Reflect reflect = new Reflect();
      String tableName = reflect.getTableName(this);
      String query = "SELECT MAX(" + colName + ") AS last_id FROM " + tableName;

      try (Statement statement = connection.createStatement();
           ResultSet resultSet = statement.executeQuery(query)) {
         if (resultSet.next()) {
            lastId = resultSet.getInt("last_id");
         }
      } catch (SQLException e) {
         throw new RuntimeException(e);
      }

      return lastId;
   }

   public void create(String idColumnName,int idCol,Connection conn){
      Object obj = this;
      PreparedStatement ps = null;
      Reflect reflect = new Reflect();
      Doc doc = new Doc();
      String tableName = reflect.getTableName(this);
      Field[] colonnes = reflect.getColonnes(this);

      try {
         String sql = doc.prepareSQLRequestForInsert(idColumnName,tableName, colonnes);
         System.out.println(sql);
         ps = conn.prepareStatement(sql);
         int indice = 1;

         for(int i = 0; i < colonnes.length; ++i) {
            if (!reflect.isPK(colonnes[i])) {
               Class var10000 = obj.getClass();
               String var10001 = doc.majFormat(colonnes[i].getName());
               Method objMethod = var10000.getDeclaredMethod("get" + var10001);
               Method psMethod = ps.getClass().getDeclaredMethod("set" + doc.majFormat(colonnes[i].getType().getSimpleName()), Integer.TYPE, colonnes[i].getType());
               psMethod.setAccessible(true);
               Object[] args = new Object[]{indice, objMethod.invoke(obj)};
               psMethod.invoke(ps, args);
               ++indice;
            }
         }

         ps.executeUpdate();
      } catch (Exception var14) {
         throw new RuntimeException(var14);
      }
   }

   public void create(Connection conn) {
      Object obj = this;
      PreparedStatement ps = null;
      Reflect reflect = new Reflect();
      Doc doc = new Doc();
      String tableName = reflect.getTableName(this);
      Field[] colonnes = reflect.getColonnes(this);

      try {
         String sql = doc.prepareSQLRequestForInsert(tableName, colonnes);
         System.out.println(sql);
         ps = conn.prepareStatement(sql);
         int indice = 1;

         for(int i = 0; i < colonnes.length; ++i) {
            if (!reflect.isPK(colonnes[i])) {
               Class var10000 = obj.getClass();
               String var10001 = doc.majFormat(colonnes[i].getName());
               Method objMethod = var10000.getDeclaredMethod("get" + var10001);
               Method psMethod = ps.getClass().getDeclaredMethod("set" + doc.majFormat(colonnes[i].getType().getSimpleName()), Integer.TYPE, colonnes[i].getType());
               psMethod.setAccessible(true);
               Object[] args = new Object[]{indice, objMethod.invoke(obj)};
               psMethod.invoke(ps, args);
               ++indice;
            }
         }

         ps.executeUpdate();
      } catch (Exception var14) {
         throw new RuntimeException(var14);
      }
   }



   public void update(String col_req, String col_condition, Connection conn) {
      Object obj = this;
      PreparedStatement ps = null;
      Reflect reflect = new Reflect();
      Doc doc = new Doc();
      String tableName = reflect.getTableName(this);
      Field[] colonnes = reflect.getColonnes(this);

      try {
         String sql_1 = "";
         Field[] cols1 = reflect.convertToColonnes(col_req, colonnes);
         if (cols1.length <= 0) {
            cols1 = colonnes;
         }

         sql_1 = doc.prepareSQLRequestForUpdate(tableName, cols1);
         String sql_2 = "";
         Field[] cols2 = reflect.convertToColonnes(col_condition, colonnes);
         if (cols2.length <= 0) {
            cols2 = colonnes;
         }

         sql_2 = doc.prepareCodition(tableName, cols2);
         String sql = sql_1 + sql_2;
         System.out.println(sql);
         ps = conn.prepareStatement(sql);
         int indice = 1;
         Field[] var16 = cols1;
         int var17 = cols1.length;

         int var18;
         Field c;
         Method objMethod;
         Method psMethod;
         Object[] args;
         for(var18 = 0; var18 < var17; ++var18) {
            c = var16[var18];
            if (!reflect.isPK(c)) {
               objMethod = obj.getClass().getDeclaredMethod("get" + doc.majFormat(c.getName()));
               psMethod = ps.getClass().getDeclaredMethod("set" + doc.majFormat(c.getType().getSimpleName()), Integer.TYPE, c.getType());
               psMethod.setAccessible(true);
               args = new Object[]{indice, objMethod.invoke(obj)};
               psMethod.invoke(ps, args);
               ++indice;
            }
         }

         var16 = cols2;
         var17 = cols2.length;

         for(var18 = 0; var18 < var17; ++var18) {
            c = var16[var18];
            objMethod = obj.getClass().getDeclaredMethod("get" + doc.majFormat(c.getName()));
            psMethod = ps.getClass().getDeclaredMethod("set" + doc.majFormat(c.getType().getSimpleName()), Integer.TYPE, c.getType());
            psMethod.setAccessible(true);
            args = new Object[]{indice, objMethod.invoke(obj)};
            psMethod.invoke(ps, args);
            ++indice;
         }

         ps.executeUpdate();
      } catch (Exception var23) {
         throw new RuntimeException(var23);
      }
   }

   public void delete(String col_condition, Connection conn) {
      Object obj = this;
      PreparedStatement ps = null;
      Reflect reflect = new Reflect();
      Doc doc = new Doc();
      String tableName = reflect.getTableName(this);
      Field[] colonnes = reflect.getColonnes(this);

      try {
         String sql_2 = "";
         Field[] cols2 = reflect.convertToColonnes(col_condition, colonnes);
         if (cols2.length <= 0) {
            cols2 = colonnes;
         }

         sql_2 = doc.prepareCodition(tableName, cols2);
         String sql = "DELETE FROM " + tableName + sql_2;
         System.out.println(sql);
         ps = conn.prepareStatement(sql);
         int indice = 1;
         Field[] var13 = cols2;
         int var14 = cols2.length;

         for(int var15 = 0; var15 < var14; ++var15) {
            Field c = var13[var15];
            Method objMethod = obj.getClass().getDeclaredMethod("get" + doc.majFormat(c.getName()));
            Method psMethod = ps.getClass().getDeclaredMethod("set" + doc.majFormat(c.getType().getSimpleName()), Integer.TYPE, c.getType());
            psMethod.setAccessible(true);
            Object[] args = new Object[]{indice, objMethod.invoke(obj)};
            psMethod.invoke(ps, args);
            ++indice;
         }

         ps.executeUpdate();
      } catch (Exception var20) {
         throw new RuntimeException(var20);
      }
   }

   public List read(String order_req, Connection conn) {
      Object obj = this;
      List result = new ArrayList();
      PreparedStatement ps = null;
      ResultSet res = null;
      Reflect reflect = new Reflect();
      Doc doc = new Doc();
      String tableName = reflect.getTableName(this);
      Field[] colonnes = reflect.getColonnes(this);

      try {
         String sql = "SELECT * FROM " + tableName + " " + order_req;
         System.out.println(sql);
         ps = conn.prepareStatement(sql);
         res = ps.executeQuery();

         while(res.next()) {
            Object new_obj = obj.getClass().newInstance();
            Field[] var13 = colonnes;
            int var14 = colonnes.length;

            for(int var15 = 0; var15 < var14; ++var15) {
               Field c = var13[var15];
               Method objMethod = obj.getClass().getDeclaredMethod("set" + doc.majFormat(c.getName()), c.getType());
               Method resMethod = res.getClass().getDeclaredMethod("get" + doc.majFormat(c.getType().getSimpleName()), String.class);
               Object[] args = new Object[]{resMethod.invoke(res, reflect.getColonneName(c))};
               objMethod.invoke(new_obj, args);
            }

            result.add(new_obj);
         }

         return result;
      } catch (Exception var20) {
         throw new RuntimeException(var20);
      }
   }

   public List readWhere(String col_condition, String order_req, Connection conn) {
      Object obj = this;
      List result = new ArrayList();
      PreparedStatement ps = null;
      ResultSet res = null;
      Reflect reflect = new Reflect();
      Doc doc = new Doc();
      String tableName = reflect.getTableName(this);
      Field[] colonnes = reflect.getColonnes(this);

      try {
         String sql_2 = "";
         Field[] cols2 = reflect.convertToColonnes(col_condition, colonnes);
         if (cols2.length <= 0) {
            cols2 = colonnes;
         }

         sql_2 = doc.prepareCodition(tableName, cols2);
         String sql = "SELECT * FROM " + tableName + sql_2 + " " + order_req;
         System.out.println(sql);
         ps = conn.prepareStatement(sql);
         int indice = 1;
         Field[] var16 = cols2;
         int var17 = cols2.length;

         int var18;
         Method objMethod;
         for(var18 = 0; var18 < var17; ++var18) {
            Field c = var16[var18];
            objMethod = obj.getClass().getDeclaredMethod("get" + doc.majFormat(c.getName()));
            objMethod = ps.getClass().getDeclaredMethod("set" + doc.majFormat(c.getType().getSimpleName()), Integer.TYPE, c.getType());
            objMethod.setAccessible(true);
            Object[] args = new Object[]{indice, objMethod.invoke(obj)};
            objMethod.invoke(ps, args);
            ++indice;
         }

         res = ps.executeQuery();

         while(res.next()) {
            Object new_obj = obj.getClass().newInstance();
            Field[] var26 = colonnes;
            var18 = colonnes.length;

            for(int var27 = 0; var27 < var18; ++var27) {
               Field c = var26[var27];
               objMethod = obj.getClass().getDeclaredMethod("set" + doc.majFormat(c.getName()), c.getType());
               Method resMethod = res.getClass().getDeclaredMethod("get" + doc.majFormat(c.getType().getSimpleName()), String.class);
               Object[] args = new Object[]{resMethod.invoke(res, reflect.getColonneName(c))};
               objMethod.invoke(new_obj, args);
            }

            result.add(new_obj);
         }

         return result;
      } catch (Exception var24) {
         throw new RuntimeException(var24);
      }
   }
}
