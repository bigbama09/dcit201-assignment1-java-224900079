# DCIT 201 Assignment 1 (Java)

**Name:** Albert Nagotey
**Student ID:** 224900079
**Repository:** https://github.com/bigbama09/dcit201-assignment1-java-224900079

Requires Java 16 or newer. Run each question from the top-level folder of the repository.

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Deposit 8000: true
Deposit -50: false
Deposit 0: false
Withdraw 100, wrong PIN: false
Withdraw 500, correct PIN: true
Withdraw -10: false
Transfer 1000 to Kofi: true
Transfer to null: false
Transfer to own wallet: false
Kofi withdraws 2000 (more than balance): false
Withdraw 4000 (over daily limit): false
Withdraw 3500 (exactly reaches limit): true
Transfer 1 after limit reached: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN 1234 to 4321: true
Old PIN after change: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's phone: 024****567
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 3000.00
Kofi Boateng (020****543): GHS 1000.00
```

### In your README

**Why there is no setBalance().** The balance should change only through a deposit, withdrawal or transfer, because those methods check the rules and count the transaction. A setter would let any code set any amount and skip the checks.

**Why there is no getPin().** The PIN is a secret. The class only needs to check whether a PIN that someone types is correct, so nothing outside the class needs to read it.

**If balance were public.** Code could write `wallet.balance = 1000000;` or make it negative. That would bypass the PIN, the daily limit and the transaction count, and the wallet could no longer be trusted.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-3456-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README

**Class hierarchy**

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

**Overriding getRegistrationNumber() in Taxi** gave this compiler error:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in Vehicle, so no subclass may override it. This guarantees that every vehicle reports the registration number it was created with.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
E001 | Akua Owusu | Salaried | GHS 4000.00
E002 | Yaw Asante | Hourly | GHS 3500.00
E003 | Efua Arthur | Commission | GHS 3000.00
E004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 11700.00
Default bonus for Akua Owusu: GHS 400.00
15% bonus for Akua Owusu: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Arthur sold GHS 30000.00
Kwame Addo is on a fixed amount
```

### In your README

**Compile-time polymorphism** is the two overloaded `calculateBonus` methods in Payroll. The compiler chooses one from the arguments in the call.

**Run-time polymorphism** is the overriding of `calculatePay()` and `getRole()` in the subclasses. When `totalPayroll` or `toString` calls them, the method that runs depends on the actual object.

**Why each role is correct.** `Employee[]` only sets the type of the references. Each element still refers to an HourlyEmployee, CommissionEmployee, Intern or Employee object, and Java picks an overridden instance method from the object's class at run time (dynamic method dispatch).

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lab is at 2pm. (cost GHS 0.05)
SMS to 0209876543: xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx... (cost GHS 0.10)
FAILED: invalid SMS recipient 12345
Email to ama@st.ug.edu.gh: Your results are now available... (cost GHS 0.00)
FAILED: invalid Email recipient ama.mensah@ug
Push to tok_abc12345: New notice from the faculty. (cost GHS 0.00)
FAILED: invalid Push recipient tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### In your README

**`new Notification(...)` in main** gave this compiler error:

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

Notification is abstract. It has methods with no body (`getChannel`, `isValidRecipient`, `getCost`), so an object of it would be incomplete. Only a subclass that implements them can be created.

**Abstract class and interface.** Notification is an abstract class because all notifications share fields, a constructor, getters and the `send()` method. Schedulable is an interface because it only describes an ability that some notifications have (SMS and email) and others do not (push). A class can extend only one class but can implement interfaces as well.

