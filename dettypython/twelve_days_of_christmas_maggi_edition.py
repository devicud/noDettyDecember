array_of_days = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelveth"]
array_of_methods = ["Fufu with egusi.", "Two gizdodo,", "Three party jollof,", "Four peppered turkey,","Five meat pies,", "Six plates of fried rice,", "Seven portions of moi moi,", "Eight pieces of suya", "Nine pieces of akara,", "Ten puff-puffs,", "Eleven portions of Ofada rice,", "Twelve pieces of grilled chicken,"]
days = int(input("Enter Number of days (1-12): "))
while days>12 or days<1:
	print("Invalid Input")
	days = int(input("Enter Number of days (1-12): "))  
print()
for days_counter in range(days-1,-1,-1):
    print(f"On the {array_of_days[days_counter]} Day of christmas, \nmy true love sent to me\n")

    for gift_counter in range(days_counter, -1, -1):
        if gift_counter == 0 and days_counter > 0:
            print("And ", end="")
        print(array_of_methods[gift_counter])
    print("_____________________________________________")

