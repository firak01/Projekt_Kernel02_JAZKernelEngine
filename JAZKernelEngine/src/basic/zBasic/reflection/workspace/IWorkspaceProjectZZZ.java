package basic.zBasic.reflection.workspace;

import basic.zBasic.ExceptionZZZ;

public interface IWorkspaceProjectZZZ extends IWorkspaceProjectUserZZZ{
	
	
	public IProjectZZZ createProject() throws ExceptionZZZ;	
	
	//... dito
	public String getRepoProjectPath() throws ExceptionZZZ;
	public String computeRepoProjectPath() throws ExceptionZZZ;
		
	public String getRepoProjectPathTotalRunning() throws ExceptionZZZ;
	public String computeRepoProjectPathTotalRunning() throws ExceptionZZZ;
}
