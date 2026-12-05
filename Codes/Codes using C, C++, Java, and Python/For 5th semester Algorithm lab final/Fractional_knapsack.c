#include <stdio.h>
int main() {
int n = 7;
int profits[] = {12, 5, 16, 7, 9, 11, 6};
int weights[] = {3, 1, 4, 2, 9, 4, 3};
int capacity = 15;

float ratio[7];
float totalProfit = 0;

// Calculate profit/weight ratio
for(int i = 0; i < n; i++) {
    ratio[i] = (float)profits[i] / weights[i];
}

// Sort ratio in descending order
for(int i = 0; i < n; i++) {
    for(int j = i + 1; j < n; j++) {

        if(ratio[i] < ratio[j]) {

            float temp = ratio[i];
            ratio[i] = ratio[j];
            ratio[j] = temp;

            int t = weights[i];
            weights[i] = weights[j];
            weights[j] = t;

            t = profits[i];
            profits[i] = profits[j];
            profits[j] = t;
        }
    }
}

// Select items greedily
for(int i = 0; i < n; i++) {

    if(weights[i] <= capacity) {

        totalProfit += profits[i];
        capacity -= weights[i];

 }
    else {

        totalProfit += ratio[i] * capacity;
        capacity = 0;
        break;
    }
}

printf("Total Profit: %.2f\n", totalProfit);

return 0;
}

