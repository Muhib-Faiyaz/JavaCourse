public class cgpa {
    public static void main(String[] args){
        double[][] marks={
            {4,3.5,3,3.5,4},
            {3,3.5,4,3,3.5},
            {2.5,3,3.5,3,4},
            {4,4,3.5,4,3.5},
            {3,2.5,3,3.5,3}
        };
        int[] credit={3,3,2,4,2};
        for(int i=0;i<marks.length;i++){
            double sum=0;
            int total=0;
            for(int j=0;j<credit.length;j++){
                sum+=marks[i][j]*credit[j];
                total+=credit[j];
            }
            System.out.printf("student %d cgpa: %.2f%n",i+1,sum/total);
        }
    }
}
