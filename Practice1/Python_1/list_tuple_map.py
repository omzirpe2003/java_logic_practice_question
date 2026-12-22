
x = list()
print(x)
print(type(x))

number = list([10,20,30,40])

print(number)
print(type(number))

number = [j for j in range(1,6)]
print(number)


number = [
    "Even" if i % 2 == 0 else "ODD"
    for i in range(1,6)]


print(number)

squre ={}

for i in range(1,6):
    squre[i]=i**2

print(squre)

squreCon = {k:k**2 for k in range(1,6)}
print(squreCon)

evenOddSqure ={
    k:"Even" if k%2==0 else "Odd"
    for k in range(1,6)
}

print(evenOddSqure)

squre = [i*2 for i in range(1,6)]
print(squre)


x= list([1,2,3,4,5,6,7,8])
print(x)

