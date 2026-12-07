import java.util.Scanner;

class program345

{
    public static int Summation(int Arr[])
    {
        int iCnt = 0, iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }
        return iSum;
    }

    public static void main(String A[])
    {

        int iCnt = 0;
        int iSize = 0;
        int iRet = 0;

        int ptr[] = null;
        Scanner scanner = null;

        scanner = new Scanner(System.in);


        System.out.println("Enter the number of Elements :");

        iSize = scanner.nextInt();
        //ptr = (int*)malloc(sizeof(int) *iSize); ->C
        //ptr = new int[iSize]; -> C++

        //Step1: Allocate the Memory
        ptr = new int [iSize]; //->Java

        //Step2: Use the memory

        System.out.println("Enter the Elements :");

        for(iCnt = 0; iCnt < ptr.length; iCnt ++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        System.out.println("Elements of the Array :");

        for(iCnt = 0; iCnt < ptr.length; iCnt ++)
        {
            System.out.println(ptr[iCnt]);
        }

        iRet = Summation(ptr);
        System.out.println("Additio is :"+iRet);

        //Step3: Dealloacate the memory
        scanner = null;
        ptr = null;
        
        System.gc();
    }
}