package alternative.jython.test;

/**
 * Interface, das sowohl von Java als auch von Jython implementiert werden kann
 *  Z.B. C:\1fgl\repo\EclipseOxygen\Project_JYZKernelEngine\JYZKernelEngine\src\jyz\HelloSrcWithInterfaceJYZ.py
 *       
 *       
 *  Das Ziel ist, dass dann aus Java heraus Objekte mit dem Interface erzeugt werden können.
 *  Dazu soll eine entsprechene JythonObjectToJavaFactoryZZZ verwendet werden.
 *  siehe JAZxJython_Python2
 *  C:\1fgl\repo\EclipseOxygen\Project_Kernel02_JAZxJython_Python2\JAZxJython_Python2\src\jaz/use\jython\factory\JythonObjectToJavaFactoryZZZ.java
 *  
 *  
 *  @author Fritz Lindhauer
 *
 */
public interface IDummyForJythonZZZ {
	public String getSurname();
	public void setSurname(String sSurname);
	
	public String getFirstname();
	public void setFirstname(String sFirstname);
	
	public String computeNameTotal();
}
