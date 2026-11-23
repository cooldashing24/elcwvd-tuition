x = [20, 22, 25, 24.33, 26, 24, 26.5, 28.47,31,32.59,38,36.4];
m = 0;
mi = 0
nEle = len(x)

i = 0
while i < nEle:
    curEle = x[i]
    print("-----------")
    print("X[", i , "]:", curEle, 'M:', m);
    
    if curEle > m:
        m = curEle
    
    if curEle < mi:
        mi = curEle
        
    print("X[", i , "]:", curEle, 'M:', m);
    
    i = i + 1


print("Maximum: ", m);
print("Minimum: ", mi);