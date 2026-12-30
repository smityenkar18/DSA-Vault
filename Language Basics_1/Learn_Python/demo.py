import sys


name = "Smit"                        # string data type
num = 10                             # integer
num_float = 10.98

print(name + " is a boy ")
print(name + " codes in python ")

first_name = 'Smit'
last_name = 'Yenkar'
full_name = first_name + " " + last_name   # string concatenation
print("Hello World")
print(full_name)
print(full_name[0])

age = '23'
company = 'ANZ'

print(f"Name is {name} and age is {age} and the company is {company}")
print("Name is {} and age is {} and the company is {}".format(name,age,company))


new_name= name.capitalize()
print(name.find("t"))

x = 2**3   # 2^3
print(x)   

nums = float(input())
nums2 = int(input())

nums3 = nums + nums2
print(nums3)

num1 = 20
num2 = 50

if num1 < num2:
   print("num1 is smaller")

print("End of Program")

# for loop

for i in range(0,10):
   print(i)

#in backward

for i in range(16,10,-2):
   print(i)                   # start from 16 , go till 10 , reduce by -2.

# Nested Loop

for i in range(0,5):
   print(f"value of i {i}")
   print("Start of Nested Loop\n")

   for j in range(0,5):
      print(f"value of j {j}")

   print("End of Nested Loop")

# while loop

i =0 
while i<5:
   print(f"value of i = {i}")
   i = i+ 1

# function

def demo():
   print("Hello!")

#non returnable function
def sum_of_two_numbers(a,b):
   print(a+b)

sums = sum_of_two_numbers(4,5)
print(sums)

names = "smit_yenkar"
print(len(names))

def print_details(name,age,college):
   print(f"name is {name} and age is {age}, college is {college}")

print_details(name = 'smit', age = '23', college='MIT')

#Lists

numbers = [1,5,6,7,7,9]
print(numbers)
for items in numbers:
   print(items)

numbers.append(19)

