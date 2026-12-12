# Simple Grade Calculator
# This program calculates a student's grade from their marks.

marks = float(input("Enter your marks (0-100): "))

if marks < 0 or marks > 100:
    print("Please enter marks between 0 and 100.")
elif marks >= 90:
    print("Grade: A")
elif marks >= 80:
    print("Grade: B")
elif marks >= 70:
    print("Grade: C")
elif marks >= 60:
    print("Grade: D")
else:
    print("Grade: F")

# The conditions are checked from the highest range to the lowest.

"""
Example:
Input: 85
Output: Grade: B
"""
