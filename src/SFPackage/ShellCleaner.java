package SFPackage;

public class ShellCleaner {
	public void clearShell() {
		System.out.print("\033[2J\033[H"); 
		System.out.flush();
	}
}