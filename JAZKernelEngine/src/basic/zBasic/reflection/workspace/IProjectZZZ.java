package basic.zBasic.reflection.workspace;

import basic.zBasic.ExceptionZZZ;

public interface IProjectZZZ extends IEclipseProjectZZZ, IRepoProjectZZZ {
	
	public boolean isOnServer() throws ExceptionZZZ;
	public boolean isInJar() throws ExceptionZZZ;
	public boolean isInIDE() throws ExceptionZZZ;
	
	//Der Pfad zum aufrufenden Projekt
	public String getProjectCallingPath() throws ExceptionZZZ;
	public void setProjectCallingPath(String sCallingProjectPathTotal) throws ExceptionZZZ; 	
}
