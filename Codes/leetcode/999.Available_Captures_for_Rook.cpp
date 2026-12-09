
class Solution {
public:
    int numRookCaptures(vector<vector<char>>& board) {
        int count = 0;
        int row_pos;
        int col_pos;

        // Find the Rook position
        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                if(board[i][j] == 'R'){
                    row_pos = i;
                    col_pos = j;
                }
            }
        }

        // UP
        int row_check = row_pos - 1;
        while(row_check >= 0){
            if(board[row_check][col_pos] == 'B'){
                break;
            }
            else if(board[row_check][col_pos] == 'p'){
                count++;
                break;
            }
            row_check--;
        }

        // DOWN
        int bottom_check = row_pos + 1;
        while(bottom_check < 8){
            if(board[bottom_check][col_pos] == 'B'){
                break;
            }
            else if(board[bottom_check][col_pos] == 'p'){
                count++;
                break;
            }
            bottom_check++;
        }

        // LEFT
        int left_check = col_pos - 1;
        while(left_check >= 0){
            if(board[row_pos][left_check] == 'B'){
                break;
            }
            else if(board[row_pos][left_check] == 'p'){
                count++;
                break;
            }
            left_check--;
        }

        // RIGHT
        int right_check = col_pos + 1;
        while(right_check < 8){
            if(board[row_pos][right_check] == 'B'){
                break;
            }
            else if(board[row_pos][right_check] == 'p'){
                count++;
                break;
            }
            right_check++;
        }

        return count;
    }
};
