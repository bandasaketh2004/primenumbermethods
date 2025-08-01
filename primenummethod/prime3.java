class prime3{
public static void main(String[] args){
  int n=13;
  boolean isprime=true;
  for(int i=2;i<n;i++){
     if(n%i==0){
        isprime=false;
}
} 
if(isprime){
System.out.println("Prime");
}
else{
System.out.println(" not a Prime");
}
}
}