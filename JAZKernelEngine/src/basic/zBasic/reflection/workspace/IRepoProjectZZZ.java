package basic.zBasic.reflection.workspace;

import basic.zBasic.ExceptionZZZ;

public interface IRepoProjectZZZ {

	public String getRepoProjectNameDefault() throws ExceptionZZZ;
	public String getRepoProjectName() throws ExceptionZZZ;
	public void setRepoProjectName(String sRepoProjectName) throws ExceptionZZZ;
	
	//... dito
	public String getRepoProjectPath() throws ExceptionZZZ;
	public String computeRepoProjectPath() throws ExceptionZZZ;
		
	public String getRepoProjectPathTotalRunning() throws ExceptionZZZ;
	public String computeRepoProjectPathTotalRunning() throws ExceptionZZZ;
}
