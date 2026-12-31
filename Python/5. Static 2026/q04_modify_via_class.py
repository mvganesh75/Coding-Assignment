"""4. Modify a class variable via the class name."""


class Course:
    academy_name = "JALA Academy"


if __name__ == "__main__":
    c1 = Course()
    c2 = Course()

    Course.academy_name = "JALA Global Academy"
    print("Via Class:", Course.academy_name)
    print("Via Instance 1:", c1.academy_name)
    print("Via Instance 2:", c2.academy_name)
