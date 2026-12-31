"""7. Configuration Setting Example using a class variable."""


class AppConfig:
    course_name = "Python Basics"


if __name__ == "__main__":
    cfg1 = AppConfig()
    cfg2 = AppConfig()

    print("Initial config via cfg1:", cfg1.course_name)
    print("Initial config via cfg2:", cfg2.course_name)

    # Updating global configuration via the class affects all instances
    AppConfig.course_name = "Advanced Python"
    print("After class-level update -> cfg1:", cfg1.course_name, "| cfg2:", cfg2.course_name)

    # Overriding on one instance only affects that instance
    cfg1.course_name = "Python Data Science"
    print("After cfg1 override      -> cfg1:", cfg1.course_name, "| cfg2:", cfg2.course_name)
