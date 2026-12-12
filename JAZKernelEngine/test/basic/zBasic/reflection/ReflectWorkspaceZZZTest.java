package basic.zBasic.reflection;

import alternative.test.DummyTestObjectInOtherProjectZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;
import basic.zBasic.reflection.workspace.IProjectZZZ;
import basic.zBasic.reflection.workspace.ProjectZZZ;
import basic.zBasic.reflection.workspace.ReflectWorkspaceZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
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
	
	public void testComputeRepoProjectPath(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
			String sValue = ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);
			System.out.println("sValue='" + sValue + "'");
			assertNotNull(sValue);
						
			String sValueExpected = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
			assertEquals(sValueExpected, sValue);
						
			System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeRepoProjectPath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeRepoProjectPathTotal() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeRepoProjectPathTotal(objConfigTest);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
  		    	
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
		    assertEquals(sValueExpected, sValue);
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeRepoProjectPathTotal()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	
	}
	
	public void testComputeRepoProjectPathDepth() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
			int iValue = ReflectWorkspaceZZZ.computeRepoProjectPathDepth(objConfigTest);			
			int iValueExpected = 2; //s. z.B. Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine;
			assertEquals(iValueExpected, iValue);
						
			System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeRepoProjectPathDepth()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
		
	}
	
	
	//###############################################
	
	public void testComputeRepoFilePath() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeRepoFilePath(objConfigTest, this, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + "\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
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
	
	
	public void testComputeRepoProjectPathTotalRunning(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeRepoProjectPathTotalRunning();
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
		    assertEquals(sValueExpected, sValue);
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeRepoProjectPathTotalRunning()");		    		    		    			
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	//###############################################################
	//###############################################################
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
	
	
	//###############################################################
	public void testComputeWorkspaceFilePath_object(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objConfigTest, this, SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sFilePath = "src\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);		      
		    String sValueExpected = sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sFilePath;
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_object()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeWorkspaceFilePathTotal_object(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objConfigTest, this, SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sFilePath = "src\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();	    
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sFilePath;
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_object()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	//###############################################################
	public void testComputeWorkspaceProjectPathRunning(){
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPathRunning();
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sValueExpected = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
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
		     		    
		    String sValueExpected = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPath()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeWorkspaceProjectPathTotal() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPathTotal(objConfigTest);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sProjectPath = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";//ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath;
 
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPathTotal()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	//##############################################################################
	public void testComputeWorkspaceProjectPath_object() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objConfigTest, this, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sProjectPath = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";//ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);
		    String sValueExpected = sProjectPath+ FileEasyZZZ.sDIRECTORY_SEPARATOR + "test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPath_object()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	public void testComputeWorkspaceProjectPath_objectInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objProject, objDummy, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    		   
		    String sProjectPath = "Projekt_Kernel02_JAZDummy\\JAZDummy";
		    String sValueExpected = sProjectPath+ FileEasyZZZ.sDIRECTORY_SEPARATOR + "test\\alternative\\test\\DummyTestObjectInOtherProjectZZZ.java";
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPath_objectInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	public void testComputeWorkspaceProjectPathTotal_object() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPathTotal(objConfigTest, this, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    String sProjectPath = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";//ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPath_object()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void testComputeWorkspaceProjectPathTotal_objectInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceProjectPathTotal(objProject, objDummy, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		      
		    String sProjectPath = "Projekt_Kernel02_JAZDummy\\JAZDummy";
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR +  sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "test\\alternative\\test\\DummyTestObjectInOtherProjectZZZ.java";
		    assertEquals(sValueExpected, sValue); 		    		    		
		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceProjectPath_objectInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	public void computeWorkspaceFilePath_object() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objConfigTest, this, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);		    		    
		    String sValueExpected = sProjectPath + "\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_object()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	public void computeWorkspaceFilePath_objectInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, objDummy, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);		    		   
		    String sValueExpected = sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "test\\alternative\\test\\DummyTestObjectInOtherProjectZZZ.java";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_objectInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
			
	//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	public void computeWorkspaceFilePathTotal_object() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objConfigTest, this, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPathTotal(objConfigTest);		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + "\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_object()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	public void computeWorkspaceFilePathTotal_objectInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProject, objDummy, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.test);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "test\\alternative\\test\\DummyTestObjectInOtherProjectZZZ.java";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_objectInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	//#############################################################################		
    //### Verzeichnis und Datei übergeben
	//##############################################################################
	public void computeWorkspaceFilePath_filePureInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py
		    //DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy\src\bat\hello.bat
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, sDirectoryPathRelativ, sFileName);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);		    		   
		    String sValueExpected = sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "bat\\hello.bat"; //pure, d.h. ohne src Folder
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_filePureInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void computeWorkspaceFilePathTotal_filePureInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py
		    //DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy\src\bat\hello.bat
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProject, sDirectoryPathRelativ, sFileName);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "bat\\hello.bat";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePathTotal_filePureInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	public void computeWorkspaceFilePath_fileSourceFolderInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py
		    //DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy\src\bat\hello.bat
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		     
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, sDirectoryPathRelativ, sFileName, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);		    		   
		    String sValueExpected = sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "src\\bat\\hello.bat";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePath_fileSourceInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	public void computeWorkspaceFilePathTotal_fileSourceFolderInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py		   
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProject, sDirectoryPathRelativ, sFileName, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    //String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objConfigTest);
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "src\\bat\\hello.bat";
		    assertEquals(sValueExpected, sValue); 	
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePathTotal_fileSourceInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}

	//++++++++++++++++++++++++++++++++++++++++++++++
	public void computeWorkspaceFilePathTotal_fileExistsInOtherProject() {
		//Hole den Pfad und prüfe, ob die Datei tatsächlich dort ist.
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py		   
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		    
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProject, sDirectoryPathRelativ, sFileName, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    boolean bExists = FileEasyZZZ.exists(sValue);
		    assertTrue("Datei hello.bat existiert nicht hier '" + sValue + "'", bExists);
		   
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFilePathTotal_fileExistsInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	//#####################################
	public void computeWorkspaceFileRoute_fileSourceFolderInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py
		    //DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy\src\bat\hello.bat
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		     
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFileRoute(objProject, sDirectoryPathRelativ, sFileName, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepoProjectPath(objProject);	
		    String sRoute = "\\..\\..";
		    String sValueExpected = sRoute + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "src\\bat\\hello.bat";
		    assertEquals(sValueExpected, sValue); 	
		   		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFileRoute_fileSourceInOtherProject()");
		    		    		    
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
	//++++++++++++++++++++++++++++
	public void computeWorkspaceFileRouteTotal_fileSourceFolderInOtherProject() {
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py
		    //DummyTestObjectInOtherProjectZZZ objDummy = new DummyTestObjectInOtherProjectZZZ();
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZDummy\JAZDummy\src\bat\hello.bat
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		     
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFileRouteTotal(objProject, sDirectoryPathRelativ, sFileName, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		  
		    String sProjectPath = "Projekt_Kernel02_JAZDummy\\JAZDummy";
		    String sProjectPathStart = "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
		    String sRoute = "\\..\\..";
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();			    
		    String sValueExpected = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPathStart + sRoute + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + "src\\bat\\hello.bat";
		    assertEquals(sValueExpected, sValue); 	
		   		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFileRouteTotal_fileSourceInOtherProject()");
		    		    		    
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	//+++++++++++++++++++++++++++++++++++++++++++++++
	public void computeWorkspaceFileRouteTotal_fileExistsInOtherProject() {
		//Hole den Pfad und prüfe, ob die Datei tatsächlich dort ist.
		try{
			String sLog = ReflectCodeZZZ.getPositionCurrent()+": START ###############################################.";			
		    System.out.println(sLog);
		    
		    //C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Project_PYZKernelEngine\PYZKernelEngine\tryout\pyz\hello.py		   
		    IProjectZZZ objProject = new ProjectZZZ("Projekt_Kernel02_JAZDummy", "JAZDummy");
		     
		    String sDirectoryPathRelativ = "bat";
		    String sFileName = "hello.bat";
		    String sValue = ReflectWorkspaceZZZ.computeWorkspaceFileRouteTotal(objProject, sDirectoryPathRelativ, sFileName, IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ.src);
		    System.out.println("sValue='" + sValue + "'");
		    assertNotNull(sValue);
		    
		    boolean bExists = FileEasyZZZ.exists(sValue);
		    assertTrue("Datei hello.bat existiert nicht hier '" + sValue + "'", bExists);
		   
		    		    		    
		    System.out.println("ENDE: ReflectWorkspaceZZZTest.testComputeWorkspaceFileRouteTotal_fileExistsInOtherProject()");
		}catch(ExceptionZZZ ez){
			fail("An exception happend testing: " + ez.getDetailAllLast());
		}
	}
	
	
}//END Class
