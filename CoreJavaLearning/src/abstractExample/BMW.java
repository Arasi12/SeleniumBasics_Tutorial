package abstractExample;

public class BMW extends Cars{
	@Override
	public void enginesecret() {
		System.out.println("BMW Engine secret");
	}
	@Override
	public void companyvault() {
		System.out.println("BMW Company Vault");
	}
	public static void main(String[] args) {
		Cars cars=new BMW();
		cars.companyvault();
		cars.enginesecret();

	}

}
