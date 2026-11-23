x = [1.25, 8.55, 6.3, 7.5, 3, 4, 3];
res = 0
nEle = len(x)

i = 0
while i < nEle:
    print("-----------")
    print("X[", i , "]:", x[i]);
    res = res + x[i]
    i = i + 1
    
print(res)
print(res / nEle)

