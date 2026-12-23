package basic.zBasic.reflection.workspace;

import basic.zBasic.AbstractObjectZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;

public abstract class AbstractWorkspaceUseObjectZZZ<T> extends AbstractObjectZZZ<T> implements IWorkspaceProjectUserZZZ {
	private static final long serialVersionUID = 3281544481822731027L;
	protected String sEclipseProjectName=null;
	protected String sRepoProjectName=null;
	
	
	public AbstractWorkspaceUseObjectZZZ() throws ExceptionZZZ {
		super();
	}
	
	//#######################################################
	//### aus IEclipseProjectUserZZZ
	@Override
	public abstract String getEclipseProjectNameDefault() throws ExceptionZZZ;

	@Override
	public String getEclipseProjectName() throws ExceptionZZZ {
		if(StringZZZ.isEmpty(this.sEclipseProjectName)) {
			this.sEclipseProjectName = this.getEclipseProjectNameDefault();
		}
		return this.sEclipseProjectName;
	}

	@Override
	public void setEclipseProjectName(String sEclipseProjectName) throws ExceptionZZZ {
		this.sEclipseProjectName = sEclipseProjectName;
	}

	//### aus IRepoProjectUserZZZ
	@Override
	public abstract String getRepositoryProjectNameDefault() throws ExceptionZZZ;
		
	@Override
	public String getRepositoryProjectName() throws ExceptionZZZ {
		if(StringZZZ.isEmpty(this.sRepoProjectName)) {
			this.sRepoProjectName = this.getRepositoryProjectNameDefault();
		}
		return this.sRepoProjectName;
	}

	@Override
	public void setRepositoryProjectName(String sRepoProjectName) throws ExceptionZZZ {
		this.sRepoProjectName = sRepoProjectName;
	}
	
}
