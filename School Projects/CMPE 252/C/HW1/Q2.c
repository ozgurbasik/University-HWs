#include <stdio.h>
#include <math.h>

float part_2(float a, float b, float c, int x_n_max);

int main(void) {
    float a;
    float b;
    float c;
    int x_n_max;
    int x_n_min;
    int i;
  
    printf("Enter value of a: \n");
    scanf("%f", &a);
    printf("Enter value of b: \n");
    scanf("%f", &b);
    printf("Enter value of c: \n");
    scanf("%f", &c);
    printf("Enter minimum value of x_n: \n");
    scanf("%d", &x_n_min);
    printf("Enter maximum value of x_n: \n");
    scanf("%d", &x_n_max);

    for (i = x_n_min; i <= x_n_max; i++){ 
        printf("x_%d: %.2f\n",i,part_2(a, b, c, i));
    }
}

float part_2(float a, float b, float c, int x_n_max) 
{
    float part_1 = (((-b + sqrt((b*b)-(4*a*c))) / (2*a)));
    float ans;
        
    if(x_n_max == 1){
        ans = 10 * b + part_1;
    }
    else{
        ans = part_2(a, b, c, x_n_max - 1) * b + part_1;
    }
            
    return(ans);
}