package Abstraction.Question_3.src;

import Abstraction.Question_3.src.impl.Bike;
import Abstraction.Question_3.src.impl.Car;
import Abstraction.Question_3.src.impl.ElectricCar;
import Abstraction.Question_3.src.service.Vehicle;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    List<Vehicle> vehicles =
        List.of(
            new Car("CAR-001", "Car", 20, 0),
            new Bike("BIKE-001", "Bike", 10, 0),
            new ElectricCar("EV-001", "Electric car", 50, 0));
    double[] tripDistances = {150, 200, 100};

    for (int i = 0; i < vehicles.size(); i++) {
      Vehicle vehicle = vehicles.get(i);
      vehicle.start();
      vehicle.travel(tripDistances[i]);
      System.out.printf(
          "%s (%s): energy remaining = %.2f, distance traveled = %.2f km%n",
          vehicle.getRegistrationNumber(),
          vehicle.getBrand(),
          vehicle.getEnergyLevel(),
          vehicle.getTotalDistance());
    }

    verifyExceptions();
  }

  private static void verifyExceptions() {
    Car emptyCar = new Car("CAR-002", "Car", 0, 0);
    expectException(IllegalStateException.class, emptyCar::start);

    Car notStartedCar = new Car("CAR-003", "Car", 10, 0);
    expectException(IllegalStateException.class, () -> notStartedCar.travel(10));

    Car car = new Car("CAR-004", "Car", 1, 5);
    car.start();
    expectUnchangedAfterFailure(car, 30, IllegalStateException.class);
    expectUnchangedAfterFailure(car, -1, IllegalArgumentException.class);
    car.stop();
    expectUnchangedAfterFailure(car, 10, IllegalStateException.class);
  }

  private static void expectUnchangedAfterFailure(
      Vehicle vehicle, double distance, Class<? extends RuntimeException> expectedException) {
    double energyBefore = vehicle.getEnergyLevel();
    double distanceBefore = vehicle.getTotalDistance();
    expectException(expectedException, () -> vehicle.travel(distance));
    if (vehicle.getEnergyLevel() != energyBefore || vehicle.getTotalDistance() != distanceBefore) {
      throw new AssertionError("Vehicle state changed after a failed trip");
    }
  }

  private static void expectException(
      Class<? extends RuntimeException> expectedException, Runnable action) {
    try {
      action.run();
    } catch (RuntimeException exception) {
      if (expectedException.isInstance(exception)) {
        return;
      }
      throw new AssertionError("Unexpected exception", exception);
    }
    throw new AssertionError("Expected " + expectedException.getSimpleName());
  }
}
