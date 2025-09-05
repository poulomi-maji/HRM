package DataProvider;

public class MultiArray {

	public static void main(String[] args) 
	{
		int[][] no=new int[4][2];
		no[0][0]=01;
		no[0][1]=11;
		no[1][0]=02;
		no[1][1]=22;
		no[2][0]=03;
		no[2][1]=33;
		no[3][0]=04;
		no[3][1]=44;
		
		for(int r=0; r<=3; r++)
		{
			for(int c=0; c<=1; c++)
			{
				System.out.print(no[r][c]+" ");
			}
			System.out.println(" ");
		}
	}
}
