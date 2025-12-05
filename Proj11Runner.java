

public class Proj11Runner{
    private int count = 0;
    private Object r[][];
    public Proj11Runner(){
        System.out.println("I certify that this program is my own work");
		System.out.println("and is not the work of others. I agree not");
		System.out.println("to share my solution with others.");
		System.out.println("Elijah Cintron\n");
    }
    public Object[][] run(Object[][] arr){
    
        this.r=arr;
        
        for (int i=0; i < r.length; i++){
            for (int k=0; k < r[i].length; k++){
                count++;
                r[i][k]= count;
                
            }

        }
        return r;

    }
    
}