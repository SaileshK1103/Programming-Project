# Orientation task 3
## 1. (W) Suppose you are compiling statistics on the age structure of students in our group. You should then draw 1000 age values and these should be distributed in the same way as the age distribution of the students in the group. How do you do it? Explain the algorithm in enough details to be able to program it directly. Take an idea/model from the example on the previous section 'Your own distribution'.

    Simulation of age distribution can be done using the following algorithm:
    1. Prepare a cumulative probability table based on the observed age distribution.
    2. Generate a random number between 1-100 for each sample.
    3. Find the age that corresponds to the random number using the cumulative table.
    4. Repeat the process 1000 times to simulate the distribution.
    5. Count how many times each age occurs and calculate percentages.

## 2. (W) Why can't a Singleton object be created from outside the Singleton class using the new operation?

    - In the Singleton pattern, the constructor is marked private. That means only the class itself can instantiate an object. Instead, you access it via a static method (like getInstance()). If new was allowed externally then it would break the “only one instance” rule.

## 3. (W) Familiarize yourself with a few distributions that could be used in the simulator for experimentation. These distributions could be used in the following situations. Find answers online. You can also study other distributions. For example, try to Google search "real life example of normal distribution."

    Some real-life distributions:

    - Uniform Distribution → Customers arriving evenly at random intervals, e.g., people arriving at a cafeteria randomly but evenly over lunch hours.

    - Exponential Distribution → Models inter-arrival times of customers or phone calls.

    - Normal Distribution → Models natural variation like exam scores, service durations, or human heights.

    - Poisson Distribution → Models count of events in fixed time periods, e.g., number of cars arriving at a toll booth per hour.

    These distributions allow the simulator to better represent real-world randomness.