package Abstraction.Question_3.src.impl;

import Abstraction.Question_3.src.service.Vehicle;

public final class ElectricCar extends Vehicle {
  private static final double ENERGY_UNIT = 5.0;

  public ElectricCar(
      String registrationNumber, String brand, double energyLevel, double totalDistance) {
    super(registrationNumber, brand, energyLevel, totalDistance);
  }

  @Override
  protected double calculateEnergyConsumption(double distance) {
    return distance / ENERGY_UNIT;
  }
}
