package com.rays.Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailSafeRemove {
	public static void main(String[] args) {
			
		List list = new ArrayList();

		list.add(1);
		list.add(2);
		list.add(3);

		System.out.println(list);

		Iterator it = list.iterator();

		while (it.hasNext()) {

			//it.remove(); // exception illegalstate

			//System.out.println(it.next());

			Integer s = (Integer) it.next();

			if (s.equals(2)) {
				it.remove();

			}
			//it.remove();  // illegalstatexception
			
		}

		System.out.println(list);
	}
}
