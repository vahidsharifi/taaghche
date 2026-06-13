package com.radaee.reader;

import com.radaee.annotui.UIAnnotMenu;
import com.radaee.reader.GLView;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements UIAnnotMenu.IMemnuCallback {
    public final /* synthetic */ GLView.u a;

    public a(GLView.u uVar) {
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
    }
}
