# Count the number of words in a sentence

# Ask the user to enter a sentence.
sentence = input("Enter a sentence: ")

# split() separates the sentence wherever there is whitespace.
words = sentence.split()

# len() gives the number of words in the list.
word_count = len(words)

print("Number of words:", word_count)


# Example:
# Enter a sentence: Python is easy to learn
# Number of words: 5
