#include <stdio.h>

int takePow(int num, int p)
{
    int ans;
    if(p == 0)
    {ans = 1;}
    else
    {ans = num * takePow(num, p-1);}
    return ans;
}

int main()
{
    int num;
    int p;

    printf("Enter number> ");
    scanf("%d", &num);
    printf("Enter power> ");
    scanf("%d", &p);
    int ans = takePow(num, p);
    printf("%d Power of: %d is %d",p, num,ans);
    return 0;
}
