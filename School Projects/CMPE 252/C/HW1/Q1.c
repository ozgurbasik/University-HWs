#include <stdio.h>
#include <stdlib.h>

int main()
{   char fileName[10];
    printf("Enter txt file name:\n");
     fgets(fileName, sizeof fileName, stdin);
    FILE *file2 =  fopen(fileName,"r");
    int point = 0;
    int team_id;
    char temproary;
    int numberOfteam=0;
    int input_stat_2 = fscanf(file2,"%c",&temproary);
    while(input_stat_2==1){
        if(temproary==' '){
            numberOfteam++;
        }
        input_stat_2 = fscanf(file2,"%c",&temproary);

    }
            printf("There are %d teams in total.\n",numberOfteam);
            fclose(file2);

            FILE *file = fopen(fileName,"r");


    temproary=' ';

    int input_stat_1=fscanf(file,"%d",&team_id);

    while(input_stat_1==1){
            if(temproary == '\n'){
                printf("Team %d: %d\n",team_id,point);
                point=0;
                input_stat_1=fscanf(file,"%d",&team_id);

            }
            else if(temproary=='W'){
                point +=3;
            }
            else if(temproary== 'D'){
                point++;
            }
        input_stat_1=fscanf(file,"%c",&temproary);
    }
     printf("Team %d:%d",team_id,point);
    fclose(file);
    return 0;
}