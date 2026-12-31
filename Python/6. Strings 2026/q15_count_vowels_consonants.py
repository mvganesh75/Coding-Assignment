"""15. Count Vowels and Consonants in a given string."""


def count_vowels_and_consonants(text: str) -> tuple[int, int]:
    vowels_set = set("aeiou")
    vowels = 0
    consonants = 0
    for ch in text.lower():
        if ch.isalpha():
            if ch in vowels_set:
                vowels += 1
            else:
                consonants += 1
    return vowels, consonants


if __name__ == "__main__":
    sample = "Bright IT Career 2026"
    v_count, c_count = count_vowels_and_consonants(sample)
    print(f"String: {sample!r} -> Vowels: {v_count}, Consonants: {c_count}")
