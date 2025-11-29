#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>

#define STR_LEN 20
#define MAX_ELEM 10

void findUnion(char *group1[], char *group2[], int n1, int n2, char *unionSet[], int *unionCountPtr)
{
       int i, j;
    int unionCount = 0;

    // Iterate over group1
    for (i = 0; i < n1; i++) {
        int isDuplicate = 0;
        
        // Check for duplicates in unionSet
        for (j = 0; j < unionCount; j++) {
            if (strcmp(group1[i], unionSet[j]) == 0) {
                isDuplicate = 1;
                break;
            }
        }

        // Add non-duplicate elements to unionSet
        if (!isDuplicate) {
            unionSet[unionCount] = group1[i];
            unionCount++;
        }
    }

    // Iterate over group2
    for (i = 0; i < n2; i++) {
        int isDuplicate = 0;

        // Check for duplicates in unionSet
        for (j = 0; j < unionCount; j++) {
            if (strcmp(group2[i], unionSet[j]) == 0) {
                isDuplicate = 1;
                break;
            }
        }

        // Add non-duplicate elements to unionSet
        if (!isDuplicate) {
            unionSet[unionCount] = group2[i];
            unionCount++;
        }
    }

    // Store the total number of elements in the union
    *unionCountPtr = unionCount;
}


void printCarInfo(char *unionSet[], int unionCount)
{
     char carName[unionCount][STR_LEN];
    int i;
    for (i = 0; i < unionCount; i++) {
        if (strcmp("citroen_250_2010", unionSet[i]) == 0){strcpy(carName[i],"CITROEN 250 13");}
        if (strcmp("honda_200_2005", unionSet[i]) == 0){strcpy(carName[i],"HONDA 200 18");}
        if (strcmp("mercedes_300_2020", unionSet[i]) == 0){strcpy(carName[i],"MERCEDES 300 3");}
        if (strcmp("nissan_190_2014", unionSet[i]) == 0){strcpy(carName[i],"NISSAN 190 9");}
        if (strcmp("peugeot_210_2000", unionSet[i]) == 0){strcpy(carName[i],"PEUGEOT 210 23");}
        if (strcmp("opel_210_2011", unionSet[i]) == 0){strcpy(carName[i],"OPEL 210 12");}
        if (strcmp("volkswagen_200_2003", unionSet[i]) == 0){strcpy(carName[i],"VOLKSWAGEN 200 20");}
        if (strcmp("suzuki_240_2022", unionSet[i]) == 0){strcpy(carName[i],"SUZUKI 240 1");}
        if (strcmp("bmw_260_2021", unionSet[i]) == 0){strcpy(carName[i],"BMW 260 2");}
    }
    for (i = 0; i < unionCount; i++){
        printf("%s\n", carName[i]);}
    }


int main()
{
    char list[MAX_ELEM][STR_LEN] = {"", "citroen_250_2010", "honda_200_2005",
    "mercedes_300_2020", "nissan_190_2014", "peugeot_210_2000",
    "opel_210_2011", "volkswagen_200_2003", "suzuki_240_2022", "bmw_260_2021"};

    char *group1[MAX_ELEM];
    int n1;

    char *group2[MAX_ELEM];
    int n2;

    int i;
    int ind;

    printf("Number of elements in car group1: ");
    scanf("%d", &n1);
    printf("Entries in car group1: ");
    for (i = 0; i < n1; i++)
    {
        scanf("%d", &ind);
        group1[i] = list[ind];
    }

    printf("\nNumber of elements in car group2: ");
    scanf("%d",&n2);
    printf("Entries in car group2: ");
    for (i = 0; i < n2; i++)
    {
        scanf("%d", &ind);
        group2[i] = list[ind];
    }

    char *unionSet[2*MAX_ELEM];
    int unionCount;

    findUnion(group1, group2, n1, n2, unionSet, &unionCount);

    printf("\ngroup1:\n");
    for (int i = 0; i < n1; i++)
    {
        printf("%s\n",group1[i]);
    }

    printf("\ngroup2:\n");
    for (int i = 0; i < n2; i++)
    {
        printf("%s\n",group2[i]);
    }

    printf("\nunion of group1 and group2:\n");
    for (int i = 0; i < unionCount; i++)
    {
        printf("%s\n",unionSet[i]);
    }

    printf("\nDo you want to print the union set in NAME, max speed and age format (1/0)? ");
    int response;

    scanf("%d", &response);

    if (response == 1)
    {
        printf("\nunion of group1 and group2 in NAME, max speed and age format:\n");
        printCarInfo(unionSet, unionCount);

        printf("\nunion of group1 and group2:\n");
        for (int i = 0; i < unionCount; i++)
        {
            printf("%s\n",unionSet[i]);
        }
    }

    return 0;
}
