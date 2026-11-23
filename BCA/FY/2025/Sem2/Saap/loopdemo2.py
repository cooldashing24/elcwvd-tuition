import math

start = 5
end = 50
sqrt = math.sqrt(start)

while sqrt <= end:
    print(f"SQRT of {start} is {sqrt:.2f}")
    start += 1
    sqrt = math.sqrt(start)
