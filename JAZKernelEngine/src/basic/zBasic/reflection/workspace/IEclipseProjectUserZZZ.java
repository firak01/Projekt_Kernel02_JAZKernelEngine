package basic.zBasic.reflection.workspace;

import basic.zBasic.ExceptionZZZ;

public interface IEclipseProjectUserZZZ {
	public enum SOURCEFOLDERTYPEZZZ {
	    src,
	    test,
	    tryout
	}

	public String getEclipseProjectNameDefault() throws ExceptionZZZ;
	public String getEclipseProjectName() throws ExceptionZZZ;
	public void setEclipseProjectName(String sEclipseProjectName) throws ExceptionZZZ;

}
