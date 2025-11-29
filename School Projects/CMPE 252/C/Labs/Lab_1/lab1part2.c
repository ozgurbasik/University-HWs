#include <stdio.h>
#include <math.h>

void isInCircle(double *centerX, double *centerY) {
    double x, y, radius;
    scanf("%lf %lf %lf", centerX, centerY, &radius);
    double point1X, point1Y, point2X, point2Y, point3X, point3Y;
    scanf("%lf %lf %lf %lf %lf %lf", &point1X, &point1Y, &point2X, &point2Y, &point3X, &point3Y);

    double centerPointsX = (point1X + point2X + point3X) / 3.0;
    double centerPointsY = (point1Y + point2Y + point3Y) / 3.0;

    double distance = ((centerPointsX - *centerX) * (centerPointsX - *centerX)) + ((centerPointsY - *centerY) * (centerPointsY - *centerY));


    if (distance < (radius * radius)) {
        printf("The center of the points is inside the circle.\n");
        *centerX = centerPointsX;
        *centerY = centerPointsY;
    } else if (distance == (radius * radius)) {
        printf("The center of the points is on the circle.\n");
        *centerX = centerPointsX;
        *centerY = centerPointsY;
    } else {
        printf("The center of the points is outside the circle.\n");
        *centerX = centerPointsX;
        *centerY = centerPointsY;
    }
}
int main()
{
    int result;
    double centerX, centerY;

    isInCircle(centerX, centerY);

    if (result == 1)
        printf("center of points is inside circle, centerX: %.1f , centerY: %.1f",centerX,centerY );
    else if (result == 0)
        printf("center of points is on circle, centerX: %.1f , centerY: %.1f",centerX,centerY );
    else
        printf("center of points is outside circle, centerX: %.1f , centerY: %.1f",centerX,centerY);
    return 0;
}
