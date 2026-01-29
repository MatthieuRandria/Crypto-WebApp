package mg.daoherana.relations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repeatable(HasManyContainer.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface HasMany {
   Class model();

   String parentKeyGetter();

   String foreignKeyGetter();

   String relationName();
}
