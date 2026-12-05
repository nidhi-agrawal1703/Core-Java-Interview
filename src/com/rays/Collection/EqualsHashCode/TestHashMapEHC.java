package com.rays.Collection.EqualsHashCode;

import java.util.HashMap;
/**
 * If your hashCode() returns id, then:
- e1 and e3 return 1.
- e2 and e4 return 2.
You will observe that HashMap calls equals() when it encounters an existing key with a matching hash code in the same bucket.

Remember these two points:
1. hashCode() is called to calculate the bucket location.
2. equals() is used to check whether an existing key and the new key represent the same logical object.
 * @author Nidhi
 *
 */
public class TestHashMapEHC {
	public static void main(String[] args) {
		
		Employee e1=new Employee(1,"Nidhi",10000);
		Employee e2=new Employee(2,"Neha",10002);
		Employee e3=new Employee(1,"Nidhi",10000);
		Employee e4=new Employee(2,"Neha",10002);
		Employee e5=new Employee(3,"Yash",900000);
		HashMap m=new HashMap();
		
		m.put(e1, "Employee1");//HashMap internally calls hashcode() to create a bucket for insertion
		
		m.put(e2, "Employee2");//HashMap internally calls hashcode() to create a bucket for insertion
		
		m.put(e3, "Employee3");//HashMap internally calls hashcode(),but this bucket already exists so it calls equals()to resolve the equality
		//The bucket effectively contains:
		//Key	Value
		//e1	Employee3

		//Important: The original key object e1 remains in the bucket. Only its value is updated.
		
		m.put(e4, "Employee4");//Since equals()also returns true,e1 is replaced by e3 and e2 is replaced by e4
		
		m.put(e5, "Employee5");
		
		System.out.println(m);
		System.out.println("Map size "+m.size());//Size is 3 because three unique hashcodes are stored as keys
		System.out.println(m.containsKey(e5));
		System.out.println("REmoving e1"+m.remove(e1));//e3 is also removed along with e1
		System.out.println(m);
	}
}
//