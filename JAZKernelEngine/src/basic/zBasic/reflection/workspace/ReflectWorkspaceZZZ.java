package basic.zBasic.reflection.workspace;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.IConstantZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.reflection.workspace.IEclipseProjectUserZZZ.SOURCEFOLDERTYPEZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zBasic.util.file.FileEasyZZZ;
import basic.zKernel.AbstractKernelLogZZZ;
import basic.zKernel.IKernelConfigZZZ;

public class ReflectWorkspaceZZZ implements IConstantZZZ {
	
	private ReflectWorkspaceZZZ(){
		//zum 'Verstecken" des Konstruktors
	}//only static Methods
	
	
	//################################################################
	/**
	 * Den verwendeten absoluten Dateipfad für die Klasse eines Objekts,
	 * innerhalb eines Workspace - Repository
	 * @param objProject
	 * @param enumSourceFolder
	 * @param obj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeFilePathAbsolut(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Object obj) throws ExceptionZZZ {
		String sReturn = null;
		main:{			
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
						
			sReturn = ReflectWorkspaceZZZ.computeFilePathAbsolut(objProject, enumSourceFolder, obj.getClass());
		}//end main:
		return sReturn;		
	}
	
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	/** Den verwendeten absoluten Dateipfad für eine Klasse,
	 *  innerhalb eines Workspace - Repository
	 *  
	 *  Ergebnis ist z.B.:
	 *  C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *		
	 * @param objProject
	 * @param enumSourceFolder
	 * @param classObj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeFilePathAbsolut(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Class classObj) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			if(classObj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Class-Object", iERROR_PARAMETER_MISSING, AbstractKernelLogZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
						
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
			

		    String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
		    if(StringZZZ.isEmpty(sRepoPath)) {
		    	ExceptionZZZ ez = new ExceptionZZZ("Repo Path not configured by environement ZZZ", iERROR_CONFIGURATION_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
		    
			String sProjectPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);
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

	//######################################################################
	
	/**
	  Berechnet die Verzeichnistiefe einer Datei im laufenden Workspace.
      relativ zum Projektverzeichnis.
    
      Die Verzeichnisse werden gezählt, nicht die Datei selbst.
      
     *Beispiel:
	 * 3 -- bei basic.zBasic.reflection;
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
	
	/** 
	 * Beispiel:
	 * 3 -- bei basic.zBasic.reflection;
	 * @param classObj
	 * @return
	 * @throws ExceptionZZZ
	 */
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
	
	//vormals aus AbstractKErnelConfig, bzw. AbstractProjectZZZ
	/*
	public static String computeRepositoryProjectPath(String sRepoProjektName, String sEclipseProjectName) throws ExceptionZZZ {
		String sReturn = FileEasyZZZ.joinFilePathNameForUrl(sRepoProjektName, sEclipseProjectName);
		sReturn = JarEasyUtilZZZ.toFilePath(sReturn); //Slash in Backslash umwandeln, etc.
		return sReturn;
	}*/
	
	public static String computeRepositoryProjectPath(String sRepoProjectName, String sEclipseProjectName) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			if(StringZZZ.isEmpty(sEclipseProjectName)) {
		    	ExceptionZZZ ez = new ExceptionZZZ("EclipseProjectName", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			if(StringZZZ.isEmpty(sRepoProjectName)) {
				sReturn = sEclipseProjectName;
			}else {
				sReturn = sRepoProjectName + FileEasyZZZ.sDIRECTORY_SEPARATOR + sEclipseProjectName;
			}
		}//end main:
		return sReturn;
	}
	
	public static String computeRepositoryProjectPathTotal(String sRepoProjectName, String sEclipseProjectName) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			if(StringZZZ.isEmpty(sEclipseProjectName)) {
		    	ExceptionZZZ ez = new ExceptionZZZ("EclipseProjectName", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			String sRepoProjectPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(sRepoProjectName, sEclipseProjectName);
			
			String sRepo = ReflectWorkspaceZZZ.readRepoPath();
			sReturn = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sRepoProjectPath;
		}//end main:
		return sReturn;
	}
	
	/** Berechnet die Tiefe eine "Projektpfades" unterhalb des Repos
	 * 
	 * z.B. Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
	 * hat eine Tiefe von 2
	 * 
	 * @param objProject
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static int computeRepositoryProjectPathDepth(IProjectZZZ objProject) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
		    
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);
		    if(StringZZZ.isEmpty(sProjectPath)) break main;
		    
		    iReturn = FileEasyZZZ.computeDirectoryDepth(sProjectPath);			
		}//end main:
		return iReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 * Z.B: Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
	 * 
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeRepositoryProjectPath(IProjectZZZ objProject) throws ExceptionZZZ{
		String sReturn = null;
		main:{
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,  ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
		    	
			
			//Hole den Gesamtstring
			//z.B.: C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
			String sRepoProjectPathTotal = ReflectWorkspaceZZZ.computeRepositoryProjectPathTotal(objProject); 
			if(StringZZZ.isEmpty(sRepoProjectPathTotal)) break main;
			
			String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
			if(StringZZZ.isEmpty(sRepoPath)) break main;
			
			String sRemaining = FileEasyZZZ.extract_path_behind_byDirectoryPath(sRepoProjectPathTotal, sRepoPath);
			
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
	
	
	/** Der Projektpfad und vorangestellt der absolute Repo Pfad
	 * 
	 * Z.B.
	 *  String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
   
   		Ergibt:
   		C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
	 * @param objProject
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeRepositoryProjectPathTotal(IProjectZZZ objProject) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
			
		    String sRepoProjectName = objProject.getRepositoryProjectName();
		    String sEclipseProjectName = objProject.getEclipseProjectName();
		    if(StringZZZ.isEmpty(sEclipseProjectName) || objProject.getEclipseProjectNameDefault().equals(sEclipseProjectName)){
		    	sReturn = objProject.getRepositoryProjectPathTotalRunning();
//		    }
		    	
		    //Der RepoProjectName kann leer sein!!!
//		    if(StringZZZ.isEmpty(sRepoProjectName) & objConfig.getRepoProjectNameDefault().equals(sRepoProjectName){
//		    	
		    }else {
		    	sReturn = ReflectWorkspaceZZZ.computeRepositoryProjectPathTotal(sRepoProjectName, sEclipseProjectName);
		    }
		    		
			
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
	/**
	 * z.B.: Projekt_Kernel02_JAZKernelEngine
	 * 
	 * @param objProject
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeRepositoryProjectName(IProjectZZZ objProject) throws ExceptionZZZ {
		String sReturn = null;
		main:{
			//Hole den Gesamtstring
			//z.B.: C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
			String sProjectPathTotal = ReflectWorkspaceZZZ.computeRepositoryProjectPathTotal(objProject);
			if(StringZZZ.isEmpty(sProjectPathTotal)) break main;
			
			String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
			if(StringZZZ.isEmpty(sRepoPath)) break main;
			
			sReturn = FileEasyZZZ.extract_directory_firstBehind_byDirectoryPath(sProjectPathTotal, sRepoPath);
		}//end main:
		return sReturn;		
	}
	
	
	
	/** Der Absolute Pfad einer .java Datei
	 * 
	 * z.B.:
	 * 
	 *  String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		 
	 * 
	 * @param objProject
	 * @param enumSourceFolder
	 * @param obj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeRepositoryFilePath(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Object obj) throws ExceptionZZZ {
		String sReturn = null;
		main:{			
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			sReturn = ReflectWorkspaceZZZ.computeRepositoryFilePath(objProject, enumSourceFolder, obj.getClass());
		}//end main:
		return sReturn;
	}
	
	/** Der Absolute Pfad einer .java Datei
	 * 
	 * z.B.:
	 * 
	 *  String sRepo = ReflectWorkspaceZZZ.readRepoPath();
		String sValueExpected = sRepo + "\\Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine\\test\\basic\\zBasic\\reflection\\ReflectWorkspaceZZZTest.java";
		 
	 * 
	 * @param objProject
	 * @param enumSourceFolder
	 * @param obj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeRepositoryFilePath(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Class classObj) throws ExceptionZZZ {
		String sReturn = null;
		main:{			
			if(classObj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Class-Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			sReturn = ReflectWorkspaceZZZ.computeFilePathAbsolut(objProject, enumSourceFolder, classObj);			
		}//end main:
		return sReturn;
	}
	
	/** Entspricht FileEasyZZZ.computeDirectoryOfExecution...
	 *
	 * z.B.:
	 * sValue='C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine'
	 * 
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeRepositoryProjectPathTotalRunning() throws ExceptionZZZ {
		String sReturn = null;
		
		//siehe auch
		sReturn = FileEasyZZZ.computeDirectoryOfExecutionAsString();
		
		//damit bleibt 1 Zeichen übrig sReturn = StringZZZ.stripFileSeparators(sReturn);
		//damit werden alle Zeichen entfernt
		sReturn = StringZZZ.trimFileSeparators(sReturn);
		return sReturn;
	}
	
	//##############################
	/**
	 * Berechnet die komplette Tiefe eines Workspaces OHNE den Repo Pfad
	 * Z.B.:
	 * 
	  //REPO:    C:\1fgl\repo\EclipseOxygen\
	  //PROJEKT: Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
		int iValue = ReflectWorkspaceZZZ.computeWorkspaceDepth(objConfigTest, this);			
		int iValueExpected = 6; //s. package oben: basic.zBasic.reflection + 2 für Projektpfad + 1 für den Ordner "test"
			
	 * @param objProject
	 * @param obj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static int computeWorkspaceDepth(IProjectZZZ objProject, Object obj) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			iReturn = ReflectWorkspaceZZZ.computeWorkspaceDepth(objProject, obj.getClass());
		}
		return iReturn;
	}
	
	/**
	 * Berechnet die komplette Tiefe eines Workspaces OHNE den Repo Pfad
	 * Z.B.:
	 * 
	  //REPO:    C:\1fgl\repo\EclipseOxygen\
	  //PROJEKT: Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
		int iValue = ReflectWorkspaceZZZ.computeWorkspaceDepth(objConfigTest, this);			
		int iValueExpected = 6; //s. package oben: basic.zBasic.reflection + 2 für Projektpfad + 1 für den Ordner "test"
			
	 * @param objProject
	 * @param obj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static int computeWorkspaceDepth(IProjectZZZ objProject, Class classObj) throws ExceptionZZZ {
		int iReturn = -1;
		main:{
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
				
			int iProjectPathDepth = ReflectWorkspaceZZZ.computeRepositoryProjectPathDepth(objProject); 		    
			int iPackageDepth = ReflectWorkspaceZZZ.computePackageDepth(classObj);
			
			iReturn = iPackageDepth + iProjectPathDepth +1; //+1 für den Ordner src / test / tryout
		}//end main:
		return iReturn;
	}
		
	//##############################
	/** Entspricht FileEasyZZZ.computeDirectoryOfExecution...
	 *  Abzüglich des Repository Pfads.
	 *
	 * z.B.:
	 * aus 'C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine'
	 * wird dann:
	 *      Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
	 * 
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeWorkspaceProjectPathRunning() throws ExceptionZZZ {
		String sReturn = null;
			
			//siehe auch
			String sDirectoryOfExecution = ReflectWorkspaceZZZ.computeRepositoryProjectPathTotalRunning();
			
			String sRepo = ReflectWorkspaceZZZ.readRepoPath();
			sReturn = FileEasyZZZ.extract_path_behind_byDirectoryPath(sDirectoryOfExecution, sRepo);
			//damit bleibt 1 Zeichen übrig... sReturn = StringZZZ.stripFileSeparators(sReturn);
			//damit werden alle Zeichen entfernt.
			sReturn = StringZZZ.trimFileSeparators(sReturn);
			
		return sReturn;
	}
	
	//##############################
	/** Entspricht FileEasyZZZ.computeDirectoryOfExecution...
	 *  Abzüglich des Repository Pfads.
	 *
	 * z.B.:
	 * aus 'C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine'
	 * wird dann:
	 *      Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
	 * 
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeWorkspaceProjectPathTotalRunning() throws ExceptionZZZ {
		String sReturn = null;
			
			//siehe auch
			String sDirectoryOfExecution = ReflectWorkspaceZZZ.computeRepositoryProjectPathTotalRunning();
			sReturn = sDirectoryOfExecution;
			
		return sReturn;
	}
	

	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Entspricht ggfs. dem Repo Path
	 *  z.B. 
	 *  C:\HIS-Workspace\1fgl\repo\EclipseOxygen
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspacePath(IProjectZZZ objProject) throws ExceptionZZZ{
		String sReturn = null;	
		main:{	
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
		    
			String sDirectoryOfExecution = FileEasyZZZ.computeDirectoryOfExecutionAsString(); //Z.B.: C:\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
			if(StringZZZ.isEmpty(sDirectoryOfExecution)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("No directory of Execution cumputable.", iERROR_RUNTIME,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}	
			
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);	//z.B.: Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine	   
		    if(StringZZZ.isEmpty(sProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object has no project path.", iERROR_CONFIGURATION_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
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
	 *  
	 *  Entspricht dem Repo ProjectPath
	 *  z.B. 
	 *  Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IProjectZZZ objProject) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
		    
		    String sRepoProjectPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);		   
		    if(StringZZZ.isEmpty(sRepoProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no project path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
		    }
		    
		    sReturn = sRepoProjectPath;
		}//end main:
		return sReturn;
	}
	
	//##############################################################################
	/**
	 Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Entspricht dem Repo ProjectPath
	 *  plus dem absoluten Repo Path voran
	 *  z.B.
	 *  Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine ==> 
	 *  C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine
	 *  
	 */
	public static String computeWorkspaceProjectPathTotal(IProjectZZZ objProject) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
		    String sWorkspacePath = ReflectWorkspaceZZZ.computeWorkspacePath(objProject);
		    if(StringZZZ.isEmpty(sWorkspacePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object has no workspace path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    String sProjectPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);		   
		    if(StringZZZ.isEmpty(sProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object has no project path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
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
	public static String computeWorkspaceFilePath(IProjectZZZ objProject, String sDirectory) throws ExceptionZZZ{
		String sReturn = null;	
		main:{				
		    String sWorkspacePath = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objProject);
		    if(StringZZZ.isEmpty(sWorkspacePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object has no workspace path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    //das baut src vor dem Pfad, 
		    String sWorkspaceProjectPath = FileEasyZZZ.joinFilePathNameForWorkspace(sWorkspacePath, sDirectory, true, null);  //relativ, ohne src vor dem Pfad
		    //String sWorkspaceProjectPath = FileEasyZZZ.joinFilePathName(sWorkspacePath, sDirectory, true, false); //relativ, MIT src vor dem Pfad
		    sReturn = sWorkspaceProjectPath;
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Der Pfad ist relativ, ohne Repo, Aber da wir schon Object und Sourcefolder mitgeben, halt damit.
	 *  
	 *  also z.B.:
	 *  "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
	 *  
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, String sDirectory) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
		    String sWorkspaceProjectPath = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objProject);
		    if(StringZZZ.isEmpty(sWorkspaceProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IKernelConfig - Object has no workspace project path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    	    
		   
    		String sSourceFolder = "";
    		if(objProject.isInJar() || objProject.isOnServer()) {
    			
    		}else {
    			if(enumSourceFolder!=null) {
	    			sSourceFolder = enumSourceFolder.name();
		    		if(StringZZZ.isEmpty(sSourceFolder)){							
		 			  	ExceptionZZZ ez = new ExceptionZZZ("class - Object has no source folder.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
		 				throw ez;								
		 			}
		    		sSourceFolder = sSourceFolder + FileEasyZZZ.sDIRECTORY_SEPARATOR;
    			}
    		}
		    
    		sReturn = sWorkspaceProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR
    				+ sSourceFolder 
    				+ sDirectory;
    		
		}//end main:
		return sReturn;
	}
	
	//##############################################################################
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Der Pfad ist relativ, ohne Repo, Aber da wir schon Object und Sourcefolder mitgeben, halt damit.
	 *  
	 *  also z.B.:
	 *  "Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine" ==>
	 *   Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *  
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IProjectZZZ objProject, Object obj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			sReturn = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objProject, enumSourceFolder, obj.getClass());
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Der Pfad ist relativ, ohne Repo, Aber da wir schon Object und Sourcefolder mitgeben, halt damit.
	 *  
	 *  also z.B.:
	 *  "Projekt_Kernel02_JAZKernelEngine\\JAZKernelEngine";
	 *  
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPath(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Class classObj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
		    String sWorkspaceProjectPath = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objProject);
		    if(StringZZZ.isEmpty(sWorkspaceProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object has no workspace project path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    	    
		    String sPackagePath = ReflectCodeZZZ.getPackagePath(classObj);
    		if(StringZZZ.isEmpty(sPackagePath)){							
 			  	ExceptionZZZ ez = new ExceptionZZZ("class - Object has no package path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
 				throw ez;								
 			}	
    		
    		String sClassFileName = ReflectCodeZZZ.getClassFileName(classObj);
    		if(StringZZZ.isEmpty(sClassFileName)){							
 			  	ExceptionZZZ ez = new ExceptionZZZ("class - Object has no class filename.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
 				throw ez;								
 			}	
    		
    		String sSourceFolder = enumSourceFolder.name();
    		if(StringZZZ.isEmpty(sSourceFolder)){							
 			  	ExceptionZZZ ez = new ExceptionZZZ("class - Object has no source folder.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
 				throw ez;								
 			}
		    
    		sReturn = sWorkspaceProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR
    				+ sSourceFolder + FileEasyZZZ.sDIRECTORY_SEPARATOR
    				+ sPackagePath + FileEasyZZZ.sDIRECTORY_SEPARATOR
    				+ sClassFileName;
    		
		}//end main:
		return sReturn;
	}
	
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Der Pfad ist absolut MIT Repo, und da wir schon Object und Sourcefolder mitgeben, halt damit auch.
	 *  
	 *  also z.B.:
	 * C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *  
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPathTotal(IProjectZZZ objProject, Object obj, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			sReturn = ReflectWorkspaceZZZ.computeWorkspaceProjectPathTotal(objProject, enumSourceFolder, obj.getClass());
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Der Pfad ist absolut MIT Repo, und da wir schon Object und Sourcefolder mitgeben, halt damit auch.
	 *  
	 *  also z.B.:
	 *  C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *  
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceProjectPathTotal(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Class classObj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{						
			sReturn = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objProject, enumSourceFolder, classObj);
    		String sRepo = ReflectWorkspaceZZZ.readRepoPath();
    		if(StringZZZ.isEmpty(sRepo)) {
    			break main;
    		}
    		
    		sReturn = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sReturn;
		}//end main:
		return sReturn;
	}
	

	//#############################################################################		
    //### Verzeichnis und Datei übergeben
	//##############################################################################
	//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	//Das ist dann z.B. auch eine Python .py Scriptdatei.
	//+++++++++++++++++++++++++++++++++++++++++++++
			
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceFilePath(IProjectZZZ objProject, String sDirectory, String sFilename) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
		    String sWorkspaceProjectPath = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, sDirectory);
		    String sFilepathTotal = FileEasyZZZ.joinFilePathName(sWorkspaceProjectPath, sFilename, true, null); //relativ, ohne src voranstellen
		    sReturn = sFilepathTotal;		    
		}//end main:
		return sReturn;
	}
		
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Pfad MIT Repo
	 *  Z.B.:
	 *  C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *  	
	 * @param objProject
	 * @param obj
	 * @param enumSourceFolder
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeWorkspaceFilePathTotal(IProjectZZZ objProject, String sDirectory, String sFilename) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
			sReturn  = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, null, sDirectory, sFilename);  
			
    		String sRepo = ReflectWorkspaceZZZ.readRepoPath();
    		if(StringZZZ.isEmpty(sRepo)) {
    			break main;
    		}
    		
    		sReturn = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sReturn;
		}//end main:
		return sReturn;
	}
	
	//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceFilePath(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, String sDirectory, String sFilename) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
		    String sWorkspaceProjectPath = ReflectWorkspaceZZZ.computeWorkspaceProjectPath(objProject, enumSourceFolder, sDirectory);
		    String sFilepathTotal = FileEasyZZZ.joinFilePathName(sWorkspaceProjectPath, sFilename, true, null); //relativ, ohne src vorweg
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
	public static String computeWorkspaceFilePathTotal(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, String sDirectory, String sFilename) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
		   sReturn = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, enumSourceFolder,  sDirectory, sFilename);	
		    
		    String sRepo = ReflectWorkspaceZZZ.readRepoPath();
    		if(StringZZZ.isEmpty(sRepo)) {
    			break main;
    		}
    		
    		sReturn = sRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sReturn;
		}//end main:
		return sReturn;
	}
	
	
	
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	
	
	
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Pfad MIT Repo
	 *  Z.B.:
	 *  C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *  	
	 * @param objConfig
	 * @param obj
	 * @param enumSourceFolder
	 * @return
	 * @throws ExceptionZZZ
	 */
//	public static String computeWorkspaceFilePathTotal(IKernelConfigZZZ objConfig, String sDirectory, String sFilename, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
//		String sReturn = null;	
//		main:{
//			if(obj==null) {
//				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
//				throw ez;
//			}
//			
//			//sReturn  = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objConfig, obj.getClass(), enumSourceFolder);  
//		}//end main:
//		return sReturn;
//	}
	
	//#############################################################################		
    //### Klasse und Objekt übergeben
	//##############################################################################
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Pfad ohne Repo
	 *  Z.B.:
	 *  Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\src\basic\zBasic\reflection\ReflectWorkspaceZZZ.java
	 *  	
	 * @param objProject
	 * @param enumSourceFolder
	 * @param obj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeWorkspaceFilePath(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Object obj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{			
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
						
		   sReturn = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, enumSourceFolder, obj.getClass());
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	  *  
	 *  Pfad ohne Repo
	 *  Z.B.:
	 *  Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\src\basic\zBasic\reflection\ReflectWorkspaceZZZ.java
	 *
	 * @param objProject
	 * @param enumSourceFolder
	 * @param classObj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeWorkspaceFilePath(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Class classObj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
			if(classObj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Class - Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }			
			
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
		    	 
		    //1. Den Workspace Projekt Pfad
		    String sWorkspaceProject = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);
		    if(StringZZZ.isEmpty(sWorkspaceProject)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object has no project path.", iERROR_CONFIGURATION_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    //Nun das Objekt
		    String sPackagePath = ReflectCodeZZZ.getClassFilePackagePath(classObj);
		    if(StringZZZ.isEmpty(sPackagePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("classObject has no package path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    sReturn = sWorkspaceProject + FileEasyZZZ.sDIRECTORY_SEPARATOR + enumSourceFolder.name() + FileEasyZZZ.sDIRECTORY_SEPARATOR + sPackagePath;  
		}//end main:
		return sReturn;
	}
	
	
	
	
	//+++++++++++++++++++++++++++++++++++++++++++++
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 *  
	 *  Pfad MIT Repo
	 *  Z.B.:
	 *  C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *  	
	 * @param objProject
	 * @param enumSourceFolder
	 * @param obj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeWorkspaceFilePathTotal(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Object obj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
			if(obj==null) {
				ExceptionZZZ ez = new ExceptionZZZ("Object", iERROR_PARAMETER_MISSING, ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
			}
			
			sReturn  = ReflectWorkspaceZZZ.computeWorkspaceFilePathTotal(objProject, enumSourceFolder, obj.getClass());  
		}//end main:
		return sReturn;
	}
	
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	  *  
	 *  Pfad MIT Repo
	 *  Z.B.:
	 *  C:\HIS-Workspace\1fgl\repo\EclipseOxygen\Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine\test\basic\zBasic\reflection\ReflectWorkspaceZZZTest.java
	 *
	 * @param objProject
	 * @param enumSourceFolder
	 * @param classObj
	 * @return
	 * @throws ExceptionZZZ
	 */
	public static String computeWorkspaceFilePathTotal(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, Class classObj) throws ExceptionZZZ{
		String sReturn = null;	
		main:{
			String sWorkspacePath = ReflectWorkspaceZZZ.computeWorkspaceFilePath(objProject, enumSourceFolder, classObj);
			if(StringZZZ.isEmpty(sWorkspacePath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("classObject has no workspace path.", iERROR_PROPERTY_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
			
		    String sRepoPath = ReflectWorkspaceZZZ.readRepoPath();
		    sReturn = sRepoPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sWorkspacePath;  
		}//end main:
		return sReturn;
	}
	
	//###############################################################
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace, hier als Route mit dem Verweis auf Elternverzeichnisse: \..
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceFileRoute(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, String sDirectory, String sFileNameIn) throws ExceptionZZZ{
		String sReturn = null;	
		main:{			
		    String sProjectPyzPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);		    
		    
		    String sDirectoryPyzSourceFolder = enumSourceFolder.name();
		    String sDirectoryPyzPathRelativ = sDirectory;
		    String sFileName = sFileNameIn;
		    		    
		    int iProjectPyzPathDepth = ReflectWorkspaceZZZ.computeRepositoryProjectPathDepth(objProject);
		    String sRouteToRepo = StringZZZ.repeat(FileEasyZZZ.sDIRECTORY_SEPARATOR + FileEasyZZZ.sDIRECTORY_PARENT,iProjectPyzPathDepth);
		    String sFileRoute = sRouteToRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPyzPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sDirectoryPyzSourceFolder + FileEasyZZZ.sDIRECTORY_SEPARATOR + sDirectoryPyzPathRelativ + FileEasyZZZ.sDIRECTORY_SEPARATOR + sFileName;
		    System.out.println("sFileRoute='" + sFileRoute + "'");
			
			
			sReturn = sFileRoute;
		}//end main:
		return sReturn;
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace, hier als Route mit dem Verweis auf Elternverzeichnisse: \..
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * @return
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceFileRouteTotal(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder, String sDirectory, String sFileNameIn) throws ExceptionZZZ{
		String sReturn = null;	
		main:{			
		    String sProjectPyzPath = ReflectWorkspaceZZZ.computeRepositoryProjectPath(objProject);		    
		    
		    String sDirectoryPyzSourceFolder = enumSourceFolder.name();
		    String sDirectoryPyzPathRelativ = sDirectory;
		    String sFileName = sFileNameIn;
		    
		    String sFileRoute = ReflectWorkspaceZZZ.computeWorkspaceFileRoute(objProject, enumSourceFolder, sDirectory, sFileNameIn);
		    
		    String sFilePathTotal = ReflectWorkspaceZZZ.computeWorkspaceProjectPathTotalRunning();
//		    int iProjectPyzPathDepth = ReflectWorkspaceZZZ.computeRepositoryProjectPathDepth(objProject);
//		    String sRouteToRepo = StringZZZ.repeat(FileEasyZZZ.sDIRECTORY_SEPARATOR + FileEasyZZZ.sDIRECTORY_PARENT,iProjectPyzPathDepth);
//		    sFilePathTotal = sFilePathTotal + sRouteToRepo + FileEasyZZZ.sDIRECTORY_SEPARATOR + sProjectPyzPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + sDirectoryPyzSourceFolder + FileEasyZZZ.sDIRECTORY_SEPARATOR + sDirectoryPyzPathRelativ + FileEasyZZZ.sDIRECTORY_SEPARATOR + sFileName;
//		    System.out.println("sFilePathTotal='" + sFilePathTotal + "'");
//			
		    String sFileRouteTotal = sFilePathTotal + sFileRoute;
			sReturn = sFileRouteTotal;
		}//end main:
		return sReturn;
	}
	
		
	
	//##################################################################################################
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace PLUS dem SourceFolder. (HIER Default)
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * 
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceSourceFolderPathTotal(IProjectZZZ objProject) throws ExceptionZZZ{
		return computeWorkspaceSourceFolderPathTotal(objProject, SOURCEFOLDERTYPEZZZ.src);
		
	}
	
	/** Der Pfad eines ZKernel-Projekts im Eclipse-Workspace PLUS dem SourceFolder.
	 *  Das wird aus einer KernelKonfiguration geholt.
	 *  
	 *  Merke: Java selbst hat keine Idee von einem Workspace;
	 * 
	 * @throws ExceptionZZZ
	 * @author Fritz Lindhauer, 22.06.2023, 21:02:40
	 */
	public static String computeWorkspaceSourceFolderPathTotal(IProjectZZZ objProject, SOURCEFOLDERTYPEZZZ enumSourceFolder) throws ExceptionZZZ{
		String sReturn = null;	
		main:{	
			if(objProject==null) {
		    	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object", iERROR_PARAMETER_MISSING,   ReflectWorkspaceZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;
		    }
			
			//Das ist ein Z-Kernel Konzept und funktioniert nur innerhalb der Entwicklungsumgebung
		    if(objProject.isInJar() || objProject.isOnServer()) break main;
		    
			String sProjectPath = ReflectWorkspaceZZZ.computeRepositoryProjectPathTotal(objProject);	//z.B.: Projekt_Kernel02_JAZKernelEngine\JAZKernelEngine	   
		    if(StringZZZ.isEmpty(sProjectPath)){							
			  	ExceptionZZZ ez = new ExceptionZZZ("IProjectZZZ - Object has no project path.", iERROR_CONFIGURATION_MISSING,   FileEasyZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
				throw ez;								
			}
		    
		    //Den SourceFolder anhängen
		    sReturn = sProjectPath + FileEasyZZZ.sDIRECTORY_SEPARATOR + enumSourceFolder.name();	   
		}//end main:
		return sReturn;
	}
	
	
	
	
	//#########################################################################################
	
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
