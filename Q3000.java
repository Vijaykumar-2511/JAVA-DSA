public class Q3000 {
public static int maxarea(int matrix[][]){
    int maxdiagonal=0;
    int maxarea=0;
    for(int i=0;i<matrix.length;i++){
        for(int j=0;j<matrix[0].length;j++){
int area=0;
int a = matrix[i][j];
int b = matrix[i][j+1];

int diagonal = (int)Math.sqrt((a * a) + (b * b));


if(maxdiagonal<diagonal){
     maxarea=a*b;
}
break;
        }
    }
    return maxarea;

}
    public static void main(String[] args) {
        int[][] matrix={{9,3},{8,6}};
        int maxarea=maxarea(matrix);
        System.err.println(maxarea);
        
    }
}