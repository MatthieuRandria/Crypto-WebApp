package mg.daoherana.utils;

public class DaoRelation {
   private final mg.daoherana.utils.DaoRelation.RelationType type;
   private final Class daoClass;
   private final DaoCondition daoCondition;
   private final String relationName;

   public DaoRelation(mg.daoherana.utils.DaoRelation.RelationType var1, Class var2, DaoCondition var3, String var4) {
      this.type = var1;
      this.daoClass = var2;
      this.daoCondition = var3;
      this.relationName = var4;
   }

   public String toString() {
      mg.daoherana.utils.DaoRelation.RelationType var10000 = this.type;
      return "DaoRelation [type=" + var10000 + ", daoClass=" + this.daoClass.getName() + ", daoCondition=" + this.daoCondition + ", relationName=" + this.relationName + "]";
   }

   public mg.daoherana.utils.DaoRelation.RelationType getType() {
      return this.type;
   }

   public Class getDaoClass() {
      return this.daoClass;
   }

   public DaoCondition getDaoCondition() {
      return this.daoCondition;
   }

   public String getRelationName() {
      return this.relationName;
   }
}
