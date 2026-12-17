def first_day():
    return "A partridge in a pear tree."
def second_day():
    song = "\nTwo turtle doves,\nAnd "
    return song + first_day()
def third_day():
    song = "\nThree French hens,"
    return song + second_day()
def fourth_day():
    song = "\nFour calling birds,"
    return song + third_day()
def fifth_day():
    song = "\nFive gold rings,"
    return song + fourth_day()
def sixth_day():
    song = "\nSix geese a-laying,"
    return song + fifth_day()
def seventh_day():
    song = "\nSeven swans a-swimming,"
    return song + sixth_day()
def eightDay():
    song = "\nEight maids a-milking,"
    return song + seventh_day()
def ninth_day():
    song = "\nNine ladies dancing,"
    return song + eightDay()
def tenth_day():
    song = "\nTen lords a-leaping,"
    return song + ninth_day()
def eleventh_day():
    song = "\nEleven pipers piping,"
    return song + tenth_day()
def twelvth_day():
    song = "\nTwelve drummers drumming,"
    return song + eleventh_day()
    
array_of_day = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelveth"]
array_of_methods = [first_day(), second_day(), third_day(), fourth_day(), fifth_day(), sixth_day(), seventh_day(), eightDay(),ninth_day(), tenth_day(), eleventh_day(), twelvth_day()]
for days_counter in range(12):
    print(f"On the {array_of_day[days_counter]} Day of christmas,\nmy true love sent to me\n")
    print(array_of_methods[days_counter])
    print("_____________________________________________")
