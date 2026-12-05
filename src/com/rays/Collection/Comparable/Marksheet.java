package com.rays.Collection.Comparable;

public class Marksheet implements Comparable<Marksheet> {
	
	String rollNo=null;
	String name=null;
	int physics=0;
	int chemistry=0;
	int maths=0;
	
	public Marksheet(String rollNo,String name,int physics,int chemistry,int maths) {
		this.rollNo=rollNo;
		this.name=name;
		this.physics=physics;
		this.chemistry=chemistry;
		this.maths=maths;
	}
	
	public String toString() {
		return rollNo+" "+name+" "+physics+" "+chemistry+" "+maths;
	}
	
	@Override
	public int compareTo(Marksheet o) {
		//return name.compareTo(o.name); //Used to compare String
		//return rollNo.compareTo(o.rollNo);
		if(this.physics<o.physics) {
			return -1;
		}
		if (this.physics>o.physics) {
			return 1;
		}
		return 0;
	}

}
