"""2. Access a class variable via an object (instance)."""


class Course:
    academy_name = "JALA Academy"


if __name__ == "__main__":
    course = Course()
    print("Accessed via instance:", course.academy_name)
