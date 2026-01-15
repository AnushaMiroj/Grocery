package constants;

public class Constant {
public static final String CONFIGFILE=System.getProperty("user.dir")+"\\src\\main\\resources\\config.property";
public static final String TESTDATA =System.getProperty("user.dir")+"\\src\\test\\resources\\loginexceldata.xlsx\\";
//assertion error messages
public static final String VALIDCREDENTIALERROR ="user is unable to login with valid credentials";
public static final String INVALIDCREDNTIALERROR="user is able to login with invalid credentials";
public static final String LOGOUTERROR="user is unable to logout";
public static final String NEWADMINUSERCREATIONERROR="unable to create new adminuser";
public static final String NEWADMINUSERSEARCHERROR="unable to search newly added user";
public static final String RESETERROR="unable to reset";
public static final String NEWSCREATIONERROR="Unable to create news";
public static final String NEWSSEARCHERROR="unable to search news";

//fullpath:  "C:\Users\hp\eclipse-workspace\groceryapplication\src\main\resources\config.property" *\
//System.getProperty("user.dir") : will give remaining path
}



