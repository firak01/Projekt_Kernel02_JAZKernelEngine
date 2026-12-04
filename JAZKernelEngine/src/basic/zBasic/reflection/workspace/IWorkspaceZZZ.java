package basic.zBasic.reflection.workspace;

import java.util.Map;

import basic.zBasic.ExceptionZZZ;

public interface IWorkspaceZZZ {
	
	public Map<String, IProjectZZZ>getProjectMap() throws ExceptionZZZ;
	public void setProjectMap(Map<String,IProjectZZZ>hmProject) throws ExceptionZZZ;
	
	public void addProject() throws ExceptionZZZ;
	public IProjectZZZ getProject(String sProjectName) throws ExceptionZZZ;
	
}
