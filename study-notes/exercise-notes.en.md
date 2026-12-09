# CSC207 exercise notes

## Reading a UML diagram

In the [vehicle diagram](../plantuml/exercises/vehicles-uml-starter.puml), follow the hollow triangle to its parent type. A solid line connects ElectricCar to Car. A dashed line connects ElectricCar to Chargeable. A variable declared as Vehicle can call maxSpeed because Vehicle declares that operation. At runtime an ElectricCar supplies its own implementation. To call charge, the compiler also needs to know the object supports Chargeable.

## Turning a specification into classes

The [library exercise](../plantuml/exercises/library-uml-starter.puml) starts with nouns, but each noun needs a reason to become a class. A title can be a string on Item. A hold needs its own record because it links a member to a particular copy and takes a place in a queue. Two copies can have the same title and different borrowers. A lookup by catalogue number keeps those copies distinct.

The multiplicity at the Loan end is zero or one. A copy on the shelf has no current loan. A checked-out copy has one. A reference copy can still appear in catalogue searches, so it shares the Item fields. Giving it a borrow operation that always fails would make callers handle an avoidable case.

## Walking through a hold

Suppose Ada borrows copy 17, then Ben and Chen request holds in that order. Ada is the borrower. Ben and Chen are the requesters, and Ben is first in the queue. One borrower field cannot represent all three roles. Keeping the current loan on the copy makes it straightforward to check whether a hold is allowed. A central loan register would make it easier to find every overdue loan, but each hold request would need a lookup. Recording availability independently in both places creates a risk that a return updates only one of them.

## Writing a testable use case

In the [study-room scenario](../exercises/design-answers.md), the student is already signed in and has selected a room and time. The trigger is confirming the reservation. Availability can change between selection and confirmation. If two students confirm the same slot, exactly one reservation should exist afterward. One student receives confirmation and the other learns that the slot is unavailable. These outcomes give a tester something to check without specifying how the screen or database must work.

## Strategy and dependency inversion

To test [Strategy](../exercises/ex16-strategy/src/main/java/Navigator.java), keep the Navigator and destination fixed. Ask for driving directions to Library, replace the strategy with TransitDirections, and ask again. The result should change from “Drive to Library” to “Take transit to Library”. Creating a second Navigator would leave the setter untested.

The Manager exercise asks a different question. Could a caller supply a worker implementation written tomorrow? Declaring an IWorker field makes that possible only if the setter stores the supplied object and manage delegates to it. A test worker that returns a distinctive string can reveal a manager that silently constructs a default worker.

## Java details worth testing

- **Aliasing.** After addCopy, change the returned array and check the original. Comparing only their initial contents cannot establish independence. In the number triangle, the opposite property matters: the inner child belongs to two adjacent parents.
- **Equality and ordering.** Two Point instances with equal coordinates must have equal hash codes. Two Words of equal length compare as zero under the exercise’s ordering, even when their spellings differ.
- **Iteration.** Obtain two iterators from one Week. Advance the first twice. The second should still begin on Sunday. This catches a cursor incorrectly shared by the whole collection.
- **Numeric boundaries.** Adding 65 to the largest int before taking the remainder can overflow. Widen the value before adding. Also check the next hash call to confirm that the object stored the new seed.
- **Regular expressions.** Validation checks a whole input. Extraction searches through surrounding text. For a course code such as CSC207H1F, the complete match yields the code and the first capturing group yields 207.
