package water.client.internal;

import java.util.UUID;

public interface CapeHolder {
  default void isCrouching(CapePlayerState capePlayerState) {
    WaveyCapes.ensureInitialized();
    CapeSimulation simulation = this.getSimulation();
    if (simulation != null && !simulation.empty()) {
      double doubleValue = capePlayerState.getXCloak() - capePlayerState.getX();
      double doubleValue2 = capePlayerState.getZCloak() - capePlayerState.getZ();
      float floatValue =
          capePlayerState.getYBodyRotO()
              + capePlayerState.getYBodyRot()
              - capePlayerState.getYBodyRotO();
      double amount = CapeMathUtils.computeAmount(floatValue * 0.017453292F);
      double doubleValue3 = -CapeMathUtils.computeAmountWithAmount(floatValue * 0.017453292F);
      float heightMultiplier = WaveyCapes.config.heightMultiplier;
      float straveMultiplier = WaveyCapes.config.straveMultiplier;
      if (capePlayerState.isUnderWater()) {
        heightMultiplier *= 2.0F;
      }
      double doubleValue4 = (capePlayerState.getYo() - capePlayerState.getY()) * 10.0;
      double distance = CapeMathUtils.computeDistance(doubleValue4);
      if (capePlayerState.isUnderWater()) {
        simulation.setGravity(WaveyCapes.config.gravity / 10.0F);
      } else {
        simulation.setGravity(WaveyCapes.config.gravity);
      }
      CapeVector gravityDirection = new CapeVector(0.0F, -1.0F, 0.0F);
      CapeRotation capeRotation =
          new CapeRotation(
              (float) (capePlayerState.getX() - capePlayerState.getXo()),
              (float) (capePlayerState.getZ() - capePlayerState.getZo()));
      capeRotation.computeAmount(-capePlayerState.getYRot());
      double doubleValue5 =
          doubleValue * amount
              + doubleValue2 * doubleValue3
              + distance
              + (capePlayerState.isCrouching() && !simulation.isSneaking() ? 3 : 0);
      double doubleValue6 =
          (capePlayerState.getY() - capePlayerState.getYo()) * heightMultiplier
              + (capePlayerState.isCrouching() && !simulation.isSneaking() ? 1 : 0);
      double doubleValue7 = -capeRotation.amount * straveMultiplier;
      simulation.setSneaking(capePlayerState.isCrouching());
      CapeVector capeVector =
          new CapeVector((float) doubleValue5, (float) doubleValue6, (float) doubleValue7);
      if (capePlayerState.isVisuallySwimming()) {
        float xRot = capePlayerState.getXRot();
        float floatValue2;
        gravityDirection.computeAmount(floatValue2 = xRot + 90.0F);
        capeVector.computeAmount(floatValue2);
      }
      simulation.setGravityDirection(gravityDirection);
      capeVector =
          WaveyCapes.getINSTANCEForINSTANCE().applyModAnimations(capePlayerState, capeVector);
      simulation.applyMovement(capeVector);
      simulation.simulate();
    }
  }

  UUID getWCUUID();

  void setDirty();

  void setLastPlayerAnimatorPosition(CapeVector lastPlayerAnimatorPosition);

  CapeVector getLastPlayerAnimatorPosition();

  default void getSimulationAndCanClass() {
    WaveyCapes.ensureInitialized();
    CapeSimulation simulation = this.getSimulation();
    if (simulation == null || this.canClass(simulation)) {
      simulation = this.getCapeSimulation();
      this.setSimulation(simulation);
    }
    if (simulation != null) {
      if (simulation.init(16)) {
        this.setDirty();
      }
    }
  }

  default CapeSimulation getCapeSimulation() {
    WaveyCapes.ensureInitialized();
    CapeMovement capeMovement = WaveyCapes.config.capeMovement;
    if (capeMovement == CapeMovement.BASIC_SIMULATION) {
      return new BasicCapeSimulation();
    } else if (capeMovement == CapeMovement.BASIC_SIMULATION_3D) {
      return new StickCapeSimulation();
    } else {
      return capeMovement == CapeMovement.DUNGEONS ? new DungeonsCapeSimulation() : null;
    }
  }

  void setSimulation(CapeSimulation simulation);

  default boolean canClass(CapeSimulation capeSimulation) {
    WaveyCapes.ensureInitialized();
    CapeMovement capeMovement = WaveyCapes.config.capeMovement;
    if (capeMovement == CapeMovement.BASIC_SIMULATION
        && capeSimulation.getClass() != BasicCapeSimulation.class) {
      return true;
    } else {
      return capeMovement == CapeMovement.BASIC_SIMULATION_3D
              && capeSimulation.getClass() != StickCapeSimulation.class
          ? true
          : capeMovement == CapeMovement.DUNGEONS
              && capeSimulation.getClass() != DungeonsCapeSimulation.class;
    }
  }

  CapeSimulation getSimulation();
}
