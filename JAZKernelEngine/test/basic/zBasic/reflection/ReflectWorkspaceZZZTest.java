package basic.zBasic.reflection;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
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
		
	
	public void testComputePackageDepth() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
			int iValue = ReflectWorkspaceZZZ.computePackageDepth(this);			
			int iValueExpected = 3; //s. package oben: basic.zBasic.reflection;
			assertEquals(iValueExpected, iValue);
						
			System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputePackageDepth()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
		
	}
	
	public void testComputeWorkspaceDepth() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    //REPO:    C:\1fgl\repo\EclipseOxygen\
		    //PROJEKT: Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
			int iValue = ReflectWorkspaceZZZ.computeWorkspaceDepth(objConfigTest, this);			
			int iValueExpected = 6; //s. package oben: basic.zBasic.reflection + 2 für Projektpfad + 1 für den Ordner "test"
			assertEquals(iValueExpected, iValue);
						
			System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputePackageDepth()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
		
	}
	
	public void testComputeProjectPath(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
			String sValue = ReflectWorkspaceZZZ.computeProjectPath(objConfigTest);
			System.out.println("sValue='" + sValue + "'");
			assertNotNull(sValue);
						
			String sValueExpected = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
			assertEquals(sValueExpected, sValue);
						
			System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeProjectPath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeProjectPathTotal() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeProjectPathTotal(objConfigTest);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
  		    	
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
		    assertEquals(sValueExpected, sValue);
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeProjectPathTotal()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	
	}
	
	
	//###############################################
	
	public void testComputeRepoFilePath() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeRepoFilePath(objConfigTest, this, IReflectWorkspaceZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    assertEquals(sValueExpected, sValue);
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeRepoFilePath()");		    		    			
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeRepoProjectName() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeRepoProjectName(objConfigTest);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sValueExpected = "Projekt_Kernel02_JAZKernelEngine";
		    assertEquals(sValueExpected, sValue);
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeProjectName()");		    		    			
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	//##############################################
	public void testComputeWorkspaceProjectPathRunning(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPathRunning();
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
		    assertEquals(sValueExpected, sValue);
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPathRunning()");		    		    		    			
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeWorkspaceProjectPath() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objConfigTest);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfigTest);
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath;
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeWorkspaceProjectPath_object() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objConfigTest, this);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfigTest);
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath;
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	public void computeWorkspaceFilePath_object() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objConfigTest, this, IReflectWorkspaceZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfigTest);		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + "\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void computeWorkspacePath_object() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspacePath(objConfigTest, this, IReflectWorkspaceZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfigTest);		    		    
		    String sValueExpected = sProjectPath + "\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    assertEquals(sValueExpected, sValue); 	
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspacePath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	
}//END Class
