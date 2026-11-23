# 1 + 2  + 3 + 4 + 5 = 15
n = 11
start = 2
end = n - 1
isDivided = False
print('B4 Loop')

while start <= end:
    rem = n % start
    print(n, '%', start, '=>', rem)
    if rem == 0:
        isDivided = True
        break
    start = start + 1

if isDivided == True:
    print(n, 'is non-prime')
else:
    print(n, 'is prime')
print('Outside Loop')