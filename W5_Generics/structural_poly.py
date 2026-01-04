class A:
    def f(self):
        print("Method f from class A")

class B:
    def f(self):
        print("Method f from class B")

def sfucntion(obj):
    obj.f()  # here we c that we dont care abt obj class but just  should have f as a method in their class

# this in called structural polymorphism

obj1=A()
obj2=B()

sfucntion(obj1)  # Output: Method f from class A
sfucntion(obj2)  # Output: Method f from class B