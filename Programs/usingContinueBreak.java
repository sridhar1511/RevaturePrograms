package Com.Rev.Programs;

public class usingContinueBreak {

	public static void main(String[] args) {
		int i=1;
		while(i<10)
		{
			if(i==3)
			{
				i++;
				continue;
			}
			if(i==7)
			{
				break;
			}
			System.out.println(i);
			i++;
		}

	}

}
