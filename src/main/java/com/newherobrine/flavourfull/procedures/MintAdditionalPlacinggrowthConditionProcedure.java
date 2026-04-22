package com.newherobrine.flavourfull.procedures;

public class MintAdditionalPlacinggrowthConditionProcedure {
   public static boolean execute(double y) {
      boolean CanPlace = false;
      CanPlace = false;
      if (y >= 128.0) {
         CanPlace = true;
      }

      return CanPlace;
   }
}
