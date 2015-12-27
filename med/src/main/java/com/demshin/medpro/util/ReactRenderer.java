//package com.demshin.medpro.util;
//
//import java.io.InputStream;
//import java.io.InputStreamReader;
//import java.io.Reader;
//import java.util.List;
//
//import javax.script.Bindings;
//import javax.script.Compilable;
//import javax.script.CompiledScript;
//import javax.script.Invocable;
//import javax.script.ScriptContext;
//import javax.script.ScriptEngineManager;
//import javax.script.ScriptException;
//import javax.script.SimpleScriptContext;
//
//import org.springframework.stereotype.Component;
//
//import com.demshin.medpro.entities.Clinic;
//import com.demshin.medpro.entities.Speciality;
//
//import jdk.nashorn.api.scripting.NashornScriptEngine;
//
//@Component
//@SuppressWarnings("restriction")
//public class ReactRenderer {
//	private ThreadLocal<NashornScriptEngine> engineHolder = new ThreadLocal<NashornScriptEngine>() {
//		@Override
//		protected NashornScriptEngine initialValue() {
//			NashornScriptEngine nashornScriptEngine = (NashornScriptEngine) new ScriptEngineManager()
//					.getEngineByName("nashorn");
//			try {
////				ScriptContext scriptCtxt = new SimpleScriptContext();
////		        Bindings engineScope = scriptCtxt.getBindings(ScriptContext.ENGINE_SCOPE);
////				nashornScriptEngine.setContext(scriptCtxt);
//				nashornScriptEngine.eval(read("static/nashorn-polyfill.js"));
////				nashornScriptEngine.eval(read("static/react.min.js"));
////				nashornScriptEngine.eval(read("static/react-dom.min.js"));
////				nashornScriptEngine.eval(read("static/showdown.min.js"));
//				nashornScriptEngine.eval(read("static/server-render.js"));
//				nashornScriptEngine.eval(read("/WEB-INF/resources/js/main.js"));
//			} catch (ScriptException e) {
//				throw new RuntimeException(e);
//			}
//			return nashornScriptEngine;
//		} 
//	};
//
//	public String renderClinicBox(List<Clinic> clinics) {
//		try {
//			Object html = engineHolder.get().invokeFunction("renderServer", clinics);
//			return String.valueOf(html);
//		} catch (Exception e) {
//			throw new IllegalStateException("failed to render react component", e);
//		}
//	}
//
//	private Reader read(String path) {
//		InputStream in = getClass().getClassLoader().getResourceAsStream(path);
//		return new InputStreamReader(in);
//	}
//
//	public String renderDoctors(List<Speciality> doctors) {
//		try {
//			Object html = engineHolder.get().invokeFunction("renderServer", doctors);
//			return String.valueOf(html); 
//		} catch (Exception e) {
//			throw new IllegalStateException("failed to render react component", e);
//		}
//	}
//}
