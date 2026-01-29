package mg.daoherana.utils;

import mg.daoherana.DaoHerana;

@FunctionalInterface
public interface DaoCondition {
   boolean run(DaoHerana var1, DaoHerana var2);
}
