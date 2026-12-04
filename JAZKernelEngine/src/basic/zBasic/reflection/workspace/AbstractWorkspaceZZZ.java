package basic.zBasic.reflection.workspace;

import java.util.HashMap;
import java.util.Map;

import basic.zBasic.ExceptionZZZ;

public abstract class AbstractWorkspaceZZZ implements IWorkspaceZZZ {
	protected Map<String, IProjectZZZ>hmProject=null;
	
	@Override
	public Map<String,IProjectZZZ> getProjectMap() throws ExceptionZZZ {
		if(this.hmProject==null) {
			this.hmProject=new HashMap<String,IProjectZZZ>();			
		}
		return this.hmProject;		
	}
	
	@Override
	public void setProjectMap(Map<String,IProjectZZZ>hmProject) throws ExceptionZZZ {
		this.hmProject = hmProject;
	}
}
