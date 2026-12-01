package basic.zBasic.config;

import basic.zBasic.ExceptionZZZ;

public interface IConfigProjectZZZ {
	//Das jeweils eigenen Eclipse Projekt. Merke: normalerweise private Konstante  .sECLIPSE_PROJECT_NAME
	public String getEclipseProjectNameDefault() throws ExceptionZZZ;	
	public String getEclipseProjectName() throws ExceptionZZZ; 
	public void setEclipseProjectName(String sEclipseProjectName) throws ExceptionZZZ;

	//Der Pfad zum Projekt im Repository. Merke: normalerweise private Konstante .sREPO_PROJECT_NAME
	public String getRepoProjectNameDefault() throws ExceptionZZZ;
	public String getRepoProjectName() throws ExceptionZZZ;  	
	public void setRepoProjectName(String sRepoProjectName) throws ExceptionZZZ;
	
	//Der Pfad zum aufrufenden Projekt
	public String getProjectCallingPath() throws ExceptionZZZ;
	public void setProjectCallingPath(String sCallingProjectPathTotal) throws ExceptionZZZ; 
		
}
