package basic.zBasic.util.console.thread;

import java.util.HashMap;

import basic.zBasic.ExceptionZZZ;
import basic.zBasic.reflection.code.ReflectCodeZZZ;
import basic.zBasic.util.abstractArray.ArrayUtilZZZ;
import basic.zBasic.util.abstractEnum.IEnumSetMappedStatusLocalZZZ;
import basic.zBasic.util.abstractList.HashMapUtilZZZ;
import basic.zBasic.util.abstractList.HashMapZZZ;
import basic.zBasic.util.abstractList.MapUtilZZZ;
import basic.zBasic.util.datatype.string.StringZZZ;
import basic.zKernel.flag.IFlagZEnabledZZZ;
import basic.zKernel.status.EventObjectStatusLocalZZZ;
import basic.zKernel.status.IEventObjectStatusBasicZZZ;
import basic.zKernel.status.IEventObjectStatusLocalZZZ;
import custom.zKernel.Log;
import debug.zBasic.util.console.thread.multi.menu02.AbstractThreadWithStatusLocalOnStatusLocalListeningZZZ;
import debug.zBasic.util.console.thread.multi.menu02.IThreadWithStatusLocalEnabledZZZ;
import debug.zBasic.util.console.thread.multi.menu03.IConsoleControllerEnabledZZZ;
import debug.zBasic.util.console.thread.multi.menu03.IConsoleServiceThreadEnabledZZZ;
import debug.zBasic.util.console.thread.multi.menu03.IMenuPointZZZ;

/** Klasse zur Eingabe von Befehlen an der Konsole.
 *  Es wird dann in einer Schleife eine andere Klasse ausgeführt.
 *  
 *  Ausgelegt als Singleton.
 *  
 * 
 * @author Fritz Lindhauer, 16.10.2022, 08:01:04
 * 
 */
public abstract class AbstractConsoleControllerZZZ<T> extends AbstractThreadWithStatusLocalOnStatusLocalListeningZZZ<T> implements IConsoleControllerZZZ, IConsoleControlableZZZ, IConsoleControllerEnabledZZZ {
	private static final long serialVersionUID = 303154337707751073L;

	protected volatile static IConsoleControllerZZZ objConsole = null;  //muss static sein, wg. getInstance()!!!
	
	private IKeyPressThreadZZZ objThreadKeyPress=null;
	private IConsoleServiceZZZ objConsoleUserStarter = null;
	private IMenuPointZZZ      objMenuPoint = null;

	
	//Zur dynmischen Verwaltung von globalen Variablen, die in einem Thread für den anderen Thread gedacht sind
	//To ensure that updates to variables propagate predictably to other threads, we should apply the volatile modifier to those variables:
	private volatile HashMapZZZ<String,Object> hmVariable = null;

	
	
	/**Konstruktor ist private, wg. Singleton
	 */
	protected AbstractConsoleControllerZZZ() throws ExceptionZZZ {		
		super();
		ConsoleMain_();
	}
	//Merke: das geht static nicht abstract public abstract IConsoleZZZ getInstance();
	
	
	
	private boolean ConsoleMain_() {
		boolean bReturn = false;
		main:{
			
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	//### GETTER / SETTER #######

	@Override
	public IConsoleServiceZZZ getConsoleServiceObject() {
		return this.objConsoleUserStarter;
	}

	@Override
	public void setConsoleServiceObject(IConsoleServiceZZZ objConsoleUser) {
		this.objConsoleUserStarter = objConsoleUser;
	}

	@Override
	public IKeyPressThreadZZZ getKeyPressThread() throws ExceptionZZZ {
		if(this.objThreadKeyPress==null) {
			long lSleepTime = this.getSleepTime();
			this.objThreadKeyPress = new KeyPressThreadDefaultZZZ(this, lSleepTime);		
		}
		return this.objThreadKeyPress;
	}

	@Override
	public void setKeyPressThread(IKeyPressThreadZZZ objKeyPressThread)  throws ExceptionZZZ {
		this.objThreadKeyPress = objKeyPressThread;
	}
	
	@Override
	public IMenuPointZZZ getMenuPoint() throws ExceptionZZZ {
		return this.objMenuPoint;
	}

	@Override
	public void setMenuPoint(IMenuPointZZZ objMenuPoint) throws ExceptionZZZ {
		this.objMenuPoint = objMenuPoint;
	}	
	
	
	//### aus IThreadEnabledZZZ
	@Override
	public boolean start() {
		boolean bReturn = false;
		main:{			
	        try {
	        	this.setStatusLocal(IThreadWithStatusLocalEnabledZZZ.STATUSLOCAL.ISSTARTING, true);

	        	
	        	final IKeyPressThreadZZZ objThreadKeyPress = this.getKeyPressThread();
	        	if(objThreadKeyPress!=null) {
	        		Thread t1 = new Thread((Runnable) objThreadKeyPress);
	        		t1.start();
	        	}else {
	        		ExceptionZZZ ez = new ExceptionZZZ("No KeyPressThread provided", iERROR_PROPERTY_MISSING, StringZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
					throw ez;
	        	}
	        	this.setStatusLocal(IThreadWithStatusLocalEnabledZZZ.STATUSLOCAL.ISSTARTED, true);
	        	this.setStatusLocal(IThreadWithStatusLocalEnabledZZZ.STATUSLOCAL.ISSTARTING, false);

	        	
//	            final IConsoleZZZ objThreadConsole = this.getConsoleThread();	  
//	            if(objThreadConsole!=null) {
//			        Thread t2 = new Thread((Runnable) objThreadConsole);
//			        t2.start();
//	            }else {
//	        		ExceptionZZZ ez = new ExceptionZZZ("No ConsoleThread provided", iERROR_PROPERTY_MISSING, StringZZZ.class.getName(), ReflectCodeZZZ.getMethodCurrentName());
//					throw ez;
//	        	}
	         
	        } catch (Exception e)        {
	            e.printStackTrace();
	        }
			
		}//end main:
		return bReturn;		
	}
	
	
	
	
	@Override
	public synchronized boolean isInputAllFinished() throws ExceptionZZZ {
		return this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISINPUTALLFINISHED);
	}
	
	@Override
	public synchronized void isInputAllFinished(boolean bInputFinished)  throws ExceptionZZZ{
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISINPUTALLFINISHED, bInputFinished);
	}

	@Override
	public boolean isKeyPressThreadFinished() throws ExceptionZZZ {
		return this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADFINISHED);
	}

	@Override
	public void isKeyPressThreadFinished(boolean bInputFinished)  throws ExceptionZZZ{
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADFINISHED, bInputFinished);
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADRUNNING,!bInputFinished);	
	}
	
	
	@Override
	public boolean isKeyPressThreadStopped() throws ExceptionZZZ {
		return this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADFINISHED);
	}
	
	@Override
	public void isKeyPressThreadStopped(boolean bInputStopped)  throws ExceptionZZZ{
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADSTOPPED, bInputStopped);
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADRUNNING,!bInputStopped);
	}
	
	
	@Override
	public boolean isKeyPressThreadRunning()  throws ExceptionZZZ{		
		return this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADRUNNING);
	}
	
	@Override
	public void isKeyPressThreadRunning(boolean bInputRunning)  throws ExceptionZZZ{
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADRUNNING, bInputRunning);
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADFINISHED, !bInputRunning);
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADSTOPPED, !bInputRunning);
	}
		
	@Override
	public boolean isConsoleUserThreadRunning() throws ExceptionZZZ {
		return this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADRUNNING);
	}

	@Override
	public void isConsoleUserThreadRunning(boolean bConsoleUserThreadRunning)  throws ExceptionZZZ{
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADRUNNING, bConsoleUserThreadRunning);
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADFINISHED, !bConsoleUserThreadRunning);
	}
	
	@Override
	public boolean isConsoleUserThreadFinished() throws ExceptionZZZ {
		return this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADFINISHED);
	}

	@Override
	public void isConsoleUserThreadFinished(boolean bConsoleUserThreadFinished) throws ExceptionZZZ {
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADFINISHED, bConsoleUserThreadFinished);
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADRUNNING, !bConsoleUserThreadFinished);
	}
	
	//+++ Wird bei jedem neuen Menüpunkt ausgeführt...
	@Override
	public boolean resetStatus() throws ExceptionZZZ{
		boolean bReturn = false;
		main:{
			this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISTHREAD_STOPPED, false);
						
			bReturn = true;
		}
		return bReturn;
	}
	
	
	//### aus IVariableHashMapUserZZZ
	@Override
	public HashMapZZZ<String,Object> getVariableHashMap() throws ExceptionZZZ {
		if(this.hmVariable==null) {
			this.hmVariable = new HashMapZZZ<String,Object>();
		}
		return this.hmVariable;
	}
	
	@Override
	public void setVariableHashMap(HashMapZZZ<String,Object> hmVariable) throws ExceptionZZZ{
		this.hmVariable = hmVariable;
	}
	
	
	@Override
	public void addVariableHashMap(HashMapZZZ<String,Object> hmVariable) throws ExceptionZZZ {
		HashMapZZZ<String,Object> hmOld = this.hmVariable;
		HashMap<String, Object> hmTemp = HashMapUtilZZZ.mergeMaps_LastKeyRemains(hmOld, hmVariable);
		this.hmVariable = MapUtilZZZ.toHashMapZZZ(hmTemp);
	}
	
	
	
	
	//### aus IConsoleControlableZZZ
	public boolean quit() throws ExceptionZZZ {
		System.out.println("ConsoleController Beenden");		                					                    
        this.isKeyPressThreadFinished(true);
        return this.requestQuit(true); 
	}

	@Override
	public boolean requestQuit(boolean bQuit) throws ExceptionZZZ {		
		//Das wirft an registrierte Objekte einen Event: .offerStatusLocal(IThreadWithStatusLocalEnabledZZZ.STATUSLOCAL.ISSTOPPED,true);
		this.setStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISQUITTED, bQuit);
		return true;
	}
		
	@Override
	public boolean isQuitted() throws ExceptionZZZ {		
		return this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISQUITTED);
	}
	
	@Override
	public void isQuitted(boolean bQuit) throws ExceptionZZZ {		
		this.requestQuit(bQuit);
	}
	
	
	//##### Auf Events hören, ist jetzt um QUIT ergänzt
	/* (non-Javadoc)
	 * @see debug.zBasic.util.console.thread.multi.menu02.AbstractThreadWithStatusLocalOnStatusLocalListeningZZZ#reactOnStatusLocalEvent(basic.zKernel.status.IEventObjectStatusLocalZZZ)
	 */
	@Override
	public boolean reactOnStatusLocalEvent(IEventObjectStatusLocalZZZ eventStatusLocal) throws ExceptionZZZ {		
		boolean bReturn = false;
		main:{
			if(eventStatusLocal==null)break main;
			
			String sLog=null;
			String sStatusName = null; boolean bStatusValue = true; String sStatusMessage = null;
			boolean bValue = eventStatusLocal.getStatusValue();
			
			IEnumSetMappedStatusLocalZZZ objStatus = eventStatusLocal.getStatusLocal();	
			
			
			if(objStatus.getName().equalsIgnoreCase(IConsoleServiceThreadEnabledZZZ.STATUSLOCAL.ISCONSOLESERVICETHREAD_QUITTED.getName())) {				
				sLog = "!!!!!!!!!!!!!!!!!!!!! CONSOLE SERVICES FINISHED";
				Log.writeDebug(this, sLog);
				
				HashMap<String,Boolean>hmStatusLocal = this.getHashMapStatusLocal();
				String sDebug = HashMapUtilZZZ.computeDebugString(hmStatusLocal);
				//System.out.println(ReflectCodeZZZ.getPositionCurrent() + "\n" + sDebug);
				Log.writeDebug(this, sDebug);
								
				//Ohne instanceof gibt es eine typcast Exception
				if(this.getKeyPressThread() instanceof IKeyPressThreadMenuableZZZ) {					
					System.out.println("Beendet, zurück zum Menü (1).");
					
					IKeyPressThreadMenuableZZZ objKeyPressThread = (IKeyPressThreadMenuableZZZ) this.getKeyPressThread();					
					objKeyPressThread.isCurrentMenue(true);
				}else {
					//Das ist also für: IKeyPressThreadZZZ objKeyPressThread = this.getKeyPressThread();
					System.out.println("Beendet ohne Menü.");
					
				}							
				
				this.isKeyPressThreadFinished(bValue);				
			}
											
			if(objStatus.getName().equalsIgnoreCase(IConsoleServiceThreadEnabledZZZ.STATUSLOCAL.ISCONSOLESERVICETHREAD_FINISHED.getName())) {				
				sLog = "!!!!!!!!!!!!!!!!!!!!! CONSOLE SERVICES QUITTED";
				Log.writeDebug(this, sLog);
				
				HashMap<String,Boolean>hmStatusLocal = this.getHashMapStatusLocal();
				//String sDebug = HashMapUtilZZZ.computeDebugString(hmStatusLocal);
				//System.out.println(ReflectCodeZZZ.getPositionCurrent() + "\n" + sDebug);
				Log.writeDebug(this, hmStatusLocal,"<BR>","|");
								
				//Ohne instanceof gibt es eine typcast Exception
				if(this.getKeyPressThread() instanceof IKeyPressThreadMenuableZZZ) {
					
					//Stopped auch abfragen: Die Ausgabe kommt sonst irgendwie zu spät, erst wenn das Menü schon wieder aufgebaut ist
					if(!this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISQUITTED) & this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADRUNNING)) {						
						System.out.println("Beendet, zurück zum Menü (2).");
					}
					
					IKeyPressThreadMenuableZZZ objKeyPressThread = (IKeyPressThreadMenuableZZZ) this.getKeyPressThread();					
					objKeyPressThread.isCurrentMenue(true);
				}else {
					//Das ist also für: IKeyPressThreadZZZ objKeyPressThread = this.getKeyPressThread();
					System.out.println("Beendet ohne Menü.");
					
				}							
				
				this.isKeyPressThreadFinished(bValue);				
			}
						
			if(!objStatus.getName().equalsIgnoreCase(IConsoleServiceThreadEnabledZZZ.STATUSLOCAL.ISCONSOLESERVICETHREAD_STOPPED.getName())){				
				sLog = "!!!!!!!!!!!!!!!!!!!!! CONSOLE SERVICES STOPPED";
				Log.writeDebug(this, sLog);
				
				HashMap<String,Boolean>hmStatusLocal = this.getHashMapStatusLocal();
				//String sDebug = HashMapUtilZZZ.computeDebugString(hmStatusLocal);
				//System.out.println(ReflectCodeZZZ.getPositionCurrent() + "\n" + sDebug);
				Log.writeDebug(this, hmStatusLocal);
				if(!(this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISQUITTED)|this.getStatusLocal(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISKEYPRESSTHREADFINISHED))) {
					System.out.println("Ein beliebige Eingabe um zum Menü zurückzugehen.");
				}
								
				
				this.isKeyPressThreadStopped(bValue);
			}
			
			
			
			if(objStatus.getName().equalsIgnoreCase(IThreadWithStatusLocalEnabledZZZ.STATUSLOCAL.ISSTOPPED.getName())) {
				
				return this.requestStop(true);
				
			}else if(objStatus.getName().equalsIgnoreCase(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISQUITTED.getName())) {
				
				return this.requestQuit(true);

				
			}else if(objStatus.getName().equalsIgnoreCase(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISTHREAD_STOPPED.getName())) {
								
				//+++++++++++++
				sStatusName = IConsoleControllerEnabledZZZ.STATUSLOCAL.ISTHREAD_STOPPED.getName();
				bStatusValue = true;
				sStatusMessage = IConsoleControllerEnabledZZZ.STATUSLOCAL.ISTHREAD_STOPPED.getStatusMessage();
				
				//Falls irgendwann ein Objekt sich fuer die Eventbenachrichtigung registriert hat, gibt es den EventBroker.
				//Dann erzeuge den Event und feuer ihn ab.	
				if(this.getSenderStatusLocalUsed()==null) {
					//sLog = ReflectCodeZZZ.getPositionCurrent() +  this.getClass().getSimpleName()+"=> Would like to fire event but no objEventStatusLocalBroker available, any registered? For '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
					//Log.protocol(this, sLog);
					sLog = this.getClass().getSimpleName()+"=> Would like to fire event but no objEventStatusLocalBroker available, any registered? For '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
					Log.protocolDateWithPosition(this, sLog);
					break main;
				}
				
				
			} else if(objStatus.getName().equalsIgnoreCase(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISTHREAD_FINISHED.getName())) {
					
					//+++++++++++++
					sStatusName = IConsoleControllerEnabledZZZ.STATUSLOCAL.ISTHREAD_FINISHED.getName();
					bStatusValue = true;
					sStatusMessage = IConsoleControllerEnabledZZZ.STATUSLOCAL.ISTHREAD_FINISHED.getStatusMessage();
					
					//Falls irgendwann ein Objekt sich fuer die Eventbenachrichtigung registriert hat, gibt es den EventBroker.
					//Dann erzeuge den Event und feuer ihn ab.	
					if(this.getSenderStatusLocalUsed()==null) {
//						sLog = ReflectCodeZZZ.getPositionCurrent() +  this.getClass().getSimpleName()+"=> Would like to fire event but no objEventStatusLocalBroker available, any registered? For '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
//						Log.protocol(this, sLog);	
						sLog = this.getClass().getSimpleName()+"=> Would like to fire event but no objEventStatusLocalBroker available, any registered? For '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
						Log.protocolDateWithPosition(this, sLog);
						break main;
					}
			}else if(objStatus.getName().equalsIgnoreCase(IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADSTOPPED.getName())){
				//+++++++++++++
				sStatusName = IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADSTOPPED.getName();
				bStatusValue = true;
				sStatusMessage = IConsoleControllerEnabledZZZ.STATUSLOCAL.ISCONSOLEUSERTHREADSTOPPED.getStatusMessage();
				
				//Falls irgendwann ein Objekt sich fuer die Eventbenachrichtigung registriert hat, gibt es den EventBroker.
				//Dann erzeuge den Event und feuer ihn ab.	
				if(this.getSenderStatusLocalUsed()==null) {
//					sLog = ReflectCodeZZZ.getPositionCurrent() +  this.getClass().getSimpleName()+"=> Would like to fire event but no objEventStatusLocalBroker available, any registered? For '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
//					Log.protocol(this, sLog);
					sLog = this.getClass().getSimpleName()+"=> Would like to fire event but no objEventStatusLocalBroker available, any registered? For '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
					Log.protocolDateWithPosition(this, sLog);
					break main;
				}
				
			}
			
			if(StringZZZ.isEmpty(sStatusName)){
//				sLog = ReflectCodeZZZ.getPositionCurrent() + this.getClass().getSimpleName()+"=> Status with name '" + objStatus.getName() + "' is not handled yet.";
//				Log.protocol(this, sLog);
				sLog = this.getClass().getSimpleName()+"=> Status with name '" + objStatus.getName() + "' is not handled yet.";
				Log.protocolDateWithPosition(this, sLog);
				break main;
			}
					
			//Erzeuge fuer das Enum einen eigenen Event. Die daran registrierten Klassen koennen in einer HashMap definieren, ob der Event fuer sie interessant ist.		
			if(bStatusValue) { //!!! nur im TRUE Fall wird eine Logausgabe erzeugt... sonst wird das Log zu voll.			
//				sLog = ReflectCodeZZZ.getPositionCurrent() + this.getClass().getSimpleName()+"=> Creates event for '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
//				Log.protocol(this, sLog);
				sLog = this.getClass().getSimpleName()+"=> Creates event for '" + sStatusName + "' and StatusValue '" + bStatusValue + "', StatusMessage='"+sStatusMessage+"'";
				Log.protocolDateWithPosition(this, sLog);				
			}
			IEventObjectStatusBasicZZZ event;
			if(sStatusMessage==null) {
				event = new EventObjectStatusLocalZZZ(this, sStatusName, bStatusValue);
			}else{
				event = new EventObjectStatusLocalZZZ(this, sStatusName, bStatusValue, sStatusMessage);			
			}
					
//			sLog = ReflectCodeZZZ.getPositionCurrent() + this.getClass().getSimpleName()+"=> Fires event for '" + sStatusName + "' and value '" + bStatusValue + "'";
//			Log.protocol(this, sLog);
			sLog = this.getClass().getSimpleName()+"=> Fires event for '" + sStatusName + "' and value '" + bStatusValue + "'";
			Log.protocolDateWithPosition(this, sLog);	
			this.getSenderStatusLocalUsed().fireEvent(event);
		
			bReturn = true;
		}//end main:
		return bReturn;
	}
	
	//###################################################
	//### FLAG HANDLING
	//###################################################
	
	//### aus IConsoleControllerEnabledZZZ
	@Override
	public boolean getFlag(IConsoleControllerEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.getFlag(objEnumFlag.name());
	}	
	
	@Override
	public boolean setFlag(IConsoleControllerEnabledZZZ.FLAGZ objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlag(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlag(IConsoleControllerEnabledZZZ.FLAGZ[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IConsoleControllerEnabledZZZ.FLAGZ objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlag(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
				
				//!!! Ein mögliches init-Flag ist beim direkten setzen der Flags unlogisch.
				//    Es wird entfernt.
				this.setFlag(IFlagZEnabledZZZ.FLAGZ.INIT, false);
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagExists(IConsoleControllerEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagSetBefore(IConsoleControllerEnabledZZZ.FLAGZ objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}

	
	
	//###################################
	//### FLAG CUSTOM Handling
	/* ES GIBT HIER KEIN FLAGCUSTOM
	@Override
	public boolean getFlagCustom(IAbstractThreadWithStatusLocalEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.getFlagCustom(objEnumFlag.name());
	}

	@Override
	public boolean setFlagCustom(IFileCsvReaderEnabledZZZ.FLAGZCUSTOM objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagCustom(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagCustom(IFileCsvReaderEnabledZZZ.FLAGZCUSTOM[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IFileCsvReaderEnabledZZZ.FLAGZCUSTOM objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagCustom(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagCustomExists(IFileCsvReaderEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagCustomSetBefore(IFileCsvReaderEnabledZZZ.FLAGZCUSTOM objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagCustomSetBefore(objEnumFlag.name());
	}
	*/

	

	//###################################
	//### FLAGLOCAL Handling

	/* ES GIBT HIER KEIN FLAGLOCAL
	//### aus JgitEnabledZZZ	
	@Override
	public boolean getFlagLocal(IFileExpansionEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.getFlagLocal(objEnumFlag.name());
	}

	@Override
	public boolean setFlagLocal(IFileExpansionEnabledZZZ.FLAGZLOCAL objEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		return this.setFlagLocal(objEnumFlag.name(), bFlagValue);
	}

	@Override
	public boolean[] setFlagLocal(IFileExpansionEnabledZZZ.FLAGZLOCAL[] objaEnumFlag, boolean bFlagValue) throws ExceptionZZZ {
		boolean[] baReturn=null;
		main:{
			if(!ArrayUtilZZZ.isNull(objaEnumFlag)) {
				baReturn = new boolean[objaEnumFlag.length];
				int iCounter=-1;
				for(IFileExpansionEnabledZZZ.FLAGZLOCAL objEnumFlag:objaEnumFlag) {
					iCounter++;
					boolean bReturn = this.setFlagLocal(objEnumFlag, bFlagValue);
					baReturn[iCounter]=bReturn;
				}
			}
		}//end main:
		return baReturn;
	}

	@Override
	public boolean proofFlagLocalExists(IFileExpansionEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagLocalExists(objEnumFlag.name());
	}

	@Override
	public boolean proofFlagLocalSetBefore(IFileExpansionEnabledZZZ.FLAGZLOCAL objEnumFlag) throws ExceptionZZZ {
		return this.proofFlagSetBefore(objEnumFlag.name());
	}

	*/
}
