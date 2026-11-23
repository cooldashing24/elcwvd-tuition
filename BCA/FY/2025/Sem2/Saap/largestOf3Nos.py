x = 300
y = 800
z = 30

if x > y:
    print('x')
    if x > z:
        print('x is largest')
    else:
        print('z is largest')
else:
    print('y')
    if y > z:
        print('y is largest')
    else:
        print('z is largest')