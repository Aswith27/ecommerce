package AmntCal;
import java.util.Map;
import Ip.Products;
public class Total {
 public static double getTotalBill(Map<String,Products> pdts,Map<String,Integer> cart) {
	 double total=0;
	 for(String pid:cart.keySet()) {
		 Products p=pdts.get(pid);
		 int qty=cart.get(pid);
		 total+=p.price*qty;
	 }
	 return total;
 }
}
