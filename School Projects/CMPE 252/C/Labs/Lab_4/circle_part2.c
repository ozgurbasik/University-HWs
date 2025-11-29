#include <stdio.h>
#include <math.h>
#include <string.h> 
#define MAX_SHAPES 50
#define PI 3.14159265358979323846

typedef struct {
    double x;
    double y;
} point_t;

typedef struct {
    point_t center;
    double radius;
    double perimeter;
    double area;
} circle_t;


/* function prototypes*/
/*********************************************************/
int scanShape(FILE *filep, circle_t *objp){
    char shape[10];
    if (fscanf(filep, "%s", shape) == 0 || strcmp(shape, "circle") == 1)
        return 0;
    
    if (fscanf(filep, "%lf %lf %lf", &(objp->center.x), &(objp->center.y), &(objp->radius)) != 3)
        return 0;
    
    objp->perimeter = PI * objp->radius;
    objp->area = PI * objp->radius  * objp->radius / 4;
    
    return 1;
}
/*********************************************************/
int loadCircles(circle_t shapes[]){
    char filename[100];
    printf("Enter the file name to read: ");
    scanf("%s", filename);
    printf("Opening %s \n" , filename);
    FILE *filep = fopen(filename, "r");
    if (filep == NULL) {
        return 0;
    }
    printf("Loading Complete \n");
    
    int count = 0;
    while (scanShape(filep, &shapes[count])) {
        count++;}

    printf("Closing %s" , filename);
    fclose(filep);
    
    return count;
}
/*********************************************************/
void printShape(const circle_t *objp){
    printf("<%.2lf %.2lf> <%.2lf> <%.2lf> <%.2lf>\n", objp->center.x, objp->center.y, objp->radius / 2, objp->perimeter, objp->area);
}
void shortestDistance(circle_t *objp, point_t p){
    double dx = objp->center.x - p.x;
    double dy = objp->center.y - p.y;
    double shortestDist = fabs(sqrt(dx * dx + dy * dy) - objp->radius / 2);
    printf(" %.2lf\n", shortestDist); 
}
int main()
{
    circle_t shapes[MAX_SHAPES];
    int numOfShapes = loadCircles(shapes);

    printf("\nCircles:\n");
    for (int i = 0; i < numOfShapes; i++) {
        printf("Circle %d: ", i+1);
        printShape(&shapes[i]);
    }

    point_t temp_point;
    printf("\nEnter the point coordinate: ");
    scanf("%lf %1f",&temp_point.x,&temp_point.y);
    printf("Shortest distances are:\n");
    for (int i = 0; i < numOfShapes; i++) {
        printf("Circle %d: ", i+1);
        shortestDistance(&shapes[i],temp_point);
    }

    return 0;
}
