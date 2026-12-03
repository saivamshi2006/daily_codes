# Program to check whether a number is prime or not
# A prime number is greater than 1 and has only two factors: 1 and itself.

number = int(input("Enter a number: "))

# Numbers less than 2 are not prime.
if number < 2:
    print(number, "is not a prime number")
else:
    is_prime = True

    # Check whether any number from 2 to number - 1 divides it exactly.
    for i in range(2, number):
        if number % i == 0:
            is_prime = False
            break

    if is_prime:
        print(number, "is a prime number")
    else:
        print(number, "is not a prime number")

# Example:
# Input: 7
# Output: 7 is a prime number
