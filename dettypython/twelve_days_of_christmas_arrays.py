array_of_days = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelveth"]
array_of_methods = ["A partridge in a pear tree.", "Two turtle doves,", "Three French hens,", "Four calling birds,", "Five gold rings,", "Six geese a-laying,", "Seven swans a-swimming,", "Eight maids a-milking", "Nine ladies dancing,", "Ten lords a-leaping,", "Eleven pipers piping,", "Twelve drummers drumming,"]

for days_counter in range(12):
    print(f"On the {array_of_days[days_counter]} Day of christmas, \nmy true love sent to me\n")

    for gift_counter in range(days_counter, -1, -1):
        if gift_counter == 0 and days_counter > 0:
            print("And ", end="")
        print(array_of_methods[gift_counter])
    print("_____________________________________________")

