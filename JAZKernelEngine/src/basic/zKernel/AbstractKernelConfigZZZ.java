package basic.zKernel;

import static java.lang.System.out;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.google.gson.reflect.TypeToken;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.IObjectWithExpressionZZZ;
import basic.zBasic.LogZZZ;
import basic.zBasic.config.AbstractConfigZZZ;
import basic.zBasic.reflection.ReflectCodeZZZ;
import basic.zBasic.reflection.ReflectWorkspaceZZZ;
import basic.zBasic.util.abstractArray.ArrayUtilZZZ;
import basic.zBasic.util.abstractList.HashMapCaseInsensitiveZZZ;
import basic.zBasic.util.crypt.code.ICryptUserZZZ;
import basic.zBasic.util.crypt.code.ICryptZZZ;
import basic.zBasic.util.datatype.calling.ReferenceZZZ;
import basic.zBasic.util.datatype.json.JsonUtilZZZ;
import basic.zBasic.util.datatype.string.StringArrayZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import basic.zBasic.util.file.jar.JarEasyUtilZZZ;
import basic.zKernel.config.KernelConfigSectionEntryUtilZZZ;
import basic.zKernel.config.help.IKernelConfigHelpLineZZZ;
import basic.zKernel.config.help.KernelConfigHelpLineZZZ;
import basic.zKernel.file.ini.IKernelCallIniSolverZZZ;
import basic.zKernel.file.ini.IKernelEncryptionIniSolverZZZ;
import basic.zKernel.file.ini.IKernelExpressionIniSolverZZZ;
import basic.zKernel.file.ini.IKernelJavaCallIniSolverZZZ;
import basic.zKernel.file.ini.IKernelJsonArrayIniSolverZZZ;
import basic.zKernel.file.ini.IKernelJsonIniSolverZZZ;
import basic.zKernel.file.ini.IKernelJsonMapIniSolverZZZ;
import basic.zKernel.file.ini.IKernelZFormulaIniZZZ;
import basic.zKernel.file.ini.IKernelZFormulaIni_PathZZZ;
import custom.zKernel.ILogZZZ;
import custom.zKernel.Log;
import custom.zKernel.ILogLevelUserZZZ;
import custom.zKernel.ILogLevelUserZZZ.LOGLEVEL;
import custom.zKernel.file.ini.FileIniZZZ;

/**Klasse wertet Kommandozeilenparamter aus, hinsichtlich der zu verwendenden Kernel-Konfiguration
 * -h = Hilfe
 * -help = Hilfe
 * -k = ApplicationKey
 * -s = SystemKey
 * -d = directory
 * -f = file (.ini)
 * -ld = log directory
 * -lf = log filename
 * -ll = log level
 * -z = flagz, JSON String mit dem beliebige Flags von aussen gesetzt werden. Sie werden in einer extra HashMap-verwaltet.
 * Mit diesen Informationen kann dann das eigentliche Kernel-Objekt erstellt werden
 * Z.B.:  -z {"DEBUGUI_PANELLABEL_ON":true,"DEBUGUI_PANELLIST_STRATEGIE_ENTRYFIRST":true,"DEBUGUI_PANELLIST_STRATEGIE_ENTRYDUMMY":true,"DEBUGUI_PANELLIST_STRATEGIE_ENTRYLAST":true}

   ABER: Gescheitert ist als Argument '?' das einzelnstehende Fragezeichen. Keine Ahnung warum, nimm jetzt -h
   
 * @author lindhauer
 * 
 */
public abstract class AbstractKernelConfigZZZ<T> extends AbstractConfigZZZ<T> implements IKernelConfigZZZ, IKernelConfigConstantZZZ, IKernelExpressionIniSolverZZZ, IKernelZFormulaIniZZZ, IKernelZFormulaIni_PathZZZ, IKernelJsonIniSolverZZZ, IKernelJsonArrayIniSolverZZZ,IKernelJsonMapIniSolverZZZ, IKernelCallIniSolverZZZ, IKernelJavaCallIniSolverZZZ, IKernelEncryptionIniSolverZZZ, ICryptUserZZZ{
	static final long serialVersionUID = -8991085241039836506L;
	
	//FLAGZ, die dann zum "Rechnen in der Konfiguations Ini Datei" gesetzt sein müssen.
//	public enum FLAGZ{
//		USEFORMULA, USEFORMULA_MATH;
//	}
	
	private IKernelConfigSectionEntryZZZ objEntry = null;
	
	private ICryptZZZ objCrypt = null;
	private String sProjectCallingPathTotal = null;//Zum Ausrechnen des Pfads diese Projekts, wenn es aus einem anderen Projekt aus aufgerufen wird.
	
	protected volatile LOGLEVEL enumLogLevel = null;
		
	public AbstractKernelConfigZZZ() throws ExceptionZZZ{
		super();//20210403: Das direkte Setzen der Flags wird nun in ObjectZZZ komplett erledigt
		AbstractKernelConfigNew_(null);
	}
	public AbstractKernelConfigZZZ(String sArg) throws ExceptionZZZ{
		super(sArg);
		
		String[] saArg = new String[1];
		saArg[0]=sArg;
		AbstractKernelConfigNew_(saArg);
	}
	public AbstractKernelConfigZZZ(String[] saArg) throws ExceptionZZZ{
		super((String[])saArg);//Leite die Argumente an die Elternklasse weiter //20210403: Das direkte Setzen der Flags wird nun in ObjectZZZ komplett erledigt
		AbstractKernelConfigNew_(saArg);
	}	
	public AbstractKernelConfigZZZ(String[] saArg, String[]saFlagControl) throws ExceptionZZZ{
		super(saFlagControl); //20210403: Das direkte Setzen der Flags wird nun in ObjectZZZ komplett erledigt 	
		AbstractKernelConfigNew_(saArg);
	}
	
	public AbstractKernelConfigZZZ(String[] saArg, String sFlagControl) throws ExceptionZZZ{
		super(sFlagControl); //20210403: Das direkte Setzen der Flags wird nun in ObjectZZZ komplett erledigt
		AbstractKernelConfigNew_(saArg);
	}
	
	
	private boolean AbstractKernelConfigNew_(String[] saArgIn) throws ExceptionZZZ{
		boolean bReturn = false;
		main:{				
			if(this.getFlag("INIT")==true){
				String sLog = "Skip Initializing KernelConfigObjectZZZ";				
				System.out.println(sLog);
				
				bReturn = true;
				break main; 
			}	
			
			String sLog = "Initializing KernelConfigObjectZZZ";
			//Log.printlnDateWithPosition(this, sLog); //Hier nicht das Singleton Objekt nehme, da es ggfs. noch nicht erstellt ist. Endlosschleife.			
			//Log.protocolWithPosition(this, ILogLevelUserZZZ.LOGLEVEL.VERBOSE, sLog); //Hier ncht das Singleton Objekt nehme, da es ggfs. noch nicht erstellt ist. Endlosschleife.
			//Log.writeDebug(this, sLog);
			
			//Endlosschleifengefahr, darum nur
			System.out.println(sLog);
			
			
						
			String[] saArg = null;
			if(saArgIn==null || StringArrayZZZ.isEmpty(saArgIn)){
				//Das uebergebene Argument-Array darf auch leer sein.
//				ExceptionZZZ ez = new ExceptionZZZ("Argument - Array", iERROR_PARAMETER_MISSING, this, ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
				
				saArg = this.getArgumentArrayDefault();				
			}else {
				saArg = saArgIn;
			}
			
			//#################
			//### Das passiert nun alles in der Elternklassse: AbstractConfigZZZ
			
			
			bReturn = true;
		}
		return bReturn;
	}
	

	public String expressionSolveConfigDirectoryNameDefault(String sDirectoryNameReadIn) throws ExceptionZZZ{
		String sReturn=null;
		main:{		
			
		boolean bUseExpression = this.getFlag(IObjectWithExpressionZZZ.FLAGZ.USEEXPRESSION);
		boolean bUseFormula = this.getFlag(IKernelZFormulaIniZZZ.FLAGZ.USEFORMULA);
		String sDirectoryNameRead = sDirectoryNameReadIn;//z.B. auch "<z:Null/>"
		//20191031: Dieser Wert muss vom Programm verarbeitet/Übersetzt werden werden - wie ein ini-Datei Eintrag auch übersetzt würde.
		//return "<z:Null/>";//Merke '.' oder Leerstring '' = src Verzeichnis
		
		ReferenceZZZ<IKernelConfigSectionEntryZZZ> objReturnReference= new ReferenceZZZ<IKernelConfigSectionEntryZZZ>();
		try {
			if(bUseExpression && bUseFormula) {	
				FileIniZZZ objFileIniConfig = new FileIniZZZ();
				sReturn = KernelConfigSectionEntryUtilZZZ.getExpressionSolvedAndConverted(objFileIniConfig, sDirectoryNameRead, bUseFormula, (HashMapCaseInsensitiveZZZ<String,String>) null, (String[]) null, objReturnReference);
			}else {
				sReturn  = sDirectoryNameRead;
			}
		}catch(ExceptionZZZ ez){
			String sError = ez.getMessageLast();
			try {
				out.format("%s# Error thrown: %s%n", ReflectCodeZZZ.getPositionCurrent(),sError);
			} catch (ExceptionZZZ e) {
				String sErrorInt = ez.getMessageLast();
				out.format("%s# Error thrown: %s%n", "Holen der akutellen Position",sErrorInt);
				e.printStackTrace();
			}
		}
		}//end main
		return sReturn;
	}
	
	/**
	 * @param sJSON, Beispiel für ein Array, das in eine HashMap gepackt werden soll:
	 *               {'k1':'apple','k2':'orange'}"
	 *               Das funktioniert hier aber mit dem 2ten Wert als Boolean, was im intern verwendeten TypeToken fest angegeben wird.
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 02.04.2021, 08:48:35
	 */
	public static HashMap<String, Boolean> computeHashMapFlagFromJSON(String sJSON) throws ExceptionZZZ {
		HashMap<String, Boolean> hmReturn = null;
		main:{
			if(StringZZZ.isEmpty(sJSON)) break main;
			if(!JsonUtilZZZ.isJsonValid(sJSON)) break main;
						
			TypeToken<HashMap<String, Boolean>> typeToken = new TypeToken<HashMap<String, Boolean>>(){};
			hmReturn = (HashMap<String, Boolean>) JsonUtilZZZ.toHashMap(sJSON, typeToken);												
		}//end main
		return hmReturn;
	}
	
	
	
	@Override
	public String readApplicationKey() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			sReturn = objOpt.readValue("k");
			if(sReturn==null){
				sReturn = this.getApplicationKeyDefault();
			}
		}//end main:		
		return sReturn;
	}
	
	@Override
	public String readSystemNumber() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			sReturn = objOpt.readValue("s");
			if(sReturn==null){
				sReturn = this.getSystemNumberDefault();
			}
		}//end main:		
		return sReturn;
	}
	
	@Override
	public String readConfigDirectoryName() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			sReturn = objOpt.readValue("d");			
			if(sReturn==null){
				sReturn = this.getConfigDirectoryNameDefault();				
			}
			sReturn = this.expressionSolveConfigDirectoryNameDefault(sReturn);			
		}//end main:						
		return sReturn;
	} 
	  
	@Override
	public String readConfigFileName() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			 
			sReturn = objOpt.readValue("f");
			if(sReturn==null){
				sReturn = this.getConfigFileNameDefault();
			}
		}//end main:		
		return sReturn;
	}
	
	
	public String readFlagzJson() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			sReturn = objOpt.readValue("z"); //20210331: Eigentlich sollte das ein längerer String werden flagz, aber die Umstellung auf Steuerungsangaben mit mehr als 1 Zeichen länge wäre zu aufwändig.
			if(sReturn==null){
				sReturn = this.getConfigFlagzJsonDefault();
			}
		}		
		return sReturn;
	}
	
	
	/** Heuristische Lösung. 
	 *  Funktioniert so im Vergleich "Webservice" vs. "Swing Standalone in Eclipse"
	 * @return
	 * @author lindhaueradmin, 07.11.2018, 07:26:27
	 */
	@Override
	public boolean isOnServer() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			bReturn = FileEasyZZZ.isOnServer();
		}
		return bReturn;
	}
		
		
	/** Ist notwendig, da der Zugriff auf Ressource anders ist,  wenn die Applikation in einer .jar Datei liegt.
	 * @return
	 * @author lindhaueradmin, 07.11.2018, 07:26:27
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
	
	/** Ist notwendig, da der Zugriff auf Ressource anders ist,  wenn die Applikation in einer .jar Datei liegt.
	 * @return
	 * @author lindhaueradmin, 07.11.2018, 07:26:27
	 * @throws ExceptionZZZ 
	 */
	@Override
	public boolean isInIDE() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			bReturn = FileEasyZZZ.isInIDE(this.getClass());
		}
		return bReturn;
	}
	
	/**Intern wird ein GetOptZZZ-Objekt verwendet, um die Argumente auszuwerten.
	 *  Hier wird das "isLoaded" - Flag dieses Objekts ausgewertet. 
	 *  Falls z.B. keine Argumente �bergeben worden sind, oder die Argumente fehlerhaft sind, dann sollte dieses Flag nicht gesetzt sein.
	* @return
	* 
	* lindhauer; 12.08.2007 06:50:56
	 * @throws ExceptionZZZ 
	 */
	@Override
	public boolean isOptionObjectLoaded() throws ExceptionZZZ{
		boolean bReturn =false;
		main:{
			if(this.objOpt==null) break main;
			bReturn = this.objOpt.getFlag("isloaded");
		}
		return bReturn;
	}
	
	@Override
	public boolean isApplicationKeyDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getApplicationKeyDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	@Override
	public boolean isSystemNumberDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getSystemNumberDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	@Override
	public boolean isConfigDirectoryNameDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getConfigDirectoryNameDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	@Override
	public boolean isConfigFileNameDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getConfigFileNameDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	@Override
	public boolean isConfigFlagzJsonDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getConfigFlagzJsonDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	@Override
	public boolean isPatternStringDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getPatternStringDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	//### Interface aus IKernelExpressionIniSolver
	public IKernelConfigSectionEntryZZZ getEntry() throws ExceptionZZZ {
		if(this.objEntry==null) {
			this.objEntry = new KernelConfigSectionEntryZZZ<T>();			
		}
		return this.objEntry;
	}
	public void setEntry(IKernelConfigSectionEntryZZZ objEntry) {
		this.objEntry = objEntry;
	}
	
	
	//### aus IConfigZZZ
	@Override
	public String getPatternStringDefault() throws ExceptionZZZ {
		return IKernelConfigZZZ.sPATTERN_KERNEL_DEFAULT;
	}
	
	
	@Override
	public String[] getArgumentArrayDefault() throws ExceptionZZZ {
		//TODO: Array aus super. einlesen und kombinieren
		
		String[] saArg = new String[14];
		saArg[0] = "-k";
		saArg[1] = this.getApplicationKeyDefault();
		saArg[2] = "-s";
		saArg[3] = this.getSystemNumberDefault();
		saArg[4] = "-f";
		saArg[5] = this.getConfigFileNameDefault();
		saArg[6] = "-d";
		saArg[7] = this.getConfigDirectoryNameDefault();
		saArg[8] = "-lf";
		saArg[9] = this.getLogFileNameDefault();
		saArg[10] = "-ld";
		saArg[11] = this.getLogDirectoryNameDefault();								
		saArg[12] = "-z";
		saArg[13] = this.getConfigFlagzJsonDefault();
		
		return saArg;
	}
	

	//Merke 20260615: Besser eine Liste von Hilf-Objekt-Zeilen auch kein Enum, der Ansatz mit der einfachen Liste der Objekte läßt sich einfacher 
	//                über mehrere Projekte und Vererbungstrukturen umsetzen
	//Also nicht so etwas nutzen wie:
	//public enum LOGSTRINGFORMAT implements IEnumSetMappedStringFormatZZZ{		
	//            und darin:    STRINGTYPE01_STRING_BY_STRING("stringtype01",IStringFormatZZZ.iFACTOR_STRINGTYPE01_STRING_BY_STRING, IStringFormatZZZ.sSEPARATOR_PREFIX_DEFAULT + "[A01]", "%s",IStringFormatZZZ.iARG_STRING,  "[/A01]" + IStringFormatZZZ.sSEPARATOR_POSTFIX_DEFAULT, "Gib den naechsten Log String - sofern vorhanden - in diesem Format aus."),			
	@Override
	public List<IKernelConfigHelpLineZZZ>getHelpList() throws ExceptionZZZ{
		ArrayList<IKernelConfigHelpLineZZZ>listaReturn=new ArrayList<IKernelConfigHelpLineZZZ>();
		main:{
		//Berücksichtige dabei die Paramter aus den "Pattern" Strings
		//IKernelConfigZZZ.sFLAGZ_DEFAULT;
		//IKernelConfigZZZ.sPATTERN_DEFAULT;	
		//k:s:f:d:lf:ld:
		//z:zcustom:zlocal:
		
		IKernelConfigHelpLineZZZ objHelp = new KernelConfigHelpLineZZZ("k","KernelKey","KernelIniFile - ");
		listaReturn.add(objHelp);	
		
		}//end main:
		return listaReturn;
	}
	
	//### aus IKernelConfigZZZ
	
	//### Aus Interface ICryptUserZZZ
	@Override
	public ICryptZZZ getCryptAlgorithmType() throws ExceptionZZZ {
		return this.objCrypt;
	}
	@Override
	public void setCryptAlgorithmType(ICryptZZZ objCrypt) throws ExceptionZZZ {
		this.objCrypt=objCrypt;
	}
		
	
	@Override
	public String getProjectNameDefault() throws ExceptionZZZ{
		return IKernelConfigConstantZZZ.sPROJECT_NAME;
	}
	
	@Override
	public String getProjectDirectoryDefault() throws ExceptionZZZ {
		return IKernelConfigConstantZZZ.sPROJECT_DIRECTORY;
	}
	
	//### Aus Interface IKernelConfigProjectHelperZZZ
	@Override
	public String getProjectPath() throws ExceptionZZZ{
		return this.computeProjectPath();
	}
	@Override
	public String computeProjectPath() throws ExceptionZZZ {
		return AbstractKernelConfigZZZ.computeProjectPath(this.getProjectDirectory(), this.getProjectName());
	}
	
	public static String computeProjectPath(String sProjektDirectory, String sProjectName) throws ExceptionZZZ {
		String sReturn = FileEasyZZZ.joinFilePathNameForUrl(sProjektDirectory, sProjectName);
		sReturn = JarEasyUtilZZZ.toFilePath(sReturn); //Slash in Backslash umwandeln, etc.
		return sReturn;
	}
	
	@Override 
	public String computeProjectPathTotal() throws ExceptionZZZ {
		String sReturn = null;
		String sWorkspacePath = ReflectWorkspaceZZZ.computeWorkspaceRunningProjectPath(); //Hole den aktuellen Pfad des gesamten "aktuellen" Projekts
		
		//Davon einen ggfs. vorhandenen Aufrufenden Projektpfad abziehen.
		String sProjectCallingPath = this.getProjectCallingPath();
		String sWorkspacePathPure = StringZZZ.leftback(sWorkspacePath, sProjectCallingPath);
		if(StringZZZ.isEmpty(sWorkspacePathPure)) {
			sWorkspacePathPure = sWorkspacePath;
			sReturn = sWorkspacePathPure;
		}else {
			sWorkspacePathPure = StringZZZ.stripFileSeparators(sWorkspacePathPure);
			
			String sProjectPath = AbstractKernelConfigZZZ.computeProjectPath(this.getProjectDirectory(), this.getProjectName());
			
			sReturn = FileEasyZZZ.joinFilePathNameForUrl(sWorkspacePathPure, sProjectPath);
			sReturn = JarEasyUtilZZZ.toFilePath(sReturn); //Slash in Backslash umwandeln, etc.
		}
		
		return sReturn;
	}
	
	@Override
	public String getProjectPathTotal() throws ExceptionZZZ {
		return this.computeProjectPathTotal();
	}
	
	@Override
	public String getProjectCallingPath() {
		return this.sProjectCallingPathTotal;
	}
	
	@Override
	public void setProjectCallingPath(String sCallingProjectPathTotal) {
		this.sProjectCallingPathTotal = sCallingProjectPathTotal;
	}
	
	
	@Override 
	public String getLogFileName() throws ExceptionZZZ {
		String sReturn = this.readLogFileName();
		if(StringZZZ.isEmpty(sReturn)) {
			sReturn = this.getLogFileNameDefault();
		}
		return sReturn;
	}
	
	@Override 
	public String getLogFileNameDefault() {
		return this.sLOG_FILE_NAME_DEFAULT;
	}
	
	@Override
	public String readLogFileName() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			 
			sReturn = objOpt.readValue("lf");
		}//end main:		
		return sReturn;
	}
	
	@Override
	public boolean isLogFileNameDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getLogFileNameDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	@Override 
	public String getLogDirectoryName() throws ExceptionZZZ {
		String sReturn = this.readLogDirectoryName();			
		if(sReturn==null){
			sReturn = this.getConfigDirectoryNameDefault();				
		}
		sReturn = this.expressionSolveConfigDirectoryNameDefault(sReturn);
		
		return sReturn;
	}
	
	@Override 
	public String getLogDirectoryNameDefault() {
		return this.sLOG_FILE_DIRECTORY_DEFAULT;
	}
	
	@Override
	public String readLogDirectoryName() throws ExceptionZZZ{
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			sReturn = objOpt.readValue("ld");									
		}//end main:						
		return sReturn;
	} 
	
	@Override
	public boolean isLogDirectoryNameDefault(String sValue) throws ExceptionZZZ {
		boolean bReturn = false;{
			main:{
				if(StringZZZ.isEmpty(sValue))break main;
				if(sValue.equals(this.getLogDirectoryNameDefault())) {
					bReturn = true;
				}
			}
		}
		return bReturn;
	}
	
	
	//### aus ILogLevelUserZZZ
	@Override
	public LOGLEVEL getLogLevelDefaultEnum() throws ExceptionZZZ{
		return LOGLEVEL.INFO;
	}
	
	@Override 
	public String readLogLevel() throws ExceptionZZZ {
		String sReturn = null;
		main:{
			GetOptZZZ objOpt = this.getOptObject();
			if(objOpt==null) break main;
			if(objOpt.getFlag("isLoaded")==false) break main;
			
			sReturn = objOpt.readValue("ll");						
		}//end main:						
		return sReturn;
	}
	
	@Override 
	public int getLogLevelOverall() throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(enumLogLevel==null) {						
				String sLogLevel = this.readLogLevel();			
				if(sLogLevel==null){
					LOGLEVEL enumLogLevel = this.getLogLevelDefaultEnum();
					iReturn = enumLogLevel.ordinal();				
				}else {
					iReturn = StringZZZ.toInteger(sLogLevel);
				}	
			}else {
				iReturn = enumLogLevel.ordinal();
			}
		}//end main:
		return iReturn;
	}
	

	@Override
	public void setLogLevelOverall(LOGLEVEL enumLogLevel) throws ExceptionZZZ {
		this.enumLogLevel = enumLogLevel;
	}
	
	@Override
	public LOGLEVEL getLogLevelOverallEnum() throws ExceptionZZZ{
		return this.enumLogLevel;
	}
	
	
	//###############################################################
	//### "fachliche" actions
	
	
	//##########
	// Getter / Setter
	//##########
			
	
	
	//##################################################
	//### FLAG Handling
	
	//### aus IKernelZFormulaIniZZZ
	@Override
	public boolean getFlag(IKernelZFormulaIniZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ{
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelZFormulaIniZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}
	
	@Override
	public boolean[] setFlag(IKernelZFormulaIniZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IKernelZFormulaIniZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}
	
	@Override
	public boolean proofFlagExists(IKernelZFormulaIniZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objaEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IKernelZFormulaIniZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
			return this.proofFlagSetBefore(objEnumFlag.name());
	}
		
	//### aus IKernelZFormulaIni_PathZZZ
	@Override
	public boolean getFlag(IKernelZFormulaIni_PathZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ{
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelZFormulaIni_PathZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}
	
	@Override
	public boolean[] setFlag(IKernelZFormulaIni_PathZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IKernelZFormulaIni_PathZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}
	
	@Override
	public boolean proofFlagExists(IKernelZFormulaIni_PathZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objaEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IKernelZFormulaIni_PathZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
			return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	//###### aus IKernelExpressionIniSolverZZZ
	@Override
	public boolean getFlag(IKernelExpressionIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelExpressionIniSolverZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlag(IKernelExpressionIniSolverZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IKernelExpressionIniSolverZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}
	
	@Override
	public boolean proofFlagExists(IKernelExpressionIniSolverZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objaEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IKernelExpressionIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
			return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	//### aus IKernelEncryptionIniSolverZZZ
	@Override
	public boolean getFlag(IKernelEncryptionIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelEncryptionIniSolverZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}
	
	@Override
	public boolean[] setFlag(IKernelEncryptionIniSolverZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IKernelEncryptionIniSolverZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}
	
	@Override
	public boolean proofFlagExists(IKernelEncryptionIniSolverZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objaEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IKernelEncryptionIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
			return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	//### aus IKernelJsonIniSolverZZZ
	@Override
	public boolean getFlag(IKernelJsonIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelJsonIniSolverZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}
	
	@Override
	public boolean[] setFlag(IKernelJsonIniSolverZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IKernelJsonIniSolverZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}
	
	@Override
	public boolean proofFlagExists(IKernelJsonIniSolverZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objaEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IKernelJsonIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
			return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	//Aus IKernelJsonMapIniSolverZZZ
	@Override
	public boolean getFlag(IKernelJsonMapIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelJsonMapIniSolverZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
		public boolean[] setFlag(IKernelJsonMapIniSolverZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
			boolean[] baReturn=null;
			main:{
				if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
					baReturn = new boolean[objaEnumFlag.length];
					int iCounter=-1;
					for(IKernelJsonMapIniSolverZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
						iCounter++;
						boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
						baReturn[iCounter]=bReturn;
					}
				}
			}//end main:
			return baReturn;
		}

	@Override
	public boolean proofFlagExists(IKernelJsonMapIniSolverZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objaEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IKernelJsonMapIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
			return this.proofFlagSetBefore(objEnumFlag.name());
	}

	//### aus IKernelJsonArrayIniSolverZZZ
	@Override
	public boolean getFlag(IKernelJsonArrayIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelJsonArrayIniSolverZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
		public boolean[] setFlag(IKernelJsonArrayIniSolverZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
			boolean[] baReturn=null;
			main:{
				if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
					baReturn = new boolean[objaEnumFlag.length];
					int iCounter=-1;
					for(IKernelJsonArrayIniSolverZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
						iCounter++;
						boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
						baReturn[iCounter]=bReturn;
					}
				}
			}//end main:
			return baReturn;
		}
	
	@Override
	public boolean proofFlagExists(IKernelJsonArrayIniSolverZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objaEnumFlag.name());
	}
	
	@Override
	public boolean proofFlagSetBefore(IKernelJsonArrayIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
			return this.proofFlagSetBefore(objEnumFlag.name());
	}
	
	//### aus IKernelCallIniSolverZZZ
	@Override
	public boolean getFlag(IKernelCallIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}
	
	@Override
	public boolean setFlag(IKernelCallIniSolverZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
		public boolean[] setFlag(IKernelCallIniSolverZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
			boolean[] baReturn=null;
			main:{
				if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
					baReturn = new boolean[objaEnumFlag.length];
					int iCounter=-1;
					for(IKernelCallIniSolverZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
						iCounter++;
						boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
						baReturn[iCounter]=bReturn;
					}
				}
			}//end main:
			return baReturn;
		}
		
		@Override
		public boolean proofFlagExists(IKernelCallIniSolverZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
			return this.proofFlagExists(objaEnumFlag.name());
		}
		
		@Override
		public boolean proofFlagSetBefore(IKernelCallIniSolverZZZ.FLAGZ objaEnumFlag) throws ExceptionZZZ {
			return this.proofFlagExists(objaEnumFlag.name());
		}
		
		//### Aus Interface IKernelJavaCallIniSolverZZZ
		@Override
		public boolean getFlag(IKernelJavaCallIniSolverZZZ.FLAGZ objEnum_IKernelJavaCallIniSolverZZZ) throws ExceptionZZZ {
			return this.getFlag(objEnum_IKernelJavaCallIniSolverZZZ.name());
		}
		
		@Override
		public boolean setFlag(IKernelJavaCallIniSolverZZZ.FLAGZ objEnum_IKernelJavaCallIniSolverZZZ, boolean bFlagValue) throws ExceptionZZZ {
			return this.setFlag(objEnum_IKernelJavaCallIniSolverZZZ.name(), bFlagValue);
		}
				
		@Override
		public boolean[] setFlag(IKernelJavaCallIniSolverZZZ.FLAGZ[] objaEnum_IKernelJavaCallIniSolverZZZ, boolean bFlagValue) throws ExceptionZZZ {
			boolean[] baReturn=null;
			main:{
				if(!ArrayUtilZZZ.isNull(objaEnum_IKernelJavaCallIniSolverZZZ)) {
					baReturn = new boolean[objaEnum_IKernelJavaCallIniSolverZZZ.length];
					int iCounter=-1;
					for(IKernelJavaCallIniSolverZZZ.FLAGZ objEnum_IKernelJavaCallIniSolverZZZ:objaEnum_IKernelJavaCallIniSolverZZZ) {
						iCounter++;
						boolean bReturn = this.setFlag(objEnum_IKernelJavaCallIniSolverZZZ, bFlagValue);
						baReturn[iCounter]=bReturn;
					}
				}
			}//end main:
			return baReturn;
		}

		@Override
		public boolean proofFlagExists(IKernelJavaCallIniSolverZZZ.FLAGZ objEnum_IKernelJavaCallIniSolverZZZ) throws ExceptionZZZ {
			return this.proofFlagExists(objEnum_IKernelJavaCallIniSolverZZZ.name());
		}
		
		@Override
		public boolean proofFlagSetBefore(IKernelJavaCallIniSolverZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
				return this.proofFlagSetBefore(objEnumFlag.name());
		}
}
