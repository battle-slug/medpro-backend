package com.demshin.medpro.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class CustomGlogalExceptionHandler {
	public static final String DEFAULT_ERROR_VIEW = "/error/500";

	// @ExceptionHandler(value = Exception.class)
	// @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	// public ModelAndView defaultErrorHandler(HttpServletRequest req, Exception
	// e) throws Exception {
	// if (AnnotationUtils.findAnnotation(e.getClass(), ResponseStatus.class) !=
	// null)
	// throw e;
	// ModelAndView mav = new ModelAndView();
	// mav.addObject("url", req.getRequestURL());
	// mav.setViewName(DEFAULT_ERROR_VIEW);
	// return mav;
	// }
	//
	// @ExceptionHandler(value = HibernateException.class)
	// @ResponseStatus(value = HttpStatus.NOT_FOUND)
	// public ModelAndView defaultHibernateHandler(HttpServletRequest req,
	// Exception e)
	// throws Exception {
	// ModelAndView mav = new ModelAndView();
	// mav.addObject("url", req.getRequestURL());
	// mav.setViewName(DEFAULT_ERROR_VIEW);
	// return mav;
	// }
	//
	// @ExceptionHandler(value = NoHandlerFoundException.class)
	// @ResponseStatus(value = HttpStatus.NOT_FOUND)
	// public ModelAndView noPageFoundHandler(HttpServletRequest req, Exception
	// e) throws Exception {
	// ModelAndView mav = new ModelAndView();
	// mav.addObject("url", req.getRequestURL());
	// mav.setViewName("/error/404");
	// return mav;
	// }
}
