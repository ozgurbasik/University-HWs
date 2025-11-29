#include <stdio.h>
#include <stdlib.h>
#include <string.h>

typedef struct
{
    unsigned int id; // gamer id
    char name[20]; // gamer name
	char surname[20]; // gamer surname
    char genre[20]; // genre of gamer
    int followerCount; // follower Count of the gamer
} gamer;

void showRecords(FILE *filePtr);

int modifyFollowerCount(FILE *filePtr, unsigned int id, int multiplyFollower);
int insertGamer(FILE *filePtr, unsigned int id, char name[], char surname[], char genre[], int followerCount);
int removeGamer(FILE *filePtr, unsigned int id);
int viewGenreFollows(FILE *filePtr, char genre[], int exactFollower);

int main()
{
    unsigned int id;
    int multiplyFollower;
    int status;

    char name[20];
    char surname[20];
	char genre[20];
    int followerCount;

    int count;
	int exactFollower;

    FILE *filePtr;
    filePtr = fopen("gamer.bin","rb+");
    if (filePtr == NULL)
    {
        printf("Could not open gamer.bin");
        return 0;
    }

    showRecords(filePtr);

    int choice;

    printf("\nWhich operation do you choose?\n");
    printf("1 : Update Follower Count\n");
    printf("2 : Add Gamer\n");
    printf("3 : Delete Gamer\n");
    printf("4 : View Genre Info with Follower\n");
    printf("> ");
    scanf("%d",&choice);

    switch (choice)
    {
    case 1:
        printf("\nGamer id: ");
        scanf("%d",&id);
        printf("Multiplication value for follower count: ");
        scanf("%d",&multiplyFollower);
        status = modifyFollowerCount(filePtr, id, multiplyFollower);
        if (status == 1)
            showRecords(filePtr);
        else
            printf("No gamer with id %d\n", id);
        break;
    case 2:
        printf("\nGamer id: ");
        scanf("%d",&id);
        printf("Name: ");
        scanf("%s",name);
		printf("Surname: ");
        scanf("%s",surname);
        printf("Genre: ");
        scanf("%s",genre);
        printf("Follower Count: ");
        scanf("%d",&followerCount);
        status = insertGamer(filePtr, id, name, surname, genre, followerCount);
        if (status == 1)
            showRecords(filePtr);
        else
            printf("There is already a gamer with id %d\n", id);
        break;
    case 3:
        printf("\nGamer id: ");
        scanf("%d",&id);
        status = removeGamer(filePtr, id);
        if (status == 1)
            showRecords(filePtr);
        else
            printf("No gamer with id %d\n", id);
        break;
    case 4:
        printf("\nGenre: ");
        scanf("%s",genre);
		printf("\nExact follower count: \n");
        scanf("%d",&exactFollower);
        count = viewGenreFollows(filePtr, genre, exactFollower);
        if (count == 0)
            printf("No gamer in genre %s with follower count == %d\n", genre, exactFollower);
        else
            printf("There are %d gamers in genre %s with follower count == %d\n", count, genre, exactFollower);
        break;
    }

    fclose(filePtr);
    return 0;
}

void showRecords(FILE *filePtr)
{
    fseek(filePtr, 0, SEEK_SET);

    printf("\n%-3s %-20s %-20s %-20s %s\n",
                   "ID",
                   "Name",
				   "Surname",
                   "Genre",
                   "Follower Count");

    while (!feof(filePtr))
    {
        gamer g;
        int result = fread(&g, sizeof(gamer), 1, filePtr);
        if (result != 0 && g.id != 0)
        {
            printf("%-3d %-20s %-20s %-20s %d\n",
                   g.id,
                   g.name,
				   g.surname,
                   g.genre,
                   g.followerCount);
        }
    }
}

int modifyFollowerCount(FILE *filePtr, unsigned int id, int multiplyFollower) {
    gamer g;
    long pos;

    pos = (id - 1) * sizeof(gamer);

    fseek(filePtr, pos, SEEK_SET);

    fread(&g, sizeof(gamer), 1, filePtr);

    if (g.id != 0) {

        g.followerCount *= multiplyFollower;

        fseek(filePtr, pos, SEEK_SET);

        fwrite(&g, sizeof(gamer), 1, filePtr);

        return 1; 
    }
        return 0;
}

int insertGamer(FILE *filePtr, unsigned int id, char name[], char surname[], char genre[], int followerCount) {
    gamer g;
    long pos;

    pos = (id - 1) * sizeof(gamer);

    fseek(filePtr, pos, SEEK_SET);

    fread(&g, sizeof(gamer), 1, filePtr);

    if (g.id != 0) {
        return 0; 
    }

    g.id = id;
    strcpy(g.name, name);
    strcpy(g.surname, surname);
    strcpy(g.genre, genre);
    g.followerCount = followerCount;

    fseek(filePtr, pos, SEEK_SET);

    fwrite(&g, sizeof(gamer), 1, filePtr);

    return 1; 
}
    


int removeGamer(FILE *filePtr, unsigned int id) {
    gamer g;
    long pos;

    pos = (id - 1) * sizeof(gamer);

    fseek(filePtr, pos, SEEK_SET);

    fread(&g, sizeof(gamer), 1, filePtr);

    if (g.id == 0) {
        return 0; 
    }

    g.id = 0;
    strcpy(g.name, "");
    strcpy(g.surname, "");
    strcpy(g.genre, "");
    g.followerCount = 0;

    fseek(filePtr, pos, SEEK_SET);
    fwrite(&g, sizeof(gamer), 1, filePtr);
    return 1; 
}
int viewGenreFollows(FILE *filePtr, char genre[], int exactFollower) {
    gamer g;
    int count = 0;
        printf("\n%-3s %-20s %-20s %-20s %s\n",
                   "ID",
                   "Name",
				   "Surname",
                   "Genre",
                   "Follower Count");
    while(!feof(filePtr)){
        gamer a;
        int result = fread(&a, sizeof(gamer), 1, filePtr);
        if (result != 0 && a.id != 0){
            if(g.followerCount >= exactFollower && strcasecmp(a.genre,genre)==0){
                     printf("\n%-3s %-20s %-20s %-20s %s\n",
                   "ID",
                   "Name",
				   "Surname",
                   "Genre",
                   "Follower Count");
                count++;

            }
        }

     }
     return count;
}
