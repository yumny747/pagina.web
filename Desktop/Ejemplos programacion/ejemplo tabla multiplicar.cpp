#include <iostream>
using namespace std;
 
 
 int main()
 {
     int a,b, res;
  cout<<"Ingresa un numero: ";
  cin >> a;
  cout<<"\n";
  
  for (b=1; b<=10; b++)
  {
      res =a*b;
      cout<<a <<"x" <<b<<"=" <<res<<"\n";
      
  }
  system("pause");
  return 0;
}
 
 