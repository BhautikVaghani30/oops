package Abstraction.Question_3.src.service;

public abstract class Vehicle {
  public abstract void start();

  public abstract void stop();

  public abstract void travel(double distance);

  public abstract double getEnergyLevel();

  public abstract double getTotalDistance();

  protected static void validate(
      String registrationNumber, String brand, double energyLevel, double totalDistance) {
    if (registrationNumber == null) {
      throw new IllegalArgumentException("Registration cannot be null");
    }
    if (brand == null) {
      throw new IllegalArgumentException("Brand cannot be null");
    }
    if (energyLevel < 0) {
      throw new IllegalArgumentException("EnergyLevel cannot be negative");
    }
    if (totalDistance < 0) {
      throw new IllegalArgumentException("TotalDistance cannot be negative");
    }
  }
  protected double calculateEnergyConsumption(double distance, double energyUnit) {
      if (Double.isNaN(distance) || Double.isInfinite(distance) || distance < 0) {
          throw new IllegalArgumentException("Distance must be a non-negative finite value");
      }
      return distance / energyUnit;
  }
}
