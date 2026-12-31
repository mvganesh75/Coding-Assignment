"""3. Modify a class variable via an instance (creates an instance attribute)."""


class Course:
    academy_name = "JALA Academy"


if __name__ == "__main__":
    course = Course()
    print("Before modification -> Instance:", course.academy_name, "| Class:", Course.academy_name)

    # Assigning via an instance creates/updates an instance attribute shadowing the class variable.
    course.academy_name = "JALA Tech"
    print("After modification  -> Instance:", course.academy_name, "| Class:", Course.academy_name)
