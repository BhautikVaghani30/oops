package Abstraction.Question_3.src.service;

public abstract class Vehicle {

  private final String registrationNumber;
  private final String brand;
  private boolean running;
  private double energyLevel;
  private double totalDistance;

  public Vehicle(
      String registrationNumber, String brand, double energyLevel, double totalDistance) {
    validate(registrationNumber, brand, energyLevel, totalDistance);
    this.registrationNumber = registrationNumber;
    this.brand = brand;
    this.energyLevel = energyLevel;
    this.totalDistance = totalDistance;
  }

  public void start() {
    if (energyLevel <= 0) {
      throw new IllegalStateException("Cannot start a vehicle without energy");
    }
    this.running = true;
  }

  public void stop() {
    this.running = false;
  }

  public final void travel(double distance) {

    if (!running) {
      throw new IllegalStateException("Vehicle is not running");
    }

    if (!Double.isFinite(distance) || distance <= 0) {
      throw new IllegalArgumentException("Invalid distance");
    }

    double consumption = calculateEnergyConsumption(distance);

    if (!Double.isFinite(consumption) || consumption <= 0) {
      throw new IllegalStateException("Invalid energy consumption");
    }

    if (consumption > energyLevel) {
      throw new IllegalStateException("Insufficient energy");
    }

    double newDistance = totalDistance + distance;

    if (!Double.isFinite(newDistance)) {
      throw new IllegalStateException("Total distance overflow");
    }

    energyLevel -= consumption;
    totalDistance = newDistance;
  }

  public double getEnergyLevel() {
    return this.energyLevel;
  }

  public double getTotalDistance() {
    return this.totalDistance;
  }

  public String getRegistrationNumber() {
    return registrationNumber;
  }

  public boolean isRunning() {
    return running;
  }

  public String getBrand() {
    return brand;
  }

  protected static void validate(
      String registrationNumber, String brand, double energyLevel, double totalDistance) {
    if (registrationNumber == null) {
      throw new IllegalArgumentException("Registration cannot be null");
    }
    if (brand == null) {
      throw new IllegalArgumentException("Brand cannot be null");
    }
    if (!Double.isFinite(energyLevel) || energyLevel < 0) {
      throw new IllegalArgumentException("EnergyLevel cannot be negative");
    }
    if (!Double.isFinite(totalDistance) || totalDistance < 0) {
      throw new IllegalArgumentException("TotalDistance cannot be negative");
    }
  }

  protected abstract double calculateEnergyConsumption(double distance);
}
