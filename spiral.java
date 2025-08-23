public class spiral {
    public static void spiral(int matrix[][]){
int startrow=0;
int endrow=matrix.length-1;
int startclmn=0;
int endclmn=matrix[0].length-1;
while(startrow<=endrow && startclmn<=endclmn){
    //TOP
    for(int i=startclmn;i<=endclmn;i++){
        
        System.out.print(matrix[startrow][i]+" ");
    }
    //RIGHT
    for(int j=startrow+1;j<=endrow;j++){
System.out.print(matrix[j][endclmn]+" ");
    }
    //BOTTOM
    if (startrow==endrow){
        break;
    }
    for (int i=endclmn-1;i>=startclmn;i--){

    }
    //LEFT
    for(int j=endrow-1;j>=startrow+1;j--){
        if(startclmn==endclmn){
            break;
        }
        System.out.print(matrix[j][startclmn]+" ");
    }
    startrow++;
    startclmn++;
    endclmn--;
    endrow--;

}

    }
    public static void main(String[] args) {
        int[][] matrix = {
    {1,2,3,4,5},
    {6,7,8,9,10},
    {11,12,13,14,15},
    {16,17,18,19,20},
    {21,22,23,24,25}
};

spiral(matrix);
        
    }
}
