package com.rays.Collection.Comparator;

public class Marksheet {
	
	int id;
	String name;
	int physics;
	int chemistry;
	int maths;
	
	public Marksheet(int id,String name,int physics,int chemistry,int maths) {
		this.id=id;
		this.name=name;
		this.physics=physics;
		this.chemistry=chemistry;
		this.maths=maths;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getPhysics() {
		return physics;
	}

	public int getChemistry() {
		return chemistry;
	}

	public int getMaths() {
		return maths;
	}

	@Override
	public String toString() {
		String str=id+" "+name+" "+physics+" "+chemistry+" "+maths;
		return str;
	}
	
	
}
