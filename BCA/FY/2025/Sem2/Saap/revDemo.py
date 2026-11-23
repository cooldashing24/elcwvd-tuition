n = 3271
r = 0
print(n)

while n > 0:
    rem = n % 10	# extract last digit
    r = r * 10 + rem	# rev logic
    n = n // 10		# to remove last digit
    
print(r)