package utility;

import com.github.javafaker.Faker;

public class RandomDataUtility  {
Faker fake = new Faker();
public String randomusername() {
	return fake.name().username();

}
public String randompassword() {
	return fake.internet().password();

}
public String randomfullname() {
	return fake.name().fullName();
	
}
public String randomemail() {
	return fake.internet().emailAddress();
	
}
public String randomphone() {
	return fake.phoneNumber().cellPhone();
    
}
	


}

