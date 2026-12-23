package basic.zBasic.reflection.workspace;

import basic.zBasic.ExceptionZZZ;

public interface IWorkspaceProjectZZZ extends IWorkspaceProjectUserZZZ{
	
	
	public IProjectZZZ createProject() throws ExceptionZZZ;	
	
	//... dito
	public String getRepositoryProjectPath() throws ExceptionZZZ;
	public String computeRepositoryProjectPath() throws ExceptionZZZ;
		
	public String getRepositoryProjectPathTotalRunning() throws ExceptionZZZ;
	public String computeRepositoryProjectPathTotalRunning() throws ExceptionZZZ;
}
