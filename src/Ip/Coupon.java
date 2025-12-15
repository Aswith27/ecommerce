package Ip;
import java.io.FileReader;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.io.BufferedReader;
public class Coupon {
	int s_no;
	String Cpn;
	int dis;
	Coupon(int s_no,String Cpn,int dis){
		this.s_no=s_no;
		this.Cpn=Cpn;
		this.dis=dis;
		
	}
public static Map<String,Coupon> loadCoupons(String file){
	Map<String, Coupon> cpns=new LinkedHashMap<>();
	try(BufferedReader br=new BufferedReader(new FileReader(file))){
		br.readLine();
		String line;
		while((line=br.readLine())!=null) {
			String[] data=line.split(",");
			Coupon cn=new Coupon(
					Integer.parseInt(data[0]),
				data[1],
				Integer.parseInt(data[2]));
		
		cpns.put(cn.Cpn, cn);
		}
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
	return cpns;
}
}
