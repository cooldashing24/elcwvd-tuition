i = 1
print('B4 Loop: ', i)

while i <= 3:
    print(i)
    i = i + 1

print('After Loop: ', i)    

# Fobonacci

a = 0
b = 1

while a <= 100:
    
    c = a + b
    print({'a': a, 'B': b, 'c': c})
    a = b
    b = c
    
