
#include<stdio.h>

int main(){

    int weight[] = {2,3,4,5,6};
    int profit[] = {5,8,10,12,15};

    int n = 5, capacity = 10;

    int dp[6][11] = {0};

    for(int i=1; i<=n; i++){
        for(int j=1; j<=capacity; j++){

            dp[i][j] = dp[i-1][j];

            if(weight[i-1] <= j){

                int p = profit[i-1] + dp[i-1][j-weight[i-1]];

                if(dp[i][j] < p){
                    dp[i][j] = p;
                }
            }
        }
    }

    printf("Maximum Usefulness: %d\n", dp[n][capacity]);

    return 0;
}
