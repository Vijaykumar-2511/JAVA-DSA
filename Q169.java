import java.util.*;
public class Q169 {
    public static int majorityelement(int nums[] ){
if(nums.length==1){
    return nums[0];
}
Arrays.sort(nums);
int n=1;
for(int i=1;i<nums.length;i++){
    if(nums[i]==nums[i-1]){
        n++;
    }
    else{
        n=1;
    }
    if(n>=nums.length/2){
        return nums[i];
    }
}
return -1;

    }
public static void main(String[] args) {
    int nums[]={2,2,1,1,1,2,2,2};
    int majorityelement=majorityelement(nums);
    System.err.println(majorityelement);
}
    
}