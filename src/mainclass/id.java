package mainclass;

import java.util.Random;

public class id {

	private Long no;
	
	private String birth_place;
	
	private String id;

	public Long getNo() {
		return no;
	}

	public void setNo(Long no) {
		this.no = no;
	}

	public String getBirth_place() {
		return birth_place;
	}

	public void setBirth_place(String birth_place) {
		this.birth_place = birth_place;
	}

	public String getId() {
		return id;
	}

	boolean control = true;
	public void setId(String id) {
		if (id.length() == 11)
		{
			for (int i = 0; i < id.length(); i++)
			{
				char character = id.charAt(i);
				if (Character.isDigit(character))
				{
					control = true;
				}
				else 
				{ 
					control = false;
					break;
				}
			}
			if(control)
			{
				this.id = id;
				
				// Random class creates random numbers
				Random random = new Random();
				// create between 0-100
				int enter_no = random.nextInt(100);
				
				System.out.println("enter no is: " + enter_no);
			}
			else 
			{
				System.out.println("The id's digits has to be int not char!");
			}
		}
		else
		{
			write_the_result("The id should be 11 digits!");
		}
	}
	public void write_the_result(String result)
	{
		System.out.println(result);
	}
	
	
}
