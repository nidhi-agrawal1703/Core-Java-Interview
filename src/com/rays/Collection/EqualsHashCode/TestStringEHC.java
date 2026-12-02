package com.rays.Collection.EqualsHashCode;
/**
 * Same hash code does not guarantee that objects are equal,
 *  but equal objects must always have the same hash code.
 * @author Nidhi
 *
 */
public class TestStringEHC {
	
	public static void main(String[] args) {
		
		String str1="Nidhi";
		String str2="Nidhi";
		
		String s1=new String("Nidhi");
		String s2=new String("Nidhi");
		
		System.out.println(str1.equals(str2));//true
		System.out.println("Hashcode of str1 "+str1.hashCode());//Both strings have same hashcodes
		System.out.println("Hashcode of str2 "+str2.hashCode());//Both strings have same hashcodes
		
		System.out.println(s1.equals(s2));//true,equals() method checks values
		System.out.println(s1==s2);//false,== operator checks references
		System.out.println("Hashcode of s1 "+s1.hashCode());//Both strings have same hashcodes
		//Because hashcode is calculated on the basis of content and not reference
		System.out.println("Hashcode of s2 "+s2.hashCode());//Both strings have same hashcodes
	}
}
