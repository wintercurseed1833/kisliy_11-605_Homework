public class TaxiCalc {
    public static void main(String[] args) {

        int distance = Integer.parseInt(args[0]);
        boolean isVip = Boolean.parseBoolean(args[1]);

        int sum = 0;
        int km = 1;

        while (km <= distance) {
        if (km % 3 != 0){
        	sum += 50;
            }
        km ++;
        }
	
	if (isVip == true && distance > 5) {
		sum = (sum * 80) / 100;
	}

        System.out.println(sum);
    }
}
 
for(int km = 0; km <= distance; km++) {
}