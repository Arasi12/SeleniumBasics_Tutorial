package abstractExample;

public class Ford extends Cars{

	@Override
	public void enginesecret() {
		System.out.println("Ford Engine secret");
	}
	@Override
	public void companyvault() {
		System.out.println("Ford Company Vault");
	}

	
	public static void main(String[] args) {
		Cars cars=new Ford();
		cars.companyvault();
		cars.enginesecret();

	}

}
