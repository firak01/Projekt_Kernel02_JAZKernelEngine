package basic.zBasic.reflection;

import java.io.File;
import java.io.IOException;
import java.util.jar.JarFile;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.ReflectCodeZZZ;
import basic.zBasic.util.file.FileArrayEasyZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import basic.zBasic.util.file.JarKernelZZZ;
import basic.zBasic.util.file.jar.JarEasyInCurrentJarZZZ;
import basic.zBasic.util.file.jar.JarEasyUtilZZZ;
import basic.zBasic.util.file.jar.JarEasyZZZ;
import basic.zBasic.util.machine.EnvironmentZZZ;
import basic.zKernel.KernelConfigZZZ;
import junit.framework.TestCase;

public class ReflectWorkspaceZZZTest extends TestCase{
	//Siehe KernelConfigZZZTest.java
	private KernelConfigZZZ objConfigTest;
	private final String sApplicationKey = "FGL";
	private final String sSystemNumber = "01";
	private final String sFile = "ZKernelConfigKernel_test.ini";
	private final String sDirectory = ".";

	
	protected void setUp(){
		try {		
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": SETUP ###############################################.";
		    System.out.println(sLog);

			try {
				//objKernel= new KernelZZZ("FGL", "01", "c:\\fglKernel\\KernelTest", "ZKernelConfigKernel_test.ini",null);
				
			/* damit wird logObject null und der test darf nicht weitergehen
				String[] a = {"init"};
				objKernelTest = new KernelZZZ("FGL", "01", "", "ZKernelConfigKernel_test.ini",a);		
				*/
				String[] saArg ={"-k",sApplicationKey,"-s", sSystemNumber ,"-d",sDirectory, "-f", sFile};
				objConfigTest = new KernelConfigZZZ(saArg);
				
				
			} catch (ExceptionZZZ e) {
				fail("Method throws an exception." + e.getMessageLast());
			}		
		    
		} catch (ExceptionZZZ ez) {
			ez.printStackTrace();
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
			
	}//END setUp
	protected void tearDown() {
		try {
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": TEARDOWN ###############################################.";
		    System.out.println(sLog);
		    
			
		} catch (ExceptionZZZ ez) {
			ez.printStackTrace();
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}//END tearDown
		
	public void testComputeWorkspacePath(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
			String sValue = ReflectWorkspaceZZZ.computeWorkspacePath(objConfigTest);
			System.out.println("sValue='" + sValue + "'");
			assertNotNull(sValue);
			
			TODOGOON20261128;//weier den Test ausbauen . ziel ClassLoader für Python!!!
			String sValueExpected = "";
			
			
			
			System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspacePath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void computeWorkspaceRunningProjectPath(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceRunningProjectPath();
		    assertNotNull(sValue);
		    
		    		    		    			
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
}//END Class
