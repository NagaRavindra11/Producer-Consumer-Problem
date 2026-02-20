package MultiThreading;

class Resource{
	
	int a;
	boolean status=false;
	
	synchronized void put(int a) throws Exception {
		while(status) {
			wait();
		}
		System.out.println("Produce : "+ a);
		this.a=a;
		status=true;
		notify();
		
	}
	
	synchronized void get() throws Exception {
		while(!status) {
			wait();
		}
		System.out.println("Consume : "+ a);
		status=false;
		notify();
		
	}
}

class Producer implements Runnable{
	
	Resource r;
	int i=1;
	
	Producer(Resource r) {
		this.r=r;
		Thread t=new Thread(this,"Producer");
		t.start();
	}

	@Override
	public void run() {
		
		while(true) {
			try {
				r.put(i++);
				Thread.sleep(1000);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}
}

class Consumer implements Runnable{
	
	Resource r;
	
	Consumer(Resource r) {
		this.r=r;
		Thread t=new Thread(this,"Consumer");
		t.start();
	}

	@Override
	public void run() {
		
		while(true) {
			try {
				r.get();
				Thread.sleep(1000);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}
}

public class ProducerConsumerProblem {

	public static void main(String[] args) {
		
		Resource r=new Resource();
		Producer p=new Producer(r);
		Consumer c=new Consumer(r);
		

	}

}
