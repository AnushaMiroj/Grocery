package utility;

import com.github.javafaker.Faker;

public class RandomDataUtility {

	Faker faker=new Faker();  // return type is string
	public String getRandomUserName()
	{
	return faker.name().username();   //user name methods are in the 'name' method. To get random username use this method
	}
	
	public String getRandomPassword()
	{
	return faker.internet().password();     //passwords are in the 'internet' method. To get random passwords use this method
	}
	
	//for getting full name
	
	public String getRandomFullName()
	{
		return faker.name().fullName();
	}
	
	// for getting email
	 
	public String getRandomEmail()
	{
		return faker.internet().emailAddress();
	}
	
}
