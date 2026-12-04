package basic.zBasic.reflection;

import basic.zBasic.AbstractObjectWithFlagZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeKernelZZZ;

public class ReflectTHECodeKernelObject4TestingExternalSubZZZ extends AbstractObjectWithFlagZZZ {
	//Konstruktor
	public ReflectTHECodeKernelObject4TestingExternalSubZZZ() throws ExceptionZZZ{
				super();				
	}

	
	public String makeClassMethodExternalCallingString() throws ExceptionZZZ {
		return ReflectCodeKernelZZZ.getClassMethodExternalCallingString();
	}	
	
	public String[] makeClassMethodExternalCallingStack() throws ExceptionZZZ {
		return ReflectCodeKernelZZZ.getCallingStackExternal();
	}
}
