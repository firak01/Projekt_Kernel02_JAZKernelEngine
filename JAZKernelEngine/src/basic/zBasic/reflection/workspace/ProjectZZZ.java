package basic.zBasic.reflection.workspace;

import basic.zBasic.ExceptionZZZ;

public class ProjectZZZ extends AbstractProjectZZZ implements IJazKernelEngineZZZ{

	public ProjectZZZ() throws ExceptionZZZ{
		super();
	}
	
	public ProjectZZZ(String sRepoProjectName, String sEclipseProjectName) throws ExceptionZZZ {
		super(sRepoProjectName,sEclipseProjectName);		
	}
	
	
	@Override
	public String getEclipseProjectNameDefault() throws ExceptionZZZ {
		return sECLIPSE_PROJECT_NAME;
	}

	@Override
	public String getRepositoryProjectNameDefault() throws ExceptionZZZ {
		return sREPO_PROJECT_NAME;
	}
}
