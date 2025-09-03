	public class program9 
	{
	public static void main(String[] args) {
	NumberPrinter numberPrinter = new NumberPrinter();
	Thread thread1 = new Thread(() -> {                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               
	numberPrinter.printNumbers(1, 10);
		});
	Thread thread2 = new Thread(() -> {
	numberPrinter.printNumbers(90, 100);
		});
	thread1.start();
	thread2.start();
}
}
	class NumberPrinter {
	public void printNumbers(int start, int end) {
	 for (int i = start; i <= end; i++) {
	System.out.println(Thread.currentThread().getName() + ": " + i);
	try {
	Thread.sleep(500);
	} catch (InterruptedException e)
	 	{
		e.printStackTrace();
		}
	}
	}
	}