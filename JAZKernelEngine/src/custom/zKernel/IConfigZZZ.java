package custom.zKernel;

import static basic.zKernel.IKernelConfigConstantZZZ.sECLIPSE_PROJECT_NAME;
import static basic.zKernel.IKernelConfigConstantZZZ.sREPO_PROJECT_NAME;

import basic.zBasic.reflection.workspace.IJazKernelEngineZZZ;

public interface IConfigZZZ {
	//#################################################
	//Merke: Die Konstanten sind meist nicht final, damit sie von der konkreten Konfiguration
	//       ueberschrieben werden koennen.
	//       Final sind die fuer den Kernel selbst wichtige Konstanten
	
	
	//#####################################################################
	//####### Reflektion zum Gesamtprojekt
	static String sREPO_PROJECT_NAME = IJazKernelEngineZZZ.sREPO_PROJECT_NAME;
	static String sECLIPSE_PROJECT_NAME = IJazKernelEngineZZZ.sECLIPSE_PROJECT_NAME;
	
	//Konstanten, die IKernelConfigConstantZZZ ueberschreiben sollen.
	public static final String sKEY_APPLICATION_DEFAULT = "FGL";
	public static final String sNUMBER_SYSTEM_DEFAULT= "01";
	
}
