package basic.zKernel;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.IObjectWithExpressionZZZ;
import basic.zBasic.util.file.jar.JarEasyUtilZZZ;

public class KernelSingletonZZZ extends AbstractKernelObjectZZZ{
	private static final long serialVersionUID = -715640387758484039L;

	//Merke: Singleton Pattern kann nur in der gleichn Klasse gemacht werden, weil static Methoden nicht abstract sein können.
	private static KernelSingletonZZZ objKernelSingleton; //muss als Singleton static sein	
	
	//##########################################################
	//Trick, um Mehrfachinstanzen zu verhindern (optional)
	//Warum das funktioniert:
	//initialized ist static → nur einmal pro ClassLoader
	//Wird beim ersten Konstruktoraufruf gesetzt
	//Jeder weitere Versuch (Reflection!) schlägt fehl
    private static boolean INITIALIZED = false;
    
    //Reflection-Schutz ist eine Hürde, kein Sicherheitsmechanismus.
    //Denn:
    //Field f = AbstractService.class.getDeclaredField("initialized");
    //f.setAccessible(true);
    //f.set(null, false);
    //Danach kann man wieder instanziieren.
	//##########################################################
	
    //Die Konstruktoren nun verbergen, wg. Singleton
    private KernelSingletonZZZ() throws ExceptionZZZ{
		super();
	}
	
	private KernelSingletonZZZ(String[] saFlagControl) throws ExceptionZZZ{
		super(saFlagControl);
	}
	
	private KernelSingletonZZZ(IKernelConfigZZZ objConfig, String sFlagControl) throws ExceptionZZZ{
		super(objConfig, sFlagControl);
	}
	
	private KernelSingletonZZZ(String sApplicationKey, String sSystemNumber, String sFileConfigPath, String sFileConfigName, String[] saFlagControl ) throws ExceptionZZZ{
		super(sApplicationKey, sSystemNumber, sFileConfigPath, sFileConfigName, saFlagControl);
	}	
			
	private KernelSingletonZZZ(IKernelConfigZZZ objConfig, String[] saFlagControl) throws ExceptionZZZ{
		super(objConfig, saFlagControl);
	}
	
	private KernelSingletonZZZ(String sApplicationKey, String sSystemNumber, String sFileConfigPath, String sFileConfigName, String sFlagControl ) throws ExceptionZZZ{
		super(sApplicationKey, sSystemNumber, sFileConfigPath, sFileConfigName, sFlagControl);
	}
	
	
	public static KernelSingletonZZZ getInstance() throws ExceptionZZZ{
		//siehe: https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples
		//Threadsafe sicherstellen, dass nur 1 Instanz geholt wird. Hier doppelter Check mit synchronized, was performanter sein soll als die ganze Methode synchronized zu machen.
		synchronized(KernelSingletonZZZ.class) {
			if(objKernelSingleton == null) {
				if (INITIALIZED) {
		            throw new ExceptionZZZ(new IllegalStateException("Singleton already initialized"));
		        }				
				
				//Verwende hier Config-Objekt mit dem gleichen Suffix der Klasse, also ZZZ		
				//Das hier nur zu initialisieren ist falsch. Schliesslich kennt man doch den Application-Key
				//String[] saFlagZ={"init"};
				//objKernelSingelton = new KernelSingletonZZZ(saFlagZ);	
				IKernelConfigZZZ objConfig = new KernelConfigZZZ();
				objKernelSingleton = new KernelSingletonZZZ(objConfig, (String) null);
				INITIALIZED=true;				
			}
		}
		return objKernelSingleton;	
	}
		
	public static  KernelSingletonZZZ getInstance(IKernelConfigZZZ objConfig, String sFlagControl) throws ExceptionZZZ{
		//siehe: https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples
		//Threadsafe sicherstellen, dass nur 1 Instanz geholt wird. Hier doppelter Check mit synchronized, was performanter sein soll als die ganze Methode synchronized zu machen.
		synchronized(KernelSingletonZZZ.class) {
			if(objKernelSingleton==null){
				if (INITIALIZED) {
		            throw new ExceptionZZZ(new IllegalStateException("Singleton already initialized"));
		        }				
				objKernelSingleton = new KernelSingletonZZZ(objConfig, sFlagControl);
				INITIALIZED=true;
			}
		}
		return objKernelSingleton;	
	}
	
	public static  KernelSingletonZZZ getInstance(IKernelConfigZZZ objConfig, String[] saFlagControl) throws ExceptionZZZ{
		//siehe: https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples
		//Threadsafe sicherstellen, dass nur 1 Instanz geholt wird. Hier doppelter Check mit synchronized, was performanter sein soll als die ganze Methode synchronized zu machen.
		synchronized(KernelSingletonZZZ.class) {
			if(objKernelSingleton==null){
				if (INITIALIZED) {
		            throw new ExceptionZZZ(new IllegalStateException("Singleton already initialized"));
		        }				
				objKernelSingleton = new KernelSingletonZZZ(objConfig, saFlagControl);
				INITIALIZED=true;
			}
		}
		return objKernelSingleton;	
	}
	
	public static KernelSingletonZZZ getInstance(String sSystemNumber, String sFileConfigPath, String sFileConfigName, String[] saFlagControl ) throws ExceptionZZZ{
		//siehe: https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples
		//Threadsafe sicherstellen, dass nur 1 Instanz geholt wird. Hier doppelter Check mit synchronized, was performanter sein soll als die ganze Methode synchronized zu machen.
		synchronized(KernelSingletonZZZ.class) {
			if(objKernelSingleton==null){
				if (INITIALIZED) {
		            throw new ExceptionZZZ(new IllegalStateException("Singleton already initialized"));
		        }
				
				//Verwende hier das Suffix der Klasse als Applicationkey, also ZZZ
				objKernelSingleton = new KernelSingletonZZZ("ZZZ", sSystemNumber, sFileConfigPath, sFileConfigName, saFlagControl);
				INITIALIZED=true;
			}
		}
		return objKernelSingleton;	
	}
	
	public static KernelSingletonZZZ getInstance(String sApplicationKey, String sSystemNumber, String sFileConfigPath, String sFileConfigName, String[] saFlagControl ) throws ExceptionZZZ{
		//siehe: https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples
		//Threadsafe sicherstellen, dass nur 1 Instanz geholt wird. Hier doppelter Check mit synchronized, was performanter sein soll als die ganze Methode synchronized zu machen.
		synchronized(KernelSingletonZZZ.class) {
			if(objKernelSingleton==null){
				if (INITIALIZED) {
		            throw new ExceptionZZZ(new IllegalStateException("Singleton already initialized"));
		        }				
				objKernelSingleton = new KernelSingletonZZZ(sApplicationKey, sSystemNumber, sFileConfigPath, sFileConfigName, saFlagControl);
				INITIALIZED=true;
			}
		}
		return objKernelSingleton;	
	}
	
	//####################################
	/** Damit wird garantiert einen neue, frische Instanz geholt.
		Z.B. bei JUnit Tests ist das notwendig, denn in Folgetests wird mit .getInstance() doch tatsächlich mit dem Objekt des vorherigen Tests gearbeitet.
		
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static KernelSingletonZZZ getNewInstance() throws ExceptionZZZ{
		destroyInstance();
		return getInstance();
	}
	
	public static  KernelSingletonZZZ getNewInstance(IKernelConfigZZZ objConfig, String sFlagControl) throws ExceptionZZZ{
		destroyInstance();
		return getInstance(objConfig, sFlagControl);		
	}
	
	public static  KernelSingletonZZZ getNewInstance(IKernelConfigZZZ objConfig, String[] saFlagControl) throws ExceptionZZZ{
		destroyInstance();
		return getInstance(objConfig, saFlagControl);
	}
	
	public static KernelSingletonZZZ getNewInstance(String sSystemNumber, String sFileConfigPath, String sFileConfigName, String[] saFlagControl ) throws ExceptionZZZ{
		destroyInstance();
		
		//Verwende hier das Suffix der Klasse als Applicationkey, also ZZZ
		return getInstance(sSystemNumber, sFileConfigPath, sFileConfigName, saFlagControl);
	}
	
	public static KernelSingletonZZZ getNewInstance(String sApplicationKey, String sSystemNumber, String sFileConfigPath, String sFileConfigName, String[] saFlagControl ) throws ExceptionZZZ{
		destroyInstance();
		return getInstance(sApplicationKey, sSystemNumber, sFileConfigPath, sFileConfigName, saFlagControl);			
	}
	
	//########################
	public static synchronized void destroyInstance() throws ExceptionZZZ{
		objKernelSingleton = null;
		INITIALIZED = false;
	}

		//Damit können andere Objekte prüfen, ob dieses System initialisiert ist. 
	//Falls es noch nicht initialisiert ist, können sie dann ggfs. einen anderen Ausgebe-Weg nutzen.
	public static boolean isInitialized() throws ExceptionZZZ{
		return INITIALIZED;
	}

	
	
				
	//#################################################################
	//### ...... METHODEN ............
	//#################################################################
		
	public String getFileConfigKernelName() throws ExceptionZZZ{			
		return super.getFileConfigKernelName();
	}
	public String getApplicationKey() throws ExceptionZZZ{			
		return super.getApplicationKey();
	}
		
		


	//Aus IRessourceHandlingObject	
	//### Ressourcen werden anders geholt, wenn die Klasse in einer JAR-Datei gepackt ist. Also:
	/** Das Problem ist, das ein Zugriff auf Ressourcen anders gestaltet werden muss, wenn die Applikation in einer JAR-Datei läuft.
	 *   Merke: Static Klassen müssen diese Methode selbst implementieren.
	 * @return
	 * @author lindhaueradmin, 21.02.2019
	 * @throws ExceptionZZZ 
	 */
	@Override
	public boolean isInJar() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			bReturn = JarEasyUtilZZZ.isInJar(this.getClass());
		}
		return bReturn;
	}
	
	/** Das Problem ist, das ein Zugriff auf Ressourcen anders gestaltet werden muss, wenn die Applikation in einer JAR-Datei läuft.
	 *   Merke: Static Klassen müssen diese Methode selbst implementieren. Das ist dann das Beispiel.
	 * @return
	 * @author lindhaueradmin, 21.02.2019
	 * @throws ExceptionZZZ 
	 */
	public static boolean isInJarStatic() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			bReturn = JarEasyUtilZZZ.isInJar(KernelSingletonZZZ.class);
		}
		return bReturn;
	}

	//### Aus IExpressionEnabledZZZ
	@Override
	public boolean isExpressionEnabledGeneral() throws ExceptionZZZ{
		return this.getFlag(IObjectWithExpressionZZZ.FLAGZ.USEEXPRESSION); 	
	}
}
