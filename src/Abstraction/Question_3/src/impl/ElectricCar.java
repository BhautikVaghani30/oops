package Abstraction.Question_3.src.impl;

import Abstraction.Question_3.src.service.Vehicle;

public class ElectricCar extends Vehicle {
  private static final double ENERGY_UNIT = 5.0;

  private final String registrationNumber;
  private final String brand;
  private boolean running;
  private double energyLevel;
  private double totalDistance;

  public ElectricCar(
      String registrationNumber, String brand, double energyLevel, double totalDistance) {
    validate(registrationNumber, brand, energyLevel, totalDistance);
    this.registrationNumber = registrationNumber;
    this.brand = brand;
    this.energyLevel = energyLevel;
    this.totalDistance = totalDistance;
  }

  @Override
  public void start() {
    if (energyLevel < 0) {
      throw new IllegalArgumentException("Insufficient energy level");
    }
    this.running = true;
  }

  @Override
  public void stop() {
      this.running = false;
  }

  @Override
  public void travel(double distance) {
    if (!running) {
      throw new IllegalStateException("Vehicle has been stopped");
    }

    double energyConsumption = calculateEnergyConsumption(distance, ENERGY_UNIT);
    if (energyLevel < energyConsumption) {
      throw new IllegalArgumentException("Insufficient energy level");
    }

    energyLevel -= energyConsumption;
    totalDistance += distance;
  }

  @Override
  public double getEnergyLevel() {
    return this.energyLevel;
  }

  @Override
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
}
