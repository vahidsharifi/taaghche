package com.radaee.reader;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.pdf.Document;
import com.radaee.view.GLLayout;
import com.radaee.view.ILayoutView;

/* JADX INFO: loaded from: classes2.dex */
public class PDFGLLayoutView extends RelativeLayout implements ILayoutView {
    private UIAnnotMenu m_annot_menu;
    private GLCanvas m_canvas;
    private GLView m_view;

    public PDFGLLayoutView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.m_view = new GLView(context);
        this.m_canvas = new GLCanvas(context);
        addView(this.m_view, 0);
        addView(this.m_canvas, 1);
        this.m_annot_menu = new UIAnnotMenu(this);
    }

    @Override // com.radaee.view.ILayoutView
    public void BundleRestorePos(Bundle bundle) {
        this.m_view.BundleRestorePos(bundle);
    }

    @Override // com.radaee.view.ILayoutView
    public void BundleSavePos(Bundle bundle) {
        this.m_view.BundleSavePos(bundle);
    }

    @Override // com.radaee.view.ILayoutView
    public int GetScreenX(float f, int i) {
        return 0;
    }

    @Override // com.radaee.view.ILayoutView
    public int GetScreenY(float f, int i) {
        return 0;
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFAddAnnotRect(float f, float f2, float f3, float f4, int i) {
        this.m_view.PDFAddAnnotRect(f, f2, f3, f4, i);
    }

    @Override // com.radaee.view.ILayoutView
    public boolean PDFCanSave() {
        return this.m_view.PDFCanSave();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFCancelAnnot() {
        this.m_view.PDFCancelAnnot();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFClose() {
        this.m_view.PDFClose();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFEditAnnot() {
        this.m_view.PDFEditAnnot();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFEndAnnot() {
        this.m_view.PDFEndAnnot();
    }

    @Override // com.radaee.view.ILayoutView
    public final void PDFFind(int i) {
        this.m_view.PDFFind(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFFindEnd() {
        this.m_view.PDFFindEnd();
    }

    @Override // com.radaee.view.ILayoutView
    public final void PDFFindStart(String str, boolean z, boolean z2) {
        this.m_view.PDFFindStart(str, z, z2);
    }

    @Override // com.radaee.view.ILayoutView
    public int PDFGetCurrPage() {
        return this.m_view.PDFGetCurrPage();
    }

    @Override // com.radaee.view.ILayoutView
    public Document PDFGetDoc() {
        return this.m_view.PDFGetDoc();
    }

    public final GLLayout.PDFPos PDFGetPos(int i, int i2) {
        GLView gLView = this.m_view;
        if (gLView != null) {
            return gLView.PDFGetPos(i, i2);
        }
        return null;
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFGotoPage(int i) {
        this.m_view.PDFGotoPage(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFOpen(Document document, ILayoutView.PDFLayoutListener pDFLayoutListener) {
        this.m_view.PDFOpen(document, pDFLayoutListener, this.m_canvas, 4);
        this.m_view.setAnnotMenu(this.m_annot_menu);
        this.m_canvas.vOpen(this.m_view);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFPerformAnnot() {
        this.m_view.PDFPerformAnnot();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFRedo() {
        this.m_view.PDFRedo();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFRemoveAnnot() {
        this.m_view.PDFRemoveAnnot();
    }

    public void PDFRestoreView() {
        this.m_view.PDFRestoreView();
    }

    @Override // com.radaee.view.ILayoutView
    public boolean PDFSave() {
        return this.m_view.PDFSave();
    }

    public void PDFSaveView() {
        this.m_view.PDFSaveView();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFScrolltoPage(int i) {
        this.m_view.PDFScrolltoPage(i);
    }

    @Override // com.radaee.view.ILayoutView
    public boolean PDFSetAttachment(String str) {
        return false;
    }

    public void PDFSetBGColor(int i) {
        this.m_view.PDFSetBGColor(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetEditbox(int i) {
        this.m_view.PDFSetEditbox(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetEllipse(int i) {
        this.m_view.PDFSetEllipse(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetInk(int i) {
        this.m_view.PDFSetInk(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetLine(int i) {
        this.m_view.PDFSetLine(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetNote(int i) {
        this.m_view.PDFSetNote(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetPolygon(int i) {
        this.m_view.PDFSetPolygon(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetPolyline(int i) {
        this.m_view.PDFSetPolyline(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetRect(int i) {
        this.m_view.PDFSetRect(i);
    }

    @Override // com.radaee.view.ILayoutView
    public boolean PDFSetSelMarkup(int i) {
        return this.m_view.PDFSetSelMarkup(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetSelect() {
        this.m_view.PDFSetSelect();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetStamp(int i) {
        this.m_view.PDFSetStamp(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetView(int i) {
        this.m_view.PDFSetView(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFUndo() {
        this.m_view.PDFUndo();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFUpdateCurrPage() {
        this.m_view.PDFUpdateCurrPage();
    }

    public void setReadOnly(boolean z) {
        this.m_view.setReadOnly(z);
    }

    public float[] toPDFRect(float[] fArr) {
        return this.m_view.toPDFRect(fArr);
    }

    public PDFGLLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }
}
