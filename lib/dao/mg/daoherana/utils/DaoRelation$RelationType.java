package mg.daoherana.utils;

public enum DaoRelation$RelationType {
   hasMany,
   belongsTo;

   // $FF: synthetic method
   private static DaoRelation$RelationType[] $values() {
      return new DaoRelation$RelationType[]{hasMany, belongsTo};
   }
}
