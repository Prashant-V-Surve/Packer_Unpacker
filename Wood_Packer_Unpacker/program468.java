//////////////////////////////////////////////////////////////////////////////
//     
//  File name :     program468.java
//  Descreption :   Project Packer_Unpacker.
//                  Packing all data in one file.
//  Author :        Prashant V. Surve
//  Date :          21/07/2025
//
/////////////////////////////////////////////////////////////////////////////

import WoodPackerUnpacker.WoodPacker;

import java.util.*;
import java.io.*;

class program468
{
    public static void main(String A[])
    {
        try
        {
            Scanner sobj = new Scanner(System.in);

            System.out.println("Enter the name of Directory that you want to pack : ");
            String DirName = sobj.nextLine();

            System.out.println("Enter the name of file that you want to create for packing : ");
            String PackName = sobj.nextLine();

            WoodPacker wobj = new WoodPacker(PackName, DirName);

            wobj.PackingActivity();
        }
        catch(Exception eobj)
        {}
    } // End of main
} // End of program468 class