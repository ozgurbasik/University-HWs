#include <stdio.h>
#include <math.h>
int d, c;

float f(float x) {
    return pow(x,c) + 2 * d; // Define the function f(x)
}

int main() {
    int a, b, n;
    float h, T, T_area = 0.0;

    printf("Enter value of a: \n");
    scanf("%d", &a);
    printf("Enter value of b: \n");
    scanf("%d", &b);
    printf("Enter value of n: \n");
    scanf("%d", &n);
    printf("Enter value of c: \n");
    scanf("%d", &c);
    printf("Enter value of d: \n");
    scanf("%d", &d);

    h = (float) (b - a) / n; 
    for (float x = a + h; x < b; x += h) {
        T += (f(x)) * 2;
    }
    T_area = (h/2) *(f(a)+f(b)+T);

    printf("T: %.2f\n", T_area);

    return 0;
}