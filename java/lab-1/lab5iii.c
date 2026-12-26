// *   *   *   *   *
//   #   #   #   #
//     *   *   *
//       #   #
//         *
#include <stdio.h>

int main() {
    int i, j;
    int rows = 5;

    for (i = 1; i <= rows; i++) {
        for (j = 1; j <= 9; j++) { 
            if (i == 1 && (j == 1 || j == 3 || j == 5 || j == 7 || j == 9)) {
                printf("*");
            } else if (i == 2 && (j == 2 || j == 4 || j == 6 || j == 8)) {
                printf("#");
            } else if (i == 3 && (j == 3 || j == 5 || j == 7)) {
                printf("*");
            } else if (i == 4 && (j == 4 || j == 6)) {
                printf("#");
            } else if (i == 5 && j == 5) {
                printf("*");
            } else {
                printf(" "); 
                   }
        }
        printf("\n"); 
    }

    return 0;
}