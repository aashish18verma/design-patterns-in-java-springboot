# designPatterns
this is a repository for various design patterns implemented in Java Spring Boot. Each pattern is organized into its own package, and the code is structured to demonstrate the principles and usage of each pattern.
other than these design patterns some are not important and just needed theoretically

Remaining Behavioral Patterns
   These are worth understanding even if you encounter them less frequently in everyday Spring Boot services.
6.2 Mediator
Purpose: Centralize communication between components.
Example:
A chat room acts as a mediator between users.
Instead of each user directly maintaining connections to every other user, messages pass through the chat room.
Useful when many components interact in complicated ways.
6.3 Memento
Purpose: Capture an object's state so it can be restored later without exposing its internal details.
Example:
•	Save draft
•	Restore previous draft
•	Undo an editor operation
6.4 Visitor
Purpose: Define new operations over an object structure without changing the classes representing its elements.
Example:
An application processes different document elements:
•	Paragraph
•	Image
•	Table
Visitors can implement operations such as exporting or calculating statistics.
Tradeoff: Adding new element types can require updating existing visitors.
6.5 Interpreter
Purpose: Define a representation of a grammar and interpret expressions written in that grammar.
Example:
A small rule engine evaluating expressions such as:
priority = HIGH
It is useful for limited domain-specific languages, although a full parser is often better for complex grammars.


