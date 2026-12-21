package Abstraction.Question_3.src.impl;

import Abstraction.Question_3.src.service.Vehicle;

public final class Car extends Vehicle {
  private static final double ENERGY_UNIT = 15.0;

  public Car(String registrationNumber, String brand, double energyLevel, double totalDistance) {
    super(registrationNumber, brand, energyLevel, totalDistance);
  }

  @Override
  protected double calculateEnergyConsumption(double distance) {
    return distance / ENERGY_UNIT;
  }
}
