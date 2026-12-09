# Course notes design exercises

## Chapter 3. From UML to Java

The two account types inherit the balance and deposit operation. Interest is a separate capability of a savings account. The constructors below also set the overdraft limit or interest rate. Method bodies are included so the declarations can be compiled together.

~~~java
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance, double overdraftLimit) {
        super(balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount < 0 || balance - amount < -overdraftLimit) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance, double rate) {
        super(balance);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount < 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public void addInterest() {
        balance += balance * rate;
    }
}
~~~

The reverse exercise is the [vehicle class diagram](../plantuml/exercises/vehicles-uml-starter.puml). An electric car inherits the implementation of a car and implements the charging interface. Any vehicle must implement or inherit a concrete maximum-speed method before it can be instantiated.

## Chapter 8. Library specification

| Noun or phrase | Design decision |
| --- | --- |
| Item, book, DVD, reference-only item | Item holds the title and unique catalogue number. The book and DVD types use the same loan implementation with periods of 21 and 7 days. A reference item exposes no borrowing operation. |
| Title, number, week | Title and catalogue number are item attributes. A week is a unit in the loan-period rule. |
| Member, librarian | Both have a library identity. The member has a membership number and requests holds. The librarian registers items and authorizes fee waivers. |
| Catalogue, library | The catalogue indexes items by number. The library names the overall system and adds no separate responsibility in this scenario. |
| Loan, hold | A loan records the borrower and due date. A hold records its requester and position in the item’s queue, which still matters after the request ends. |
| Late fee | A balance on the member is sufficient for the stated waiver. A separate fee record would be useful if the specification required an audit history. |

The [library class diagram](../plantuml/exercises/library-uml-starter.puml) assigns borrowing and hold checks to the loanable item. Member login uses the membership number. A librarian adds an item through the catalogue or asks the member account to clear an authorized fee.

### Walk through a hold

1. An authenticated member supplies the catalogue number. The catalogue returns the matching item.
2. The member requests a hold on a borrowable item. The item checks for an active loan. A reference item cannot receive that request.
3. If a loan is active, the item creates a hold for the member, appends it to its ordered queue and returns the hold confirmation. If the item is available, it leaves the queue unchanged and reports that it can be borrowed now.

The loanable item can determine availability from its link to the current loan. This keeps the check beside the hold queue. Alternatively, a circulation register could index active loans by catalogue number. A register makes it easier to find all overdue loans, but claiming an item or placing a hold would then require coordination with that register. Keeping both an independent flag and a register would allow the two answers to disagree.

### Reserve a campus study room

**Primary actor.** A signed-in student wants to reserve one room for a particular time. The student has already selected the room, date and time. The trigger is the student’s request to confirm that selection.

1. The student requests the selected reservation.
2. The system checks that the slot can still be reserved and records the reservation as one operation.
3. The system confirms the room, date and time to the student.

**Success.** One reservation links the student to the selected room and time. An overlapping request cannot claim the same room.

**Alternative at step 2.** Another student has just reserved the slot. The system reports that the room is unavailable and lets the student choose another time. It creates no second reservation.

**Another alternative at step 2.** The selected start time has passed since selection. The system explains why the request cannot proceed and asks the student to choose a future slot. It creates no reservation.

## Chapter 9. SOLID in Java

Calling the parent constructor lets a subclass establish the invariants that clients of the parent rely on. The constructor call alone cannot guarantee substitutability if an overridden method breaks its contract. Private fields protect those invariants from changes outside the class. A generic algorithm bounded by Comparable can accept new types with a suitable ordering, which illustrates the open/closed principle. An interface-typed field can let a high-level class depend on the operation it needs while a caller supplies the implementation, as in the Manager exercise.

The sample Report class mixes report content, file persistence and email delivery. Each changes for a different reason. Keep formatting in Report and give file writing and email delivery to separate components. A caller that selects a destination can work with a small output interface shared by those two components.
