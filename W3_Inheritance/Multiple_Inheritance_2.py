class Greet1:
    def greet(self):
        print("Hello from Greet1")

class Greet2:
    def greet(self):
        print("Hello from Greet2")

class Main(Greet1, Greet2):
    pass

obj=Main()
obj.greet()  # This will call Greet1's greet method due to MRO (Method Resolution Order)