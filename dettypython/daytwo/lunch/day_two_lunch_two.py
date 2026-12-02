fixed_number = 76
guess = int(input("Guess a lucky number: "))

while guess != fixed_number:
    if guess > fixed_number:
        print("Too high!!!")
    elif guess < fixed_number:
        print("Too low!!!")
    guess = int(input("Guess a lucky number: "))
print("Congratulations!! You guessed the correct number!")
        
        

