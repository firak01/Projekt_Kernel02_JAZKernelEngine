package basic.zBasic.reflection;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.IConstantZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import basic.zKernel.AbstractKernelLogZZZ;
import basic.zKernel.IKernelConfigZZZ;

public class ReflectWorkspaceZZZ implements IConstantZZZ, IReflectWorkspaceZZZ {
	
	private ReflectWorkspaceZZZ(){
		//zum 'Verstecken" des Konstruktors
	}//only static Methods
	
	
	/**
	 * Den verwendeten absoluten Dateipfad für die Klasse eines Objekts,
	 * innerhalb eines Workspace - Repository
	 * @param objConfig
	 * @param obj
	 * @param enumSourceFolder
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeFilePathAbsolut(IKernelConfigZZZ objConfig, Object obj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ {
		String sReturn = null;
		main:{			
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
						
			sReturn = ReflectWorkspaceZZZ.computeFilePathAbsolut(objConfig, obj.getClass(), enumSourceFolder);
		}//end main:
		return sReturn;		
	}
	
	/** Den verwendeten absoluten Dateipfad für eine Klasse,
	 *  innerhalb eines Workspace - Repository
	 *  
	 *  Ergebnis ist z.B.:
	 *  C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *		
	 * @param objConfig
	 * @param classObj
	 * @param enumSourceFolder
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeFilePathAbsolut(IKernelConfigZZZ objConfig, Class classObj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			if(classObj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Class-Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
						
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objConfig.isInJar() || objConfig.isOnServer()) break main;
			

		    String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
		    if(StringZZZ.isEmpty(sRepoPath)) {
		    	ExceptionZZZ ez = new ExceptionZZZ("Repo Path not configured by environement ZZZ", iERROR_CONFIGURATION_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
		    
			String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfig);
			if(StringZZZ.isEmpty(sProjectPath)) {
		    	ExceptionZZZ ez = new ExceptionZZZ("Project Path not configured by environement ZZZ", iERROR_CONFIGURATION_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
									
			String sClassFilePackagePath = ReflectCodeZZZ.getClassFilePackagePath(classObj);
			
			String sSourceFolder = enumSourceFolder.name();
				
		    sReturn = sRepoPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sSourceFolder +  FileEasyZZZ.sDIRECTORY_SEPARATOR + sClassFilePackagePath;			
		}//end main:
		return sReturn;		
	}
	
	
	
	/*
	  Berechnet die Verzeichnistiefe einer Datei im laufenden Workspace.
      relativ zum Projektverzeichnis.
    
      Die Verzeichnisse werden gezählt, nicht die Datei selbst.
	 */
	public static int computePackageDepth(Object obj) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			iReturn = ReflectWorkspaceZZZ.computePackageDepth(obj.getClass());
		}
		return iReturn;
	}
	
	public static int computePackageDepth(Class classObj) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(classObj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Class-Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			String sPackagePath = ReflectCodeZZZ.getPackagePath(classObj);
			int iDirectoryDept = FileEasyZZZ.computeDirectoryDepth(sPackagePath);
			iReturn = iDirectoryDept;
		}
		return iReturn;
	}
	
	
	//##############################
	
	public static int computeProjectDepth(IKernelConfigZZZ objConfig) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objConfig.isInJar() || objConfig.isOnServer()) break main;
		    
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfig);
		    if(StringZZZ.isEmpty(sProjectPath)) break main;
		    
		    iReturn = FileEasyZZZ.computeDirectoryDepth(sProjectPath);			
		}//end main:
		return iReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeProjectPath(IKernelConfigZZZ objConfig) throws ExceptionZZZ{
		String sReturn = null;
		main:{
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objConfig.isInJar() || objConfig.isOnServer()) break main;
		    	
			
			//Hole den Gesamtstring
			//z.B.: C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
			String sProjectPathTotal = ReflectWorkspaceZZZ.computeProjectPathTotal(objConfig); 
			if(StringZZZ.isEmpty(sProjectPathTotal)) break main;
			
			String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
			if(StringZZZ.isEmpty(sRepoPath)) break main;
			
			String sRemaining = FileEasyZZZ.extract_path_behind_byDirectoryPath(sProjectPathTotal, sRepoPath);
			
			//Am Trennzeichen aufteilen
			String[] saPart = StringZZZ.explode(sRemaining, FileEasyZZZ.sDIRECTORY_SEPARATOR);

			//Den zusammengesetzten Pfad der übrigen Pfadelemente zurückgeben. 
			//Aber wenn src, test, tryout als Pfadteil erscheint ist der Projektpfad komplett
			sReturn = ""; 
			if(saPart.length >= 1) {
				int iCount=0;
				
				for(String sPart : saPart) {
					if(sPart.equals("src") | sPart.equals("tryout") | sPart.equals("test")) break main;
				     
	                if(iCount>=1) {
	                    sReturn = sReturn + "\\" + sPart;
	                }else {
	                    sReturn = sPart;
	                }                  
	                iCount++;					
				}
			}
		}//end main:
		return sReturn;
	}
	
	
	public static String computeProjectPathTotal(IKernelConfigZZZ objConfig) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objConfig.isInJar() || objConfig.isOnServer()) break main;
				 
			sReturn = objConfig.getProjectPathTotal();
		}//end main:
		return sReturn;
	}
	
	/**Merke: Das benötigt Zugriff auf Plugins, also unbedingt in ein eigenständiges Projekt auslagern,
	 *        in das man dann diese Plugins einbinden kann.
	 * 
	 *  if no editor is open
	 * @return
	 * @author Fritz Lindhauer, 22.06.2023, 19:45:08
	 */
//	public static String getCurrentProjectName() {
//		IViewPart [] parts =
//			      MyPlugin.getDefault().getWorkbench().getActiveWorkbenchWindow().getActivePage().getViews();
//			    IProject activeProject = null;
//
//			    for(int i=0;i<parts.length;i++)
//			    {
//			        if(parts[i] instanceof ResourceNavigator)
//			        {
//			            ResourceNavigator navigator = (ResourceNavigator)parts[i];
//			            StructuredSelection sel   =
//			              (StructuredSelection)navigator.getTreeViewer().getSelection();
//			            IResource resource = (IResource)sel.getFirstElement();
//			            activeProject = resource.getProject();
//			            break;
//			        }
//			    }
//			    String activeProjectName = activeProject .getName();
//	}
	
	//##############################
	public static String computeRepoProjectName(IKernelConfigZZZ objConfig) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			//Hole den Gesamtstring
			//z.B.: C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
			String sProjectPathTotal = ReflectWorkspaceZZZ.computeProjectPathTotal(objConfig);
			if(StringZZZ.isEmpty(sProjectPathTotal)) break main;
			
			String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
			if(StringZZZ.isEmpty(sRepoPath)) break main;
			
			sReturn = FileEasyZZZ.extract_directory_firstBehind_byDirectoryPath(sProjectPathTotal, sRepoPath);
		}//end main:
		return sReturn;		
	}
	
	public static String computeRepoFilePath(IKernelConfigZZZ objConfig, Object obj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ {
		String sReturn = null;
		main:{			
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			sReturn = ReflectWorkspaceZZZ.computeRepoFilePath(objConfig, obj.getClass(), enumSourceFolder);
		}//end main:
		return sReturn;
	}
	
	public static String computeRepoFilePath(IKernelConfigZZZ objConfig, Class classObj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ {
		String sReturn = null;
		main:{			
			if(classObj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Class-Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			sReturn = ReflectWorkspaceZZZ.computeFilePathAbsolut(objConfig, classObj, enumSourceFolder);			
		}//end main:
		return sReturn;
	}
	
	//##############################
	public static int computeWorkspaceDepth(IKernelConfigZZZ objConfig, Object obj) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			iReturn = ReflectWorkspaceZZZ.computeWorkspaceDepth(objConfig, obj.getClass());
		}
		return iReturn;
	}
	
	public static int computeWorkspaceDepth(IKernelConfigZZZ objConfig, Class classObj) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objConfig.isInJar() || objConfig.isOnServer()) break main;
				
			int iProjectPathDepth = ReflectWorkspaceZZZ.computeProjectDepth(objConfig); 		    
			int iPackageDepth = ReflectWorkspaceZZZ.computePackageDepth(classObj);
			
			iReturn = iPackageDepth + iProjectPathDepth+1; //+1 für den Ordner src / test / tryout
		}//end main:
		return iReturn;
	}
	
	
	//##############################
	public static String computeWorkspaceProjectPathRunning() throws ExceptionZZZ {
		String sReturn = null;
//		try {
			//Das verwendet Slashe ... ist fuer den WorkspacePath ggfs. nicht gut.
//			URL workspaceURL = new File(FileEasyZZZ.sDIRECTORY_CURRENT).toURI().toURL();
//			sReturn = workspaceURL.getPath();
			
			//siehe auch
			sReturn = FileEasyZZZ.computeDirectoryOfExecutionAsString();
			//String sTest2 = FileEasyZZZ.getDirectoryOfSystemClassloaderAsString();
			
//			String userDir = System.getProperty("user.dir");
//			Path path = Paths.get(userDir);
//			String project = path.toString();
			
			sReturn = StringZZZ.stripFileSeparators(sReturn);
//		} catch (MalformedURLException e) {
//			ExceptionZZZ ez  = new ExceptionZZZ("MalformedURLException: " + e.getMessage(), iERROR_PARAMETER_VALUE, FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
//			throw ez;
//		}
		return sReturn;
	}
	

	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspacePath(IKernelConfigZZZ objConfig) throws ExceptionZZZ{
		String sReturn = null;	
		main:{	
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objConfig.isInJar() || objConfig.isOnServer()) break main;
		    
			String sDirectoryOfExecution = FileEasyZZZ.computeDirectoryOfExecutionAsString(); //Z.B.: C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
			if(StringZZZ.isEmpty(sDirectoryOfExecution)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("No directory of Execution cumputable.", iERROR_RUNTIME,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}	
			
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfig);	//z.B.: Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine	   
		    if(StringZZZ.isEmpty(sProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no project path.", iERROR_CONFIGURATION_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    //Die Anzahl der Verzeichnisse zurückgehen.
		    int iProjectPathDepth = FileEasyZZZ.computeDirectoryDepth(sProjectPath);
		    sReturn = FileEasyZZZ.getDirectoryPathParent(sDirectoryOfExecution, iProjectPathDepth);		   
		}//end main:
		return sReturn;
	}
	
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IKernelConfigZZZ objConfig) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
		    String sWorkspacePath = ReflectWorkspaceZZZ.computeWorkspacePath(objConfig);
		    if(StringZZZ.isEmpty(sWorkspacePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no workspace path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfig);		   
		    if(StringZZZ.isEmpty(sProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no project path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    		    
		    String sWorkspaceProjectPath = FileEasyZZZ.joinFilePathName(sWorkspacePath, sProjectPath);
		    sReturn = sWorkspaceProjectPath;
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IKernelConfigZZZ objConfig, String sDirectory) throws ExceptionZZZ{
		String sReturn = null;	
		main:{				
		    String sWorkspacePath = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objConfig);
		    if(StringZZZ.isEmpty(sWorkspacePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no workspace path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    String sWorkspaceProjectPath = FileEasyZZZ.joinFilePathNameForWorkspace(sWorkspacePath, sDirectory);
		    sReturn = sWorkspaceProjectPath;
		}//end main:
		return sReturn;
	}
	
	//##############################################################################
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IKernelConfigZZZ objConfig, Object obj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			sReturn = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objConfig, obj.getClass());
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IKernelConfigZZZ objConfig, Class classObj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
		    String sWorkspaceProjectPath = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objConfig);
		    if(StringZZZ.isEmpty(sWorkspaceProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no workspace project path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    //Vom WorkspaceProjectPath nun das Projekt abziehen
		    String sProjectPath = ReflectWorkspaceZZZ.computeProjectPath(objConfig);		   
		    if(StringZZZ.isEmpty(sProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no project path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    int iDirectoryDepth = FileEasyZZZ.computeDirectoryDepth(sProjectPath);
		    String sWorkspacePath = FileEasyZZZ.getDirectoryPathParent(sWorkspaceProjectPath, iDirectoryDepth);
		    if(StringZZZ.isEmpty(sWorkspacePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no workspace path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    //nun vom classObj das neue Projektverzeichnis draufrechnen
		    String sWorkspacePathFromClass = ReflectWorkspaceZZZ.computeWorkspacePath(objConfig, classObj);
			if(StringZZZ.isEmpty(sWorkspacePathFromClass)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("classObject has no workspace path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
			
			String sProjectPathFromClass = ReflectWorkspaceZZZ.computeProjectPath(objConfig);		   
		    if(StringZZZ.isEmpty(sProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no project path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		  		    		    
		    String sWorkspaceProjectPathFromClass = FileEasyZZZ.joinFilePathName(sWorkspacePathFromClass, sProjectPathFromClass);
		    sReturn = sWorkspaceProjectPath;
		}//end main:
		return sReturn;
	}
	
	
	//##############################################################################
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspacePath(IKernelConfigZZZ objConfig, String sDirectory, String sFilename) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
		    String sWorkspaceProjectPath = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objConfig, sDirectory);
		    String sFilepathTotal = FileEasyZZZ.joinFilePathName(sWorkspaceProjectPath, sFilename);
		    sReturn = sFilepathTotal;		    
		}//end main:
		return sReturn;
	}
	
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspacePath(IKernelConfigZZZ objConfig, Object obj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
		String sReturn = null;	
		main:{			
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
						
		   sReturn = ReflectWorkspaceZZZ.computeWorkspacePath(objConfig, obj.getClass(), enumSourceFolder);
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspacePath(IKernelConfigZZZ objConfig, Class classObj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
			if(classObj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Class - Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			if(objConfig==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }			
			
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objConfig.isInJar() || objConfig.isOnServer()) break main;
		    	 
		    //1. Den Workspace Projekt Pfad
		    String sWorkspaceProject = ReflectWorkspaceZZZ.computeProjectPath(objConfig);
		    if(StringZZZ.isEmpty(sWorkspaceProject)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no project path.", iERROR_CONFIGURATION_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    //Nun das Objekt
		    String sPackagePath = ReflectCodeZZZ.getClassFilePackagePath(classObj);
		    if(StringZZZ.isEmpty(sPackagePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("classObject has no package path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    sReturn = sWorkspaceProject + FileEasyZZZ.sDIRECTORY_SEPARATOR + enumSourceFolder.name() + FileEasyZZZ.sDIRECTORY_SEPARATOR + sPackagePath;  
		}//end main:
		return sReturn;
	}
	
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceFilePath(IKernelConfigZZZ objConfig, Object obj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			sReturn  = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objConfig, obj.getClass(), enumSourceFolder);  
		}//end main:
		return sReturn;
	}
	
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceFilePath(IKernelConfigZZZ objConfig, Class classObj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
			String sWorkspacePath = ReflectWorkspaceZZZ.computeWorkspacePath(objConfig, classObj, enumSourceFolder);
			if(StringZZZ.isEmpty(sWorkspacePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("classObject has no workspace path.", iERROR_PROPERTY_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
			
		    String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
		    sReturn = sRepoPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sWorkspacePath;  
		}//end main:
		return sReturn;
	}
	
	
	//##################################################################################################
	
	
	/** Die Umgebungsvariablen werden beim Eclipse Start gesetzt
	 *  s. Project Tool_DevEclipseStarter
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String readRepoPath() throws ExceptionZZZ {
		String sReturn = null;
		main:{
			sReturn = System.getenv("sRLZZZ");
		}//end main:
		return sReturn;
		
	}
	
}
