# airtribe_sahana
Airtribe projects

Project :

The student course management system allows to manage students,courses, and enrollments

Student Management
--add student
--remove student
--update student
--view students
--find student

Course Management
--add course
--update course
--delete course
--view courses

Enrollment management
--enroll students
--view enrollments
--cancel enrollemnt

Tech stack:
-java
-ArrayList


How to compile and run
Install Java JDK (Java 25).
Configure the Java environment variables if required.
Open the project in a terminal or Java IDE.
Run ui/Main.java

Why ArrayList is used?
--dynamic size
--easy to add/remove
--easy to access


Why static variables?
Static variables belong to the class rather than individual objects
Static methods can be called directly using the class name without creating an object.
It avoids creating multiple ID generator objects.


Where I Used Inheritance and What I Gained From It
I used inheritance by creating a base class called Person.

The Student class extend the Person class.

benefits : code reusability,less code duplication,easy mainatanence,polymorphism

Exception Handling
I implemented custom exceptions to handle errors in the application.

For example:

EntityNotFoundException is used when a student or course does not exist.