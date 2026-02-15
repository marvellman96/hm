
import java.lang.*;

public class reg {
   
    private String name;
    private String email;
    private String password;
    private String type;
    private String used;

    public reg(String name, String email, String password/* , String type, String used*/) {
        this.name = name;
        this.email = email;
        this.password = password;
        //this.type = type;
        //this.used= used;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

   /*  public String getType() {
        return type;
    }
    public String getUsed() {
        return used;
    }
        */
}
    

