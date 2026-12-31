"""6. Internal Variables: Single-underscore convention (_var) in Python."""


class Configuration:
    def __init__(self, api_key: str) -> None:
        self.public_name = "Production"
        self._internal_api_key = api_key  # Internal by convention

    def get_masked_key(self) -> str:
        return "*" * (len(self._internal_api_key) - 4) + self._internal_api_key[-4:]


if __name__ == "__main__":
    cfg = Configuration("SECRET-1234")
    print("Recommended access (masked):", cfg.get_masked_key())
    # Technically accessible in Python, though discouraged by convention:
    print("Direct internal access (discouraged):", cfg._internal_api_key)
