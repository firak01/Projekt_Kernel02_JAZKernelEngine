package basic.zKernel.flag;


/** Mit diesem Interface kann dann die static Methode generich genutzt werden
 *  FlagZHelperZZZ.computeFlagZMask 
 *  
 *  Das macht nur Sinn bei FLAGZLOCAL, da bei einer Berücksichtigung der Hierarchie
 *  die "Zählung" nicht mehr passen kann.
 *  
 *  Das Interface wird in dem enum FLAGZLOCAL implementiert. Also z.B. so:
 *  
    public interface IJgitRepostioryMangerRemoteEnabledZZZ  extends IFlagZEnabledZZZ{  
    //Merke: Die Strategie, wie mit Konflikten umgegangen wird, ist in IJgitResolverEnabled	
	
	public enum FLAGZLOCAL implements IFlagMaskZZZ{
		DUMMYFLAGZLOCAL (1 << 0),
		ENSURE_TARGETDIRECTORY    (1 << 2),
		USE_TARGETDIRECTORY_CREATE    (1 << 3),
		USE_TARGETDIRECTORY_EMPTY    (1 << 4)
		; 
		
		private final int mask;
		
		private FLAGZLOCAL(int mask) {
			this.mask = mask;
		}
		
		@Override
		public int getMask() {
			return mask;
		}
	}
	
	Anwendung in:	
	FlagZHelperZZZ.
	public static <E extends Enum<E> & IFlagMaskZZZ> int computeFlagMask(EnumSet<E> flags)
	
	Das EnumSet wird dannn z.B. so erstellt:
	EnumSet<IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL> flags = EnumSet.of(
					IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.ENSURE_TARGETDIRECTORY,
					IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.USE_TARGETDIRECTORY_CREATE
					);
	int mask = FlagZHelperZZZ.computeFlagMask(flags);
			//Ergebnis bei ENSURE_TARGETDIRECTORY und USE_TARGETDRIRECTORY_EMPTY = 20
			//         bei ENSURE_TARGETDIRECTORY und USE_TARGETDRIRECTORY_CREATE = 12
    
    Will man nur gesetzte Flags berücksichtigen vewendet man folgendes; 
	int mask = FlagZHelperZZZ.computeFlagZLocalSetBeforeMask(this, flags);		
	
	Das wird dann so abgefragt:
	if ((mask & IJgitRepostioryMangerRemoteEnabledZZZ.FLAGZLOCAL.USE_TARGETDIRECTORY_CREATE.getMask()) != 0) {
	....
	 
	 
	Oder man verwendet die Komfortfunktion zum Vergleich, ob das Flag gesetzt ist:
	boolean bMask = FlagZHelperZZZ.proofFlagZLocalSetBeforeMask(this, flags);
    if (bMask) {
    .... 
	 
	FAZIT:
	Mit der Zahl kann die Kombination von Flags abgefragt werden.
	Das ist sinnvoll in if-Abfragen. Hier werden dann Ausdrücke wie "wenn Flag A gesetzt ist und Flag B gesetzt ist, dann..." auf diese Zahl reduziert.
 *  
 * @author Fritz Lindhauer
 *
 */
public interface IFlagMaskZZZ {
	public int getMask();
}
