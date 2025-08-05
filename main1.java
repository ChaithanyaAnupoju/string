class main1{
public static void main(String[] args){
String hello = new String("chaithu");
String rev="";
 for(int i=0;i<hello.length();i++){
 rev=hello.charAt(i)+rev;
}
System.out.println(rev);
}
}