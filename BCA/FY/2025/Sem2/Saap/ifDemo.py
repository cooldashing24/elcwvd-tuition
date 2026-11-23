# sum of series
'''
    start, i = 1
    end = 5
    
    Sum: 1 + 2 + 3 + 4 + 5 = 15,
    identity for `+` is `0`
    x + 0 => x
    
    Fact: 1 * 2 * 3 * 4 * 5 = 120
    identity for `*` is `1`
    x * 1 => x


'''


n = 17

start = 2
end = n - 1
isDivided = False

while start <= end:
    rem = n % start
    print(n, '%', start, '=', rem)
    if rem == 0:
        break
    
    start = start + 1

if isDivided == True:
    print('Non-prime')
else:
    print('prime')

