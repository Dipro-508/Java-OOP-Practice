interface Transaction{
void transfer(double amount);
}
abstract class Account{
private String n;
private double b;
Account(String n,double b){
this.n=n;
this.b=b;
}
Account(String n){
this(n,0);
}
public String getName(){
return n;
}
public double getBalance(){
return b;
}
public void deposit(double amount){
b+=amount;
}
public abstract void displayInfo();
protected void deduct(double amount){
b-=amount;
}
}
class Savings extends Account implements Transaction{
private double r;
Savings(String n,double b,double r){
super(n,b);
this.r=r;
}
Savings(String n){
this(n,0,5.0);
}
@Override
public void transfer(double amount){
if(amount>0&&amount<=getBalance()){
deduct(amount);
System.out.println("Transfer Successful: "+amount);
}
}
@Override
public void displayInfo(){
System.out.println("Name: "+getName());
System.out.println("Balance: "+getBalance());
System.out.println("Interest Rate: "+r+"%");
}
}
public class Main{
public static void main(String[] args){
Savings s=new Savings("Dipro",10000,5.0);
s.deposit(2000);
s.transfer(3000);
Account a=s;
a.displayInfo();
}
}