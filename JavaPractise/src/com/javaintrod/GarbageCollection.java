package com.javaintrod;

public class GarbageCollection {
			private int i;

			@Override
		protected void finalize() throws Throwable {
			System.out.println("Finalize method");
		}
		public static void main(String[] args) {
			// GarbageCollection GarbageCollection = new GarbageCollection());
			GarbageCollection C1 = new GarbageCollection();
			System.out.println(C1);
			GarbageCollection C2 = new GarbageCollection();
			System.out.println(C2);
			GarbageCollection C3 = new GarbageCollection();
			System.out.println(C3);
			GarbageCollection C4 = new GarbageCollection();
			System.out.println(C4);
			C3=C2;
			C1=null;
			C2=null;
			C4.i=0;
			CreatObject();
			new GarbageCollection();
			System.gc();

		}

    static void CreatObject()
   {
    
	}
   
  
}
