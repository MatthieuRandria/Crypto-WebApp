package mg.daoherana;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import mg.dao.utils.Dao;
import mg.dao.utils.Doc;
import mg.dao.utils.Reflect;
import mg.daoherana.relations.BelongsTo;
import mg.daoherana.relations.EagerLoad;
import mg.daoherana.relations.HasMany;
import mg.daoherana.utils.DaoCondition;
import mg.daoherana.utils.DaoRelation;
import mg.daoherana.utils.DbUtils;
import mg.daoherana.utils.DaoRelation.RelationType;

public abstract class DaoHerana extends Dao {
   private HashMap hasManyValues = new HashMap();
   private HashMap belongsToValues = new HashMap();
   protected volatile Map mapLoads = null;
   private ArrayList eagerLoads = new ArrayList();
   private ArrayList relations = new ArrayList();

   private static void hasManyStatic(DaoHerana[] var0, Class var1, DaoCondition var2, String var3, Connection var4, Map var5) {
      DaoHerana var6 = null;

      try {
         var6 = (DaoHerana)var1.getConstructor().newInstance();
         var6.setMapLoads(var5);
         PrintStream var10000 = System.out;
         String var10001 = var1.getName();
         var10000.println("class : " + var10001 + " " + var6.getEagerLoads());
      } catch (Exception var17) {
         throw new RuntimeException(var17.getMessage());
      }

      DaoHerana[] var7 = var6.getAll(var4);
      DaoHerana[] var8 = var0;
      int var9 = var0.length;

      for(int var10 = 0; var10 < var9; ++var10) {
         DaoHerana var11 = var8[var10];
         ArrayList var12 = new ArrayList();
         DaoHerana[] var13 = var7;
         int var14 = var7.length;

         for(int var15 = 0; var15 < var14; ++var15) {
            DaoHerana var16 = var13[var15];
            if (var2.run(var11, var16)) {
               var12.add(var16);
            }
         }

         var11.hasManyValues.put(var3, var12);
      }

   }

   private static void belongsToStatic(DaoHerana[] var0, Class var1, DaoCondition var2, String var3, Connection var4, Map var5) {
      DaoHerana var6 = null;

      try {
         var6 = (DaoHerana)var1.getConstructor().newInstance();
         var6.setMapLoads(var5);
         PrintStream var10000 = System.out;
         String var10001 = var1.getName();
         var10000.println("class : " + var10001 + " " + var6.getEagerLoads());
      } catch (Exception var17) {
         throw new RuntimeException(var17.getMessage());
      }

      DaoHerana[] var7 = var6.getAll(var4);
      DaoHerana[] var8 = var0;
      int var9 = var0.length;

      for(int var10 = 0; var10 < var9; ++var10) {
         DaoHerana var11 = var8[var10];
         DaoHerana var12 = null;
         DaoHerana[] var13 = var7;
         int var14 = var7.length;

         for(int var15 = 0; var15 < var14; ++var15) {
            DaoHerana var16 = var13[var15];
            if (var2.run(var11, var16)) {
               var12 = var16;
               break;
            }
         }

         var11.belongsToValues.put(var3, var12);
      }

   }

   public DaoHerana() {
      this.loadAnnotations();
   }

   public Map getMapLoads() {
      return this.mapLoads;
   }

   public void setMapLoads(Map var1) {
      HashMap var2 = new HashMap();
      Iterator var3 = var1.entrySet().iterator();

      while(var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         var2.put((String)var4.getKey(), List.copyOf((Collection)var4.getValue()));
      }

      this.mapLoads = var2;
      this.addDeepEagerLoads(var2);
   }

   public ArrayList getEagerLoads() {
      return this.eagerLoads;
   }

   public void setEagerLoads(ArrayList var1) {
      this.eagerLoads = var1;
   }

   public void loadAnnotations() {
      Class var1 = this.getClass();
      HasMany[] var2 = (HasMany[])var1.getAnnotationsByType(HasMany.class);
      BelongsTo[] var3 = (BelongsTo[])var1.getAnnotationsByType(BelongsTo.class);
      EagerLoad[] var4 = (EagerLoad[])var1.getAnnotationsByType(EagerLoad.class);
      this.relations.clear();
      DaoRelation[] var5 = this.getRelation();
      int var6 = var5.length;

      int var7;
      for(var7 = 0; var7 < var6; ++var7) {
         DaoRelation var8 = var5[var7];
         this.relations.add(var8);
      }

      HasMany[] var13 = var2;
      var6 = var2.length;

      for(var7 = 0; var7 < var6; ++var7) {
         HasMany var16 = var13[var7];
         this.relations.add(new DaoRelation(RelationType.hasMany, var16.model(), (var1x, var2x) -> {
            try {
               return var1x.getClass().getMethod(var16.parentKeyGetter()).invoke(var1x).equals(var2x.getClass().getMethod(var16.foreignKeyGetter()).invoke(var2x));
            } catch (Exception var4) {
               return false;
            }
         }, var16.relationName()));
      }

      BelongsTo[] var14 = var3;
      var6 = var3.length;

      for(var7 = 0; var7 < var6; ++var7) {
         BelongsTo var17 = var14[var7];
         this.relations.add(new DaoRelation(RelationType.belongsTo, var17.model(), (var1x, var2x) -> {
            try {
               return var1x.getClass().getMethod(var17.parentKeyGetter()).invoke(var1x).equals(var2x.getClass().getMethod(var17.foreignKeyGetter()).invoke(var2x));
            } catch (Exception var4) {
               return false;
            }
         }, var17.relationName()));
      }

      EagerLoad[] var15 = var4;
      var6 = var4.length;

      for(var7 = 0; var7 < var6; ++var7) {
         EagerLoad var18 = var15[var7];
         String[] var9 = var18.value();
         int var10 = var9.length;

         for(int var11 = 0; var11 < var10; ++var11) {
            String var12 = var9[var11];
            if (!this.eagerLoads.contains(var12)) {
               this.eagerLoads.add(var12);
            }
         }
      }

   }

   public DaoHerana[] getAll(String[] var1, Connection var2) {
      return this.select((Map)null, var1, var2);
   }

   public DaoHerana[] getAll(Connection var1) {
      return this.getAll(new String[0], var1);
   }

   public void delete(Connection var1) {
      try {
         Field var2 = this.getPK();
         Reflect var3 = new Reflect();
         if (var2 != null) {
            var2.setAccessible(true);
            this.delete(Map.of(var3.getColonneName(var2), var2.get(this)), var1);
         } else {
            Field[] var4 = var3.getColonnes(this);
            HashMap var5 = new HashMap();
            Field[] var6 = var4;
            int var7 = var4.length;

            for(int var8 = 0; var8 < var7; ++var8) {
               Field var9 = var6[var8];
               var9.setAccessible(true);
               var5.put(var3.getColonneName(var9), var9.get(this));
            }

            this.delete(var5, var1);
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         throw new RuntimeException(var10.getMessage());
      }
   }

   public void delete(Map var1, Connection var2) throws SQLException {
      Reflect var3 = new Reflect();
      String var10000 = var3.getTableName(this);
      String var4 = "DELETE FROM " + var10000;
      PreparedStatement var5 = null;
      if (var1 != null && var1.size() > 0) {
         var4 = var4 + " WHERE ";
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList(var1.keySet());
         var4 = var4 + DbUtils.makeWhereCondition(var7);
         Iterator var8 = var7.iterator();

         while(var8.hasNext()) {
            String var9 = (String)var8.next();
            var6.add(var1.get(var9));
         }

         var5 = DbUtils.getStatement(var4, var6, var2);
      } else {
         var5 = DbUtils.getStatement(var4, List.of(), var2);
      }

      var5.executeUpdate();
      var5.close();
   }

   public DaoHerana find(Object var1, String[] var2, Connection var3) throws SQLException {
      Reflect var4 = new Reflect();
      Field var5 = this.getPK();
      if (var5 == null) {
         throw new RuntimeException("No primary-key, cannot search by id");
      } else {
         DaoHerana[] var6 = this.select(Map.of(var4.getColonneName(var5), var1), var2, var3);
         return var6.length <= 0 ? null : var6[0];
      }
   }

   public DaoHerana[] query(String var1, Object[] var2, String[] var3, Connection var4) {
      try {
         PreparedStatement var5 = DbUtils.getStatement(var1, Arrays.asList(var2), var4);
         ResultSet var6 = var5.executeQuery();
         DaoHerana[] var7 = this.fromResultSet(var6);
         ArrayList var8 = new ArrayList(this.eagerLoads);
         var8.addAll(Arrays.asList((String[])Optional.ofNullable(var3).orElse(new String[0])));
         this.loadEagerLoads(var8, var7, var4);
         return var7;
      } catch (SQLException var9) {
         var9.printStackTrace();
         throw new RuntimeException(var9.getMessage());
      }
   }

   public DaoHerana[] select(Map var1, String[] var2, Connection var3) {
      Reflect var4 = new Reflect();
      String var10000 = var4.getTableName(this);
      String var5 = "SELECT * FROM " + var10000;
      if (var1 != null && var1.entrySet().size() != 0) {
         var5 = var5 + " WHERE ";
         ArrayList var6 = new ArrayList(var1.keySet());
         var5 = var5 + DbUtils.makeWhereCondition(var6);
         System.out.println(var5);
         ArrayList var7 = new ArrayList();
         Iterator var8 = var6.iterator();

         while(var8.hasNext()) {
            String var9 = (String)var8.next();
            var7.add(var1.get(var9));
         }

         return this.query(var5, var7.toArray(), var2, var3);
      } else {
         return this.query(var5, new Object[0], var2, var3);
      }
   }

   protected DaoRelation[] getRelation() {
      return new DaoRelation[0];
   }

   protected void addDeepEagerLoads(Map var1) {
      Iterator var2 = ((List)var1.getOrDefault(this.getClass().getName(), List.of())).iterator();

      while(var2.hasNext()) {
         String var3 = (String)var2.next();
         if (!this.eagerLoads.contains(var3)) {
            this.getEagerLoads().add(var3);
         }
      }

      if (var1.containsKey(this.getClass().getName())) {
         var1.remove(this.getClass().getName());
      }

   }

   protected ArrayList hasMany(String var1, Connection var2) {
      Iterator var3 = this.relations.iterator();

      DaoRelation var4;
      do {
         if (!var3.hasNext()) {
            throw new RuntimeException("Relation not found");
         }

         var4 = (DaoRelation)var3.next();
      } while(!var4.getRelationName().equals(var1));

      return this.hasMany(var4, var2);
   }

   protected DaoHerana belongsTo(String var1, Connection var2) {
      Iterator var3 = this.relations.iterator();

      DaoRelation var4;
      do {
         if (!var3.hasNext()) {
            throw new RuntimeException("Relation not found");
         }

         var4 = (DaoRelation)var3.next();
      } while(!var4.getRelationName().equals(var1));

      return this.belongsTo(var4, var2);
   }

   protected ArrayList hasMany(DaoRelation var1, Connection var2) {
      return this.hasManyValues.containsKey(var1.getRelationName()) ? (ArrayList)this.hasManyValues.get(var1.getRelationName()) : this.hasManyInstance(var1.getDaoClass(), var1.getDaoCondition(), var1.getRelationName(), var2);
   }

   protected DaoHerana belongsTo(DaoRelation var1, Connection var2) {
      return this.belongsToValues.containsKey(var1.getRelationName()) ? (DaoHerana)this.belongsToValues.get(var1.getRelationName()) : this.belongsToInstance(var1.getDaoClass(), var1.getDaoCondition(), var1.getRelationName(), var2);
   }

   protected Field getPK() {
      Reflect var1 = new Reflect();
      Field[] var2 = var1.getColonnes(this);
      Field[] var3 = var2;
      int var4 = var2.length;

      for(int var5 = 0; var5 < var4; ++var5) {
         Field var6 = var3[var5];
         if (var1.isPK(var6)) {
            return var6;
         }
      }

      return null;
   }

   private DaoHerana[] castToArray(List var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         Object var4 = var3.next();
         var2.add((DaoHerana)var4);
      }

      return (DaoHerana[])var2.toArray((Object[])Array.newInstance(this.getClass(), 0));
   }

   private void loadEagerLoads(ArrayList var1, DaoHerana[] var2, Connection var3) {
      this.loadEagerLoads(var1, var2, var3, (Map)Optional.ofNullable(this.getMapLoads()).orElse(new HashMap()));
   }

   private void loadEagerLoads(ArrayList var1, DaoHerana[] var2, Connection var3, Map var4) {
      var1.addAll(this.getEagerLoads());
      var1 = new ArrayList(new HashSet(var1));
      DaoHerana[] var5 = var2;
      int var6 = var2.length;

      for(int var7 = 0; var7 < var6; ++var7) {
         DaoHerana var8 = var5[var7];
         var8.mapLoads = var4;
         var8.setEagerLoads(var1);
      }

      Iterator var9 = this.relations.iterator();

      while(var9.hasNext()) {
         DaoRelation var10 = (DaoRelation)var9.next();
         if (var1.contains(var10.getRelationName())) {
            if (var10.getType().equals(RelationType.hasMany)) {
               hasManyStatic(var2, var10.getDaoClass(), var10.getDaoCondition(), var10.getRelationName(), var3, var4);
            } else if (var10.getType().equals(RelationType.belongsTo)) {
               belongsToStatic(var2, var10.getDaoClass(), var10.getDaoCondition(), var10.getRelationName(), var3, var4);
            }
         }
      }

   }

   private ArrayList hasManyInstance(Class var1, DaoCondition var2, String var3, Connection var4) {
      ArrayList var5 = new ArrayList();

      DaoHerana var6;
      try {
         var6 = (DaoHerana)var1.getConstructor().newInstance();
         var6.setMapLoads(this.mapLoads);
      } catch (Exception var12) {
         Class var10002 = var12.getClass();
         throw new RuntimeException(var10002 + " - " + var12.getMessage());
      }

      DaoHerana[] var7 = var6.getAll(var4);
      DaoHerana[] var8 = var7;
      int var9 = var7.length;

      for(int var10 = 0; var10 < var9; ++var10) {
         DaoHerana var11 = var8[var10];
         if (var2.run(this, var11)) {
            var5.add(var11);
         }
      }

      this.hasManyValues.put(var3, var5);
      return var5;
   }

   private DaoHerana belongsToInstance(Class var1, DaoCondition var2, String var3, Connection var4) {
      DaoHerana var5;
      try {
         var5 = (DaoHerana)var1.getConstructor().newInstance();
         var5.setMapLoads(this.mapLoads);
      } catch (Exception var12) {
         Class var10002 = var12.getClass();
         throw new RuntimeException(var10002 + " - " + var12.getMessage());
      }

      DaoHerana var6 = null;
      DaoHerana[] var7 = var5.getAll(var4);
      DaoHerana[] var8 = var7;
      int var9 = var7.length;

      for(int var10 = 0; var10 < var9; ++var10) {
         DaoHerana var11 = var8[var10];
         if (var2.run(this, var11)) {
            var6 = var11;
            break;
         }
      }

      this.belongsToValues.put(var3, var6);
      return var6;
   }

   private DaoHerana[] fromResultSet(ResultSet var1) throws SQLException {
      DaoHerana var2 = this;
      ArrayList var3 = new ArrayList();
      Doc var4 = new Doc();
      Reflect var5 = new Reflect();
      Field[] var6 = var5.getColonnes(this);

      while(var1.next()) {
         Object var7 = null;

         try {
            var7 = var2.getClass().getConstructor().newInstance();
         } catch (Exception var16) {
            var16.printStackTrace();
         }

         Field[] var8 = var6;
         int var9 = var6.length;

         for(int var10 = 0; var10 < var9; ++var10) {
            Field var11 = var8[var10];
            Method var12 = null;
            Method var13 = null;

            try {
               var12 = var2.getClass().getDeclaredMethod("set" + var4.majFormat(var11.getName()), var11.getType());
               var13 = var1.getClass().getDeclaredMethod("get" + var4.majFormat(var11.getType().getSimpleName()), String.class);
               Object[] var14 = new Object[]{var13.invoke(var1, var5.getColonneName(var11))};
               var12.invoke(var7, var14);
            } catch (Exception var15) {
               var15.printStackTrace();
            }
         }

         var3.add(var7);
      }

      return this.castToArray(var3);
   }
}
