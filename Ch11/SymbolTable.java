import java.util.*;
import java.lang.*;
import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class SymbolTable {

	/* In our constructor, we create 2 maps.
		One for class variables
		One for subroutine variables.
	*/
	public SymbolTable() {
	}
	
	// Whenever we enter a new subroutine, this method should be called to clear
	// out any entries for previous subroutines and reset the index.
	public void startSubroutine () {
	}
	
	public void Define(String name, String type, int kind) {
		
	}
	
	public int VarCount(int kind) {
		return -1;
	}
	
	public int KindOf(String name) {
		return 0;
	}
	
	public String TypeOf(String name) {
		return "";
	}
	
	public int IndexOf(String name) {
		return -1;
	}
}