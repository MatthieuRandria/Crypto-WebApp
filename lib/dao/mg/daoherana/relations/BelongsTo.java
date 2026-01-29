package mg.daoherana.relations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
@Repeatable(BelongsToContainer.class)
public @interface BelongsTo {
   Class model();

   String parentKeyGetter();

   String foreignKeyGetter();

   String relationName();
}
