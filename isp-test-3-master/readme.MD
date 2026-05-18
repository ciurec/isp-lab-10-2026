# Java Task: Parking Lot System with Threads

Simulate a parking lot system where multiple drivers try to park their cars at the same time. Handle situations when no
parking spots are available using a custom exception.

---

## Section 1: Classes and Methods (3P)

### 1. `ParkingLot` Class

Represents a parking lot with a limited number of spots available.

#### Fields:

- `lotId`: Unique identifier for the parking lot.
- `lotName`: Name of the parking lot.
- `spotsAvailable`: Number of parking spots currently available.

#### Method:

- `parkCar()`: Decreases `spotsAvailable` by 1 or throws `NoSpotAvailableException` if none are available. **Display a
  message** when a car is successfully parked (e.g., "Car parked successfully! Spots remaining: X").

**Use Lombok** for this model class to reduce boilerplate code. (1p)

---

### 2. `NoSpotAvailableException` Class

Custom exception thrown when no parking spots are left.

---

### 3. `ParkThread` Class

- Simulates a driver trying to park a car.
- Displays a message when a car is parked successfully and shows how many spots remain.
- Catches and handles the `NoSpotAvailableException`.

---

## Section 2: Implementation (3p)

- Create a `ParkingLot` instance with 4 available spots. 

- Start 6 `ParkThread` instances to simulate drivers trying to park at the same time.

- Handle `NoSpotAvailableException` when no spots are available and show a warning message.

- Use **thread synchronization** (`synchronized`) to ensure only one thread can park a car at a time

---

## Section 3: Thread Creation Styles (2P)

- Use **3 different ways** of creating and starting threads in your application. For example:
    - Extending the `Thread` class.
    - Using anonymous inner classes.
    - Using a lambda expression.

---

## Section 4: Unit Testing (2P)

- Write a **JUnit test** that verifies the behavior of the `ParkingLot` class.
- template.ParkingLotTest that `parkCar()` works correctly when spots are available and that it throws `NoSpotAvailableException` when the parking lot is full.
