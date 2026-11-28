package basic.zBasic.reflection;

import basic.zBasic.AbstractObjectReflectableZZZ;
import basic.zBasic.ExceptionZZZ;
import basic.zBasic.IObjectReflectableImplementerZZZ;

public class ReflectTHECodeKernelObject4TestingSubZZZ extends AbstractObjectReflectableZZZ implements IObjectReflectableImplementerZZZ{
	//Konsturktor
	public ReflectTHECodeKernelObject4TestingSubZZZ() throws ExceptionZZZ{
				super();
				this.makeReflectableInitialization();
	}

	@Override
	public boolean makeReflectableInitialization() throws ExceptionZZZ {
		return this.initClassMethodCallingString();
	}	
}
