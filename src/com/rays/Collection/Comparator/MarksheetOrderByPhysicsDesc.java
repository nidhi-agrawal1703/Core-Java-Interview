package com.rays.Collection.Comparator;

import java.util.Comparator;
/**
 * Comparator in descending order
 * @author Nidhi
 *
 */
public class MarksheetOrderByPhysicsDesc implements Comparator<Marksheet> {

	@Override
	public int compare(Marksheet o1, Marksheet o2) {
		
		if(o1.getPhysics()>o2.getPhysics()) {
			return -1;
		}else if(o1.getPhysics()==o2.getPhysics()) {
			return 0;
		}else {
			return 1;	
		}
		
	}

}
