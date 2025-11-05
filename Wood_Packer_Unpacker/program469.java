//////////////////////////////////////////////////////////////////////////////
//     
//  File name :     program469.java
//  Descreption :   Project Packer_Unpacker.
//                  Unpacking activity file.
//  Author :        Prashant V. Surve
//  Date :          21/07/2025
//
/////////////////////////////////////////////////////////////////////////////

import java.util.*;
import java.io.*;

class program469
{
    public static void main(String A[])
    {
        try
        {
            Scanner sobj = new Scanner(System.in);

            System.out.println("Enter the name of file which contains packed data : ");
            String PackName = sobj.nextLine();

            File fobj = new File(PackName);

            if(!fobj.exists())
            {
                System.out.println("Unable to access Packed file");
                return;
            }

            System.out.println("Packed file gets succesfully opened");
            
            FileInputStream fiobj = new FileInputStream(fobj);

        }
        catch(Exception eobj)
        {}
    } // End of main
} // End of program469 class