## 1. (W) Using an example case (health centre, bank, etc.), discuss the meaning and characterisation of all the performance measures discussed in the lesson material using the concepts of the target system.
    Taking bank as an  example case system:
    - Throughput: The number of custormers served per hour.
    - Utilization: The fraction of time tellers are busy.
    - Queue Length: The average number of customers waaiting .
    - Waiting Time: The average time a customer spends in the queue  before service.
    - Response Time: The total time a customer spends in the bank from arrival to departure.
    - Service Time: The average time a teller takes to serve one customer.
    - Arrival Rate: The number of customers entering the system per unit time.
    - Blocking Probaility: The probability that a customer leaves because the bank is full.
    - Server Idle Time: The fraction of time teller are not serving customers.
    
## 2. (W) Consider the categories in which performance measures are maintained/updated/computed. (Think in general terms: service point/customer; not in target system terms.)

    The general simulation concepts:
    - Customer-related measures
        - waiting time
        - response time
        - Probability of waiting
    - Service point-related measures
        - Utilization
        - Throughput (Jobs completed)
        - Idle time
    - System-level measures
        - Queue length
        - Blocking probability
        - Overall throughput

## 3. (W) Design two different systems of three or four service points for a real-world destination. Use real-world concepts. Draw diagrams using the graphical representation of a service point shown in section ´Performance Variables´.

    1. Airport Check-in System
        - Service Point 1: Bag Drop Counter
        - Service Point 2: Security Checkpoint
        - Service Point 3: Boarding Gate

    [Arrival] --> [Bag Drop] --> [Security] --> [Boarding Gate] --> [Exit]

    2. Hospital Emergency System
        - Service Point 1: Reception
        - Service Point 2: Treatment Nurse
        - Service Point 3: Doctor Consultation
        - Service Point 4: Pharmacy

        [Arrival] -> [Queue] -> [Reception]
        |
        v
        [Queue] -> [Triage]
        |
        v
        [Queue] -> [Consultation] -> [Queue] -> [Pharmacy] -> [Exit]


## 4. (W) Write an algorithm in Java or pseudocode for the main loop of the simulator:

## The main loop does all the things required for a three-phase simulation (presented in a section).

## Think in general terms (don't think in detail) and present a general solution. No need for target system concepts.

    ``` Pseudocode
    initialize_simulation()
    Initialize_event_list with first arrival events.
    While simulation not finished DO
        // A-Phase: Advance time
        event = next event from evnt list
        clock = event.time

        // B-Phase: Execute all B-events at this time
        For each event at current clock time
            process event
            schedule future events if needed
        End For

        // C-Phase: Attemot C-events
        Repeat
            executed = false
            For each service point
                If condition met (queue not empty and sever idle) Then
                    start service
                    schedule service completion (B-event)
                    executed = true
                End If
            End For
        Until executed is false
    End While
        
    
## 5. (W) Using the names of the simulator classes, explain the simulator a) what A-phase coding means? b) what coding B-events mean? c) what coding C events means?

    - A-Phase coding (Class: Clock, EventList)
        - Advance the Clock to the time of the next event in EventList.

    - B-event coding (Class: Event, ArrivalProcess):
        - Handle events that change the system state(arrival, departure).
        - Schedule new future events.

    - C-event coding (Class: ServicePoint):
        - Try to start activities if conditions are right (customer waiting, server idle).
        - Schedule future completion events (for example: service finished).