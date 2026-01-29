package mg.daoherana.utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;

public class DbUtils {
   private DbUtils() {
   }

   public static PreparedStatement getStatement(String var0, Iterable var1, Connection var2) throws SQLException {
      PreparedStatement var3 = var2.prepareStatement(var0);
      int var4 = 1;
      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         Object var6 = var5.next();
         var3.setObject(var4++, var6);
      }

      return var3;
   }

   public static String makeWhereCondition(Iterable var0, String var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         String var4 = (String)var3.next();
         var2.add(var4 + " = ?");
      }

      return String.join(" " + var1 + " ", var2);
   }

   public static String makeWhereCondition(Iterable var0) {
      return makeWhereCondition(var0, "AND");
   }
}
