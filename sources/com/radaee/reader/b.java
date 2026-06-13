package com.radaee.reader;

import com.radaee.annotui.UIAnnotMenu;
import com.radaee.reader.GLView;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements UIAnnotMenu.IMemnuCallback {
    public final /* synthetic */ GLView.u a;

    public b(GLView.u uVar) {
        this.a = uVar;
    }

    @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
    public final void onCancel() {
        GLView.this.PDFEndAnnot();
    }

    @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
    public final void onPerform() {
    }

    @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
    public final void onRemove() {
    }

    @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
    public final void onUpdate() {
        GLView.this.m_layout.gl_render(GLView.this.m_annot_page);
        if (GLView.this.m_listener != null) {
            GLView.this.m_listener.OnPDFPageModified(GLView.this.m_annot_page.GetPageNo());
        }
        GLView.this.PDFEndAnnot();
    }
}
