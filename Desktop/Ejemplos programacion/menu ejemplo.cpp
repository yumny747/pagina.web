#include <iostream>
using namespace std;

int main()
{
   

    int a,b;
     
    cout<<"1: iniciar\n";
    cout<<"2: repetir\n";
    cout<<"3: Finalizar\n";
    cin>> a;
    
    switch (a)
    {
        case 1:
        cout<<"Estas apunto de iniciar el duelo\n";
        cin>>a;
        
        case 2:
        cout<<"Repetir duelo";
        cin>>a;
        
        case 3:
        cout<<" Finalizar el duelo";
        while (a!=3)
        system ("pause");
       
        
    }
}