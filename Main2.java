class InvalidAgeException extends Exception{
InvalidAgeException(String msg){
super(msg);
}
}
public class Main2{
static void checkAge(int age) throws InvalidAgeException{
if(age<18){
throw new InvalidAgeException("Age must be 18 or above");
}
System.out.println("Eligible");
}
static void divide(int a,int b){
System.out.println(a/b);
}
static void test() throws Exception{
throw new Exception("Exception Propagated");
}
public static void main(String[] args){
try{
divide(10,0);
}
catch(ArithmeticException | NullPointerException e){
System.out.println("Built-in Exception: "+e);
}
finally{
System.out.println("Finally Block Executed");
}
try{
checkAge(15);
}
catch(InvalidAgeException e){
System.out.println("Custom Exception: "+e.getMessage());
}
try{
test();
}
catch(Exception e){
System.out.println("Propagation: "+e.getMessage());
}
}
}