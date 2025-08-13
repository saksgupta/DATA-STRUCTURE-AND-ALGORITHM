import java.util.*;
class pattern
{

    
    public static void main (String args[])
    // {
// *****
// *****
// *****
// *****
// *****
    //     int rows = 5; 
    //     int columns = 5;
    //     for(int i = 1; i<= rows; i++)// outer loop for rows
    //     {
    //         for(int j= 1; j<= columns;j++)//inner loop for column
    //         {
    //             System.out.print("*");
                
    //         }
    //         System.out.println( );
    //     }
    // }
    
// *
// **
// ***
// ****
// *****
// {
//     int rows = 5; 
//         int columns = 5;
//         for(int i = 1; i<= rows; i++)// outer loop for rows
//         {
//             for(int j= 1; j<= i ;j++)//inner loop which run i times
//             {
//                 System.out.print("*");
                
//             }
//             System.out.println( );
//         }
//     }

// 1
// 12
// 123
// 1234
// 12345
// {
//     // int rows = 5; 
      
//     //     for(int i = 1; i<= rows; i++)// outer loop for rows
//     //     {
//     //         for(int j= 1; j<= i ;j++)//inner loop which run i times
//     //         {
//     //             System.out.print(j);
                
//     //         }
//     //         System.out.println( );
//     //     }
//     // }
// }

// 
// *****
// **** 
// ***  
// **
// *
// {
   
//         for(int i = 5 ; i>=1; i--)// outer loop for rows
//         {
//             for(int j= 1; j<= i ;j++)//inner loop which run i times
//             {
//                 System.out.print("*");
                
//             }
//             System.out.println( );
//         }
// }
//     *
//    ***
//   *****
//  *******
// *********
// {
//     int n= 5;
//    for(int i =0; i<n;i++)
//    {
//     for(int j=0; j<n-i-1;j++)
//     {
//         System.out.print(" ");
//     }
//     for(int j=0; j<2*i+1; j++)
//     {
//         System.out.print("*");
//     }
//     for(int j=0; j<n-i-1;j++)
//     {
//         System.out.print(" ");
//     }
//      System.out.println();
//    }
// }
// *********
//  ******* 
//   *****  
//    ***   
//     *   
// {
//    int n= 5;
//    for(int i = n-1 ;i >= 0 ; i--)
//    {
//     for(int j=0; j< (n-i-1);j++)
//     {
//         System.out.print(" ");
//     }
//     for(int j=0; j< (2*i+1); j++)
//     {
//         System.out.print("*");
//     }
//     for(int j=0; j< (n-i-1);j++)
//     {
//         System.out.print(" ");
//     }
//      System.out.println();
//    }
// }
//     *    
//    ***
//   *****
//  *******
// *********
//  *******
//   *****
//    ***
//     *
// {
//      int n= 5;
//    for(int i =0; i<n;i++)
//    {
//     for(int j=0; j<n-i-1;j++)
//     {
//         System.out.print(" ");
//     }
//     for(int j=0; j<2*i+1; j++)
//     {
//         System.out.print("*");
//     }
//     for(int j=0; j<n-i-1;j++)
//     {
//         System.out.print(" ");
//     }
//      System.out.println();
// }
//     for(int i=n-2; i>=0 ; i--)
// {
//     for(int j=0; j<n-i-1;j++)
//     {
//         System.out.print(" ");
//     }
//     for(int j=0; j<2*i+1; j++)
//     {
//         System.out.print("*");
//     }
//     for(int j=0; j<n-i-1;j++)
//     {
//         System.out.print(" ");
//     }
//      System.out.println();
// }
// }

//  *
//  * *
//  * * *
//  * * * *
//  * * * * *
//  * * * *
//  * * *
//  * *
//  *
// {
// int n =5;
// for(int i = 1; i<= (2*n-1); i++)//outer loop
// {   
//     int stars=i;
//     if(i > n){ 
//         stars= 2*n-i;
//     }
//     for(int j=1; j<=stars; j++){ //inner loop
//         System.out.print(" *");
//     }
//     System.out.println();
// }
// }
// 1
// 01
// 101
// 0101
// 10101
// {
//     int n=5;
//     for(int i=0;i<n;i++){
//         for(int j=0;j<=i;j++)
//         {
//             if((i+j) % 2 ==0 ){ // if sum of row and column is even print 1 else 0
//                 System.out.print("1");
//             }else{
//                 System.out.print("0");
//             }
//         }
//         System.out.println();
//     }
// }
// 1       1
// 12     21
// 123   321
// 1234 4321
{
int n= 4;
int space=(2*n-1);
   for(int i = 1; i<=n;i++)//outer loop
   {
    for(int j=1; j<=i;j++)//for numbers
    {
        System.out.print( j);
    }
    for(int j=1; j<=space; j++)//for space
    {
        System.out.print(" ");
    }
    for(int j=i; j >=1 ;j--)//for numbers
    {
        System.out.print( j);
    }
     System.out.println();
     space -= 2;
   }
 }
}











