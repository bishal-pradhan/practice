package com.nit.Abstraction;

abstract class Fly{
	public abstract void doing() ;
	public abstract void notdoing();
		
	
}
  class Runing extends Fly{
	@Override
	public void doing() {
		System.out.println("swon");
	}
	@Override
	public void notdoing() {
		System.out.println("chicken");
	}
  }

class Both extends Fly{
	@Override
	public void doing() {
		System.out.println("pigeon");
	}
	@Override
	public void notdoing() {
		System.out.println("pecock");
	}
}
class Drive extends Fly{
	@Override
	public void doing() {
		System.out.println("pengeon");
	}
	@Override
	public void notdoing() {
		System.out.println("duck");
	}
}
  

public class Bird {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runing d= new Runing();
		Drive r= new Drive();
		Both b=new Both();
		b.doing();
		b.notdoing();
		d.doing();
		d.notdoing();
		r.doing();
		r.notdoing();
      
	}

}
