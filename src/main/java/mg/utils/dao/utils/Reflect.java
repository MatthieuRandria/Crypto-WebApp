package mg.utils.dao.utils;

import mg.utils.dao.annotation.Column;
import mg.utils.dao.annotation.Table;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Reflect {
   public String getTableName(Object obj) {
      String result = null;
      Annotation colonne = obj.getClass().getAnnotation(Table.class);
      result = ((Table)colonne).name();
      if (result.equalsIgnoreCase("")) {
         result = obj.getClass().getSimpleName();
      }

      return result;
   }

   public Field[] getColonnes(Object obj) {
      Field[] attr = obj.getClass().getDeclaredFields();
      List fields = new ArrayList();
      Field[] var4 = attr;
      int var5 = attr.length;

      for(int var6 = 0; var6 < var5; ++var6) {
         Field f = var4[var6];
         if (f.isAnnotationPresent(Column.class)) {
            fields.add(f);
         }
      }

      return (Field[])fields.toArray(new Field[0]);
   }

   public boolean isPK(Field field) {
      boolean result = false;
      Annotation colonne = field.getAnnotation(Column.class);
      result = ((Column)colonne).isPK();
      return result;
   }

   public String getColonneName(Field field) {
      String result = null;
      Annotation colonne = field.getAnnotation(Column.class);
      result = ((Column)colonne).name();
      if (result.equalsIgnoreCase("")) {
         result = field.getName();
      }

      return result;
   }

   public Field findColonneByName(String name, Field[] colonnes) {
      Field result = null;
      Field[] var4 = colonnes;
      int var5 = colonnes.length;

      for(int var6 = 0; var6 < var5; ++var6) {
         Field f = var4[var6];
         if (name.equalsIgnoreCase(this.getColonneName(f))) {
            result = f;
            break;
         }
      }

      return result;
   }

   public String pkColonneName(Field[] fields) {
      for (Field f : fields) {
         if(isPK(f)) {
            return f.getName();
         }
      }
      return "";
   }

   public Field[] convertToColonnes(String request, Field[] colonnes) {
      List result = new ArrayList();
      String[] col_name = request.split(",");
      String[] var5 = col_name;
      int var6 = col_name.length;

      for(int var7 = 0; var7 < var6; ++var7) {
         String c = var5[var7];
         Field f = this.findColonneByName(c, colonnes);
         if (f != null) {
            result.add(f);
         }
      }

      return (Field[])result.toArray(new Field[0]);
   }
}
