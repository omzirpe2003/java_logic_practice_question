

for x in range(1,5+1,3):
    print(x)

## Multiple return statement
def sumTow(a,b):
    p = "Str"
    return "Demo %i"%(a+b), 10,50

x,y,z = sumTow(210,40)
print(x,y,z)


def addTowNumber(x:int,y:int)-> int:
    return x+y, x,y

x,y,z = addTowNumber("10","10")

print(addTowNumber("10","10"))


def abc(x=10,y=50):
    print(x)
    print(y)

abc()

##Positional Argument
def addDef(*argv):
    for i in argv:
        print(i)

addDef(10,20,30)

##Keyword argument
def demo(**args):
    for key,valu in args.items():
        print(key," : ",valu)

demo(a=10,b=20,c=50)

# def addDef(**args):
#     for key, value in args.items:
#          print(key,value)
# addDef(a=10,b=50,p=80)

def outer():
    def inner1():
        return 10+20
    def inner2():
        return 10+20
    return inner1,inner2

x = outer()
print(x)
for i in x:
    print(i())

def multiply(*args):
    num =1
    for i in args:
        num=num*i
    return num

print(multiply(5,2))


