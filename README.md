# DCIT 201 Assignment 1 - Java

**Name:** Patrick Tetteh
**Student ID:** 22437892
**Repository:** https://github.com/dangerwrld/dcit201-assignment1-java-22437892

## How to run

### Q1 Encapsulation
    cd q1-encapsulation
    javac *.java
    java WalletTest

### Q2 Inheritance
    cd q2-inheritance
    javac *.java
    java VehicleTest

### Q3 Polymorphism
    cd q3-polymorphism
    javac *.java
    java PayrollTest

### Q4 Abstraction
    cd q4-abstraction
    javac *.java
    java NotificationTest

## Output

### Q1 Output
~~~
Valid deposit 6000: true
Invalid deposit -100: false
Withdraw wrong PIN: false
Withdraw 1000 correct PIN: true
Transfer 500 to Kwame: true
Withdraw more than balance: false
Withdraw breaking daily limit: false
Change PIN: true
Invalid phone caught: Invalid phone number
Ama Mensah (024****567): GHS 4500.00
Kwame Boateng (055****543): GHS 500.00
Ama transactions: 3
Kwame transactions: 1
~~~

### Q2 Output
~~~
Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Madina
Fare for 20 km: GHS 21.00

Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
~~~

### Q3 Output
~~~
E001 | Ama Serwaa | Salaried | GHS 4500.00
E002 | Kwame Boateng | Hourly | GHS 4375.00
E003 | Efua Asante | Hourly | GHS 3750.00
E004 | Yaw Darko | Commission | GHS 3500.00
E005 | Abena Osei | Intern | GHS 1200.00
Total payroll: GHS 17325.00
Bonus (10%) for Ama: GHS 450.00
Bonus (15%) for Ama: GHS 675.00
Ama Serwaa is on a fixed amount.
Kwame Boateng worked 170 hours.
Efua Asante worked 150 hours.
Yaw Darko sold GHS 30000.00.
Abena Osei is on a fixed amount.
~~~

### Q4 Output
~~~
Sent via SMS to 0244123456: Your DCIT 201 lab is tomorrow ... (Cost: GHS 0.05)
Sent via Email to patrick@st.ug.edu.gh: Assignment 1 deadline reminder... (Cost: GHS 0.00)
Sent via Push to tok_abc123456789: New announcement posted on Sak... (Cost: GHS 0.00)
FAILED via SMS to 12345: invalid recipient
Sent via SMS to 0551234567: This is a very long SMS messag... (Cost: GHS 0.10)
Total cost: GHS 0.15

Scheduling:
SMS to 0244123456 scheduled for 2026-12-28 09:00
Email to patrick@st.ug.edu.gh scheduled for 2026-12-28 09:00
SMS to 0551234567 scheduled for 2026-12-28 09:00
~~~

## README Questions

### Q1
Encapsulation helps protect the wallet’s information and prevent unauthorized access. If setBalance() were public, anyone could change the balance without following the deposit rules or daily limits. Making getPin() public would expose the user’s secret PIN, which could create security problems. Keeping the balance private prevents outside code from changing it directly and ensures that all transactions follow the correct rules.
### Q2 One is calculateBonus(Employee e) and the other is calculateBonus(Employee e, double percent). Same name, different parameters.Because each subclass overrides getRole() (and calculatePay()), Java uses the actual object type at run-time, not the Employee reference type.
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus

Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    @Override public String getRegistrationNumber() { return "x"; }
                            ^
  overridden method is final
1 error

Vehicle marked getRegistrationNumber() as final. Final means "this method is finished, no subclass can change it." So when Taxi tried to override it, the compiler stopped it. That protects the registration number from being changed or faked.

### Q3
The two calculateBonus methods: what is different between them?The array is Employee[], but inside it are Salaried, Hourly, etc. Why does each one print its own correct role?ACompile-time polymorphism is method overloading, where the compiler chooses the method based on the arguments passed. In my code, calculateBonus(Employee e) and calculateBonus(Employee e, double percent) are overloaded in Payroll. Run-time polymorphism is method overriding, where Java chooses the method based on the actual object at run-time. In my code, each object in the Employee[] array calls its own overridden calculatePay() and getRole(), so Salaried, Hourly, and Commissioned employees behave differently. 
### Q4
BadTest.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error

Q4: Why did that error happen? Why is Notification an abstract class while Schedulable is an interface?
The error happened because Notification is abstract, so Java does not allow creating an object directly from it with new. It is only a template for subclasses like EmailNotification and SmsNotification, which provide the actual send() and describe() methods. Notification is an abstract class because all notifications share common state and code, such as recipient, message, the constructor, and getters. Schedulable is an interface because it only defines a capability, schedule(String dateTime), without shared data, and unrelated classes can implement it.
## AI Use Statement


I used Meta AI while completing this assignment. I used it to explain compile-time versus run-time polymorphism and abstract classes versus interfaces, to help me find the overloaded calculateBonus methods in my code using terminal commands, and to help draft the wording of my README answers for Q3 and Q4, which I checked against my own code before pasting them in.




