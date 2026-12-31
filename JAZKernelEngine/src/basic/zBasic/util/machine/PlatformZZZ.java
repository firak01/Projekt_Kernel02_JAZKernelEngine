package basic.zBasic.util.machine;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.IConstantZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.util.machine.IEnvironmentZZZ.OsArchitectureZZZ;

/**
 *  Übernommen aus: 
 *  https://github.com/scijava/scijava-common/blob/master/src/main/java/org/scijava/util/PlatformUtils.java
 * 
 *  Mehr Funktionaltiät s. unter EnvironmentZZZ
 * 
 * @author Fritz Lindhauer, 06.08.2020, 09:24:40
 * 
 */
public class PlatformZZZ implements IConstantZZZ, IPlatformZZZ{
	
	private PlatformZZZ(){
		//zum 'Verstecken" des Konstruktors
	}//only static Methods
	
	//#############################################################

	public static OsNameZZZ getOsNameEnum() throws ExceptionZZZ {
		if(isWinXP()) {
			return OsNameZZZ.WinXP;		
		}else {
			ExceptionZZZ ez = new ExceptionZZZ("OS Name not expected (neither WinXp nor ...)", iERROR_RUNTIME, PlatformZZZ.class, ReflectCodeZZZ.getPositionCurrent());
			throw ez;
		}
	}
	
	
	//#############################################################
	/** Whether the operating system is Windows-based. */
	public static boolean isWindows() {
		return osName().startsWith("Win");
	}

	/** Whether the operating system is Mac-based. */
	public static boolean isMac() {
		return osName().startsWith("Mac");
	}

	/** Whether the operating system is Linux-based. */
	public static boolean isLinux() {
		return osName().startsWith("Linux");
	}

	/** Whether the operating system is POSIX compliant. */
	public static boolean isPOSIX() {
		return isMac() || isLinux();
	}

	//##########################
	//### Detailierter
	public static boolean isWinXP() {
		return osName().equals("Windows XP");
	}
	
	
	//##########################
	/** Gets the name of the operating system. */
	public static String osName() {
		final String osName = System.getProperty("os.name");
		return osName == null ? "Unknown" : osName;
	}

}
