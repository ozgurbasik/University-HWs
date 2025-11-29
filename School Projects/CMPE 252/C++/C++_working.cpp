#include <stdio.h>
#include <stdlib.h>

int x;

int main(void) {
    int y;
    char *str;
    str = (char *)malloc(sizeof(char) * 3);
    y = 4;
    printf("stack memory: %d\n", y);
    str[0] = 'm';
    str[1] = 't';
    str[2] = 'y';
    printf("heap memory: %p\n", *str);
    free(str);
    return 0;
}
