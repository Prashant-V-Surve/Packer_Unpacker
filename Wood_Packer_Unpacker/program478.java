//////////////////////////////////////////////////////////////////////////////
//     
//  File name :     program478.java
//  Descreption :   Project Packer_Unpacker.
//                  Unpacking activity file.
//  Author :        Prashant V. Surve
//  Date :          21/07/2025
//
/////////////////////////////////////////////////////////////////////////////

import WoodPackerUnpacker.WoodUnpacker;

import java.util.*;
import java.io.*;


class program478
{
    public static void main(String A[])
    {
        try
        {
            Scanner sobj = new Scanner(System.in);

            System.out.println("Enter the name of file which contains packed data : ");
            String PackName = sobj.nextLine();

            WoodUnpacker mobj = new WoodUnpacker(PackName);

            mobj.UnpackingActivity();
        }
        catch(Exception eobj)
        {}
    } // End of main
} // End of program478 class