class revnumofprimenum{
public static void main(String[] args){
   int n=51437;
   int count=0;
 for(int i=n;i>0;){
    int rem=i%10;
    boolean isprime=true;
    for(int j=2;j<rem;j++){
          if(rem%j==0){
             isprime=false;
}

}
if(rem <=1){
isprime=false;
}
if(isprime){
   count=count*10+rem;
}
i=i/10;
}
System.out.println(count);
}
}