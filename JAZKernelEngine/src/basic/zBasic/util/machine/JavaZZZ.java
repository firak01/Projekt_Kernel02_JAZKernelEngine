package basic.zBasic.util.machine;

import java.io.File;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.IConstantZZZ;
import basic.zBasic.util.system.Syso;
import custom.zKernel.Log;

public class JavaZZZ implements IConstantZZZ, IJavaZZZ{
	
	private JavaZZZ(){
		//zum 'Verstecken" des Konstruktors
	}//only static Methods
  
	
	public static String[] getJavaLibraryPaths() throws ExceptionZZZ {
		
		 String sLibraryPath = System.getProperty("java.library.path");
		 String[] saReturn = sLibraryPath.split(File.pathSeparator);
		 return saReturn;		 
	}
	
	public static void debugJavaLibraryPaths() throws ExceptionZZZ {
			String[]saPath = JavaZZZ.getJavaLibraryPaths();
			
			String sLog = "JavaZZZ - Registrierte Library-Pfade:";
			Log.writeDebug(sLog);
			 for (String sPath : saPath) {
		         Log.writeDebug("   " + sPath);
		    }
						
//		    System.out.println(sLog);
//		    for (String sPath : saPath) {
//		         System.out.println("   " + sPath);
//		    }
	}
}
