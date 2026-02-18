class cpu{
	int price;
	cpu(int price){
		this.price=price;
	}
	class Processor{
		int cores;
		String manu;
		Processor(int cores,String manu)
		{
			this.cores=cores;
			this.manu=manu;
		}
		void displayprocessor()
		{
			System.out.println("Processor cores:"+cores);
			System.out.println("processor Manufacturer:"+manu);
		}
	}
	static class Ram{
		int memory;
		String manuf;
		Ram(int memory,String manuf)
		{
		this.memory=memory;
		this.manuf=manuf;
		}
		void displayRam()
		{
		System.out.println("Ram memory:"+memory+"GB");
		System.out.println("Ram manufacturer:"+manuf);
		}
	}
	public static void main(String args[]){
		cpu cpu =new cpu(4500);
		System.out.println("CPU PRICE:"+cpu.price);
		cpu.Processor Processor=cpu.new Processor(8,"Intel");
		cpu.Ram ram=new cpu.Ram(16,"crair");
		Processor.displayprocessor();
		ram.displayRam();
	}
}
