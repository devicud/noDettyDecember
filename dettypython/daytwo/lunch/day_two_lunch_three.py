choice = 0
balance = 1000

while choice != 4:
    print("\n===Welcome to ATM!===\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit\n")
    choice = int(input("Choose an Option: "))

    match choice:
        case 1:
            deposit_amount = int(input("\nHow much do you want to deposit: "))
            balance += deposit_amount
            print("\nDeposit successful!!")
        case 2:
            withdrawal_amount = int(input("How much do you want to withdraw: "))
            if withdrawal_amount <= balance:
                balance -= withdrawal_amount
                print("\nWithdrawal Successful!!")
            else:
                print("\nInsufficient Balance")
        case 3:
            print("Your balance is", balance, "Naira")
        case 4:
            print("\nExiting Application...")
        case _:
            print("\nInvalid input")
