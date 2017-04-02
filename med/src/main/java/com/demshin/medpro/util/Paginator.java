package com.demshin.medpro.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Paginator {
	public static final List<Map> paginate(int cpage, int mpage) {
		List<Map> pages = new ArrayList<Map>();
		if (mpage > 1) {
			if (cpage > 1) {
				Map<String, Object> page = new HashMap<String, Object>();
				page.put(Constants.PAGE_VALUE, 1);
				page.put(Constants.PAGE_TEXT, 1);
				page.put(Constants.PAGE_CLASS, Constants.PAGE_CLASS_NUMBER);
				pages.add(page);
				Map<String, Object> page2 = new HashMap<String, Object>();
				page2.put(Constants.PAGE_VALUE, cpage - 1);
				page2.put(Constants.PAGE_TEXT, Constants.PAGE_TEXT_PREVIOUS);
				page2.put(Constants.PAGE_CLASS, Constants.PAGE_CLASS_PREVIOUS);
				pages.add(page2);
			}
			for (int i = cpage - 3; i < cpage + 4; i++) {
				if (i > 0 && i <= mpage && i != cpage) {
					Map<String, Object> page = new HashMap<String, Object>();
					page.put(Constants.PAGE_VALUE, i);
					page.put(Constants.PAGE_TEXT, i);
					page.put(Constants.PAGE_CLASS, Constants.PAGE_CLASS_NUMBER);
					pages.add(page);
				}
				if (i == cpage) {
					Map<String, Object> page = new HashMap<String, Object>();
					page.put(Constants.PAGE_VALUE, i);
					page.put(Constants.PAGE_TEXT, i);
					page.put(Constants.PAGE_CLASS, Constants.PAGE_CLASS_ACTIVE);
					pages.add(page);
				}
			}
			if (cpage < mpage) {
				Map<String, Object> page = new HashMap<String, Object>();
				page.put(Constants.PAGE_VALUE, cpage + 1);
				page.put(Constants.PAGE_TEXT, Constants.PAGE_TEXT_NEXT);
				page.put(Constants.PAGE_CLASS, Constants.PAGE_CLASS_NEXT);
				pages.add(page);
				Map<String, Object> page2 = new HashMap<String, Object>();
				page2.put(Constants.PAGE_VALUE, mpage);
				page2.put(Constants.PAGE_TEXT, mpage);
				page2.put(Constants.PAGE_CLASS, Constants.PAGE_CLASS_NUMBER);
				pages.add(page2);
			}

		}

		return pages;
	}
}
