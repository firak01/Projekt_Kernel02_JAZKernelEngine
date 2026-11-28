package basic.zKernel;

import junit.framework.TestCase;
import basic.zBasic.ExceptionZZZ;

public class KernelConfigZZZTest  extends TestCase{
	private KernelConfigZZZ objConfigInit;
	private KernelConfigZZZ objConfigTest;
	private final String sApplicationKey = "FGL";
	private final String sSystemNumber = "01";
	private final String sFile = "ZKernelConfigKernel_test.ini";
	private final String sDirectory = ".";

	 
	
	protected void setUp(){
		try {
			objConfigInit = new KernelConfigZZZ("init");
			
			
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
	}
	
	/**F�r den Pattern String gilt: 1 Zeichen, ggf. gefolgt von einem Doppelpunkt
	 * Pr�fe auf: 
	 * - doppelte Zeichen (au�er dem Doppelpunkt)
	 * - pruefe auf zwei hintereinander folgende Doppelpunkte
	 * 
	* lindhauer; 30.06.2007 08:21:33
	 */
	public void testInitialization(){
		try{
	
			//Ohne Argumente
			KernelConfigZZZ objConfigInit1 = new KernelConfigZZZ((String[]) null);
		    assertNotNull(objConfigInit1);
		
		    //Mit leerem Argument
		    String[] saArg ={""};
		    KernelConfigZZZ objConfigInit2 = new KernelConfigZZZ(saArg);
		    assertNotNull(objConfigInit2);

		} catch (ExceptionZZZ e) {
			fail("Method throws an exception." + e.getMessageLast());
		}	

	}
	
	public void testReadKey(){
		try{
			
			//##########################
			//Objekt Ohne Argumente
			KernelConfigZZZ objConfigInit1 = new KernelConfigZZZ((String[])null);
		    assertNotNull(objConfigInit1);
		    
		    String sValue = objConfigInit1.readApplicationKey();
		    assertNotNull("Defaultwerte erwartet, nicht NULL",sValue);
		    
		    String sValueExpected = objConfigInit1.getApplicationKeyDefault();
		    assertEquals("Default ApplicationKey erwartet", sValueExpected, sValue);
		
		    //#########################
		    //Objekt Mit leerem Argument
		    String[] saArg ={""};
		    KernelConfigZZZ objConfigInit2 = new KernelConfigZZZ(saArg);
		    assertNotNull(objConfigInit2);
		    
		    sValue = objConfigInit2.readApplicationKey();
		    sValueExpected = objConfigInit2.getApplicationKeyDefault();
		    assertEquals("Default ApplicationKey erwartet", sValueExpected, sValue);
			
		    
		    //#########################
		    //Init Object (s. setUp)
		    sValue = objConfigInit.readApplicationKey();
		    assertNull("Wg. init - Flag sollte kein Wert zurückkommen", sValue);
		    
		    //Testfixture Object (s. setUp)
		    sValue =objConfigTest.readApplicationKey();
		    assertNotNull(sValue);
		    assertTrue(sValue.equals(sApplicationKey));
		    
		    
		    

		} catch (ExceptionZZZ e) {
			fail("Method throws an exception." + e.getMessageLast());
		}	
	}
	
	
	}
