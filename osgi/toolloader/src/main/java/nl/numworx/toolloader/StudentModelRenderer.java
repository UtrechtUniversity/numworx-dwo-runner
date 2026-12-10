package nl.numworx.toolloader;

import java.awt.Component;
import java.util.Locale;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.ListCellRenderer;

import nl.uu.fi.dwo.rest.dom.entities.DomStudentModelContext;

public class StudentModelRenderer implements ListCellRenderer<DomStudentModelContext> {

	DefaultListCellRenderer delegate = new DefaultListCellRenderer();
	
	System.Logger LOG = System.getLogger(getClass().getName());
	
	@Override
	public Component getListCellRendererComponent(JList<? extends DomStudentModelContext> arg0,
			DomStudentModelContext context, int arg2, boolean arg3, boolean arg4) {
		String locale = Locale.getDefault().getLanguage();
		LOG.log(System.Logger.Level.DEBUG, Locale.getDefault() + ".lang= " + locale);
		String title = null;
		if (context != null) {
			LOG.log(System.Logger.Level.DEBUG, "getTitle()=" + context.getModelStructure().getInfo().getTitle());
		}
			title = context == null ? null : context.getModelStructure().getInfo().getTitle().getOrDefault(locale, "Unknown");
		
		LOG.log(System.Logger.Level.DEBUG, "title = " + title);
		return delegate.getListCellRendererComponent(arg0, title, arg2, arg3, arg4);
	}

}
