package basic.zBasic.reflection.workspace;

import basic.zBasic.AbstractObjectZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import basic.zBasic.util.file.jar.JarEasyUtilZZZ;

public abstract class AbstractProjectZZZ extends AbstractObjectZZZ implements IProjectZZZ {
	protected String sEclipseProjectName=null;
	protected String sRepoProjectName=null;
	protected String sProjectCallingPathTotal = null;//Zum Ausrechnen des Pfads diese Projekts, wenn es aus einem anderen Projekt aus aufgerufen wird.

	
	public AbstractProjectZZZ() throws ExceptionZZZ {
		super();		
	}
	
	public AbstractProjectZZZ(String sRepoProjectName, String sEclipseProjectName) throws ExceptionZZZ {
		super();
		AbstractProjectNew_(sRepoProjectName, sEclipseProjectName);
	}
	
	private boolean AbstractProjectNew_(String sRepoProjectName, String sEclipseProjectName) throws ExceptionZZZ {
		this.setRepoProjectName(sRepoProjectName);
		this.setEclipseProjectName(sEclipseProjectName);
		
		return true;
	}
	
	//#######################################################
	//### aus IEclipseProjectZZZ
	@Override
	public abstract String getEclipseProjectNameDefault() throws ExceptionZZZ;

	@Override
	public String getEclipseProjectName() throws ExceptionZZZ {
		return this.sEclipseProjectName;
	}

	@Override
	public void setEclipseProjectName(String sEclipseProjectName) throws ExceptionZZZ {
		this.sEclipseProjectName = sEclipseProjectName;
	}

	//### aus IRepoProjectZZZ
	@Override
	public abstract String getRepoProjectNameDefault() throws ExceptionZZZ;
		
	@Override
	public String getRepoProjectName() throws ExceptionZZZ {
		return this.sRepoProjectName;
	}

	@Override
	public void setRepoProjectName(String sRepoProjectName) throws ExceptionZZZ {
		this.sRepoProjectName = sRepoProjectName;
	}
	
	@Override
	public String getRepoProjectPath() throws ExceptionZZZ{
		return this.computeRepoProjectPath();
	}
	@Override
	public String computeRepoProjectPath() throws ExceptionZZZ {
		return AbstractProjectZZZ.computeRepoProjectPath(this.getEclipseProjectName(), this.getRepoProjectName());
	}
	
	public static String computeRepoProjectPath(String sRepoProjektName, String sEclipseProjectName) throws ExceptionZZZ {
		String sReturn = FileEasyZZZ.joinFilePathNameForUrl(sRepoProjektName, sEclipseProjectName);
		sReturn = JarEasyUtilZZZ.toFilePath(sReturn); //Slash in Backslash umwandeln, etc.
		return sReturn;
	}
	
	@Override 
	public String computeRepoProjectPathTotalRunning() throws ExceptionZZZ {
		String sReturn = null;
		String sWorkspacePath = ReflectWorkspaceZZZ.computeRepoProjectPathTotalRunning(); //Hole den aktuellen Pfad des gesamten "aktuellen" Projekts
		
		//Davon einen ggfs. vorhandenen Aufrufenden Projektpfad abziehen.
		String sProjectCallingPath = this.getProjectCallingPath();
		String sWorkspacePathPure = StringZZZ.leftback(sWorkspacePath, sProjectCallingPath);
		if(StringZZZ.isEmpty(sWorkspacePathPure)) {
			sWorkspacePathPure = sWorkspacePath;
			sReturn = sWorkspacePathPure;
		}else {
			sWorkspacePathPure = StringZZZ.stripFileSeparators(sWorkspacePathPure);
			
			String sProjectPath = AbstractProjectZZZ.computeRepoProjectPath(this.getEclipseProjectName(), this.getRepoProjectName());
			
			sReturn = FileEasyZZZ.joinFilePathNameForUrl(sWorkspacePathPure, sProjectPath);
			sReturn = JarEasyUtilZZZ.toFilePath(sReturn); //Slash in Backslash umwandeln, etc.
		}
		
		return sReturn;
	}
	
	@Override
	public String getRepoProjectPathTotalRunning() throws ExceptionZZZ {
		return this.computeRepoProjectPathTotalRunning();
	}
	
	//+++++++++++++++++++++++++++++++++++++++
	//### aus IProjectZZZ

	@Override
	public String getProjectCallingPath() throws ExceptionZZZ {
		return this.sProjectCallingPathTotal;
	}
	
	@Override
	public void setProjectCallingPath(String sCallingProjectPathTotal) throws ExceptionZZZ {
		this.sProjectCallingPathTotal = sCallingProjectPathTotal;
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

}
