public class search {
public static boolean search(int matrix[][], int key){
    int row =0;
    int clm=matrix[0].length-1;
while(row<matrix.length && clm>=0){
    if(matrix[row][clm]==key){
System.out.println(row+","+clm);
return true;
    }
     else if(matrix[row][clm]>key) {
        clm--;
    } else {
        row++;
    }


}
return false;
}
    public static void main(String[] args) {
            int[][] matrix = {
    {1,2,3,4,5},
    {6,7,8,9,10},
    {11,12,13,14,15},
    {16,17,18,19,20},
    {21,22,23,24,25}
};
int key=15;
boolean search=search(matrix, key);
System.err.println(search);
    }
}