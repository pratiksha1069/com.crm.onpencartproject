package Utility_class;

public class Batch_Exection extends Functional_Testing {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		Functional_Testing.testCase1();
		Thread.sleep(2000);
		Functional_Testing.testCase2();
		Thread.sleep(2000);
		Functional_Testing.testCase3();
		
	}

}
