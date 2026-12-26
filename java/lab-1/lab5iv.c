//         d
//       d   a
//     d   a   r 
//   d   a   r   s
// d   a   r   s   h
#include <stdio.h>
#include <string.h>

int main() {
    char word[] = "darsh";
    int length = strlen(word);

    for (int i = 0; i < length; i++) {
        for (int j = 0; j <= i; j++) {
            printf("%c ", word[j]);
        }
        printf("\n");
    }

    return 0;
}