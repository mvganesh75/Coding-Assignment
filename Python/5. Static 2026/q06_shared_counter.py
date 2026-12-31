"""6. Shared Counter Program using a class variable."""


class Student:
    student_count = 0

    def __init__(self, name: str) -> None:
        self.name = name
        Student.student_count += 1


if __name__ == "__main__":
    s1 = Student("Aarav")
    s2 = Student("Diya")
    s3 = Student("Rohan")
    print("Total students created:", Student.student_count)
