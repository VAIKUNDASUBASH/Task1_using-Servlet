package ServletTask;

public class UserDetails {
    private String username;
    private int userid;
    private String email;
    private String password;
    private long mobileno;
    public UserDetails(String username, int userid, String email, String password, long mobileno) {
        this.username = username;
        this.userid = userid;
        this.email = email;
        this.password = password;
        this.mobileno = mobileno;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public long getMobileno() {
        return mobileno;
    }

    public void setMobileno(long mobileno) {
        this.mobileno = mobileno;
    }
    @Override
    public String toString() {
        return "UserChecker{" +
                "username='" + username + '\'' +
                ", userid=" + userid +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", mobileno=" + mobileno +
                '}';
    }
}
