package com.rays.Collection.Comparator;

import java.util.Comparator;

public class MarksheetOrderByPhysics implements Comparator<Marksheet> {

	@Override
	public int compare(Marksheet o1, Marksheet o2) {
		if(o1.physics<o2.physics) {
			return -1;
		}else if(o1.physics==o2.physics) {
			return 0;
		}else {
			return 1;
		}
	}

}
