class Vehicle:
    def __init__(self,name,speed):
        self.name=name
        self.speed=speed
    
    def setspeed(self,speed):
        self.speed=speed
    
    def display(self):
        print(f"Vehicle Name: {self.name}, Speed: {self.speed} km/h" )


car1=Vehicle('BMV',150.4)
car1.display()
car1.setspeed(180.5)
car1.display()
print(car1.name)
