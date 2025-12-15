package Ip;

import java.util.Map;

class InvalidPID extends Exception{
	public InvalidPID (String message) {
		super(message);
	}
}
public class EH {
	public static Products getProductById(String pid,Map<String,Products> pdts) throws InvalidPID{
		
		if(pdts.containsValue(pid)) {
			throw new InvalidPID("Product ID not found: "+pid);
		}
		return pdts.get(pid);
	}

}
