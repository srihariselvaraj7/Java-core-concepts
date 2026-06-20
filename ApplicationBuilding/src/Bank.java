import java.util.*;

public class Bank {
    private int cusId;
    private long accNum;
    private String Name;
    private double balance;
    private static String encryptedPassword;

    private static HashMap<String, String> passwordMap = new HashMap<>();

    Bank(int cusId,long accNum,String Name,double balance,String password){
        this.cusId=cusId;
        this.accNum=accNum;
        this.Name=Name;
        this.balance=balance;
        this.encryptedPassword=EncryptPassword(password);
        passwordMap.put(password,encryptedPassword);
    }

    static boolean authenticate(String pwd){
        String pwdInput=EncryptPassword(pwd);
        return encryptedPassword.equals(pwdInput);
    }
    static String EncryptPassword(String password){
        StringBuilder encrypted=new StringBuilder();
        for(char c:password.toCharArray()){
            if (c >= 'a' && c <= 'z')
                encrypted.append((char) ((c - 'a' + 1) % 26 + 'a'));
            else if (c >= 'A' && c <= 'Z')
                encrypted.append((char) ((c - 'A' + 1) % 26 + 'A'));
            else if (c >= '0' && c <= '9')
                encrypted.append((char) ((c - '0' + 1) % 10 + '0'));
            else
                encrypted.append(c);
        }
        return encrypted.toString();
    }

    public int getCusId() {
        return cusId;
    }

    public void setCusId(int cusId) {
        this.cusId = cusId;
    }

    public long getAccNum() {
        return accNum;
    }

    public void setAccNum(long accNum) {
        this.accNum = accNum;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }
}
