package sit707_week2;

/**
 * Hello world!
 * @author Aneeta Boni
 */
public class Main 
{
    public static void main( String[] args )
    {
        SeleniumOperations.officeworks_registration_page("https://www.officeworks.com.au/app/identity/create-account");
        SeleniumOperations.alternate_registration_page("https://demoqa.com/automation-practice-form");

    }
    
}
