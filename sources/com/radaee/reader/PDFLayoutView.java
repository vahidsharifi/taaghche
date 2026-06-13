package com.radaee.reader;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import com.radaee.annotui.UIAnnotDlgSign;
import com.radaee.annotui.UIAnnotDlgSignProp;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Ink;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;
import com.radaee.pdf.Path;
import com.radaee.util.ComboList;
import com.radaee.util.CommonUtil;
import com.radaee.util.PopupEditAct;
import com.radaee.view.ILayoutView;
import com.radaee.view.PDFLayout;
import com.radaee.view.PDFLayoutDual;
import com.radaee.view.PDFLayoutHorz;
import com.radaee.view.PDFLayoutVert;
import com.radaee.view.VPage;
import com.radaee.view.VSel;
import com.radaee.viewlib.R;
import defpackage.la2;
import defpackage.ma2;
import defpackage.na2;
import defpackage.v1;
import defpackage.zn;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class PDFLayoutView extends View implements ILayoutView, PDFLayout.LayoutListener {
    public static final int STA_ANNOT = 100;
    public static final int STA_EDITBOX = 9;
    public static final int STA_ELLIPSE = 5;
    public static final int STA_INK = 3;
    public static final int STA_LINE = 7;
    public static final int STA_NONE = 0;
    public static final int STA_NOTE = 6;
    public static final int STA_POLYGON = 10;
    public static final int STA_POLYLINE = 11;
    public static final int STA_RECT = 4;
    public static final int STA_SELECT = 2;
    public static final int STA_STAMP = 8;
    public static final int STA_ZOOM = 1;
    private static int tmp_idx;
    private boolean mReadOnly;
    private UIAnnotMenu m_aMenu;
    private ActivityManager m_amgr;
    private Page.Annotation m_annot;
    private VPage m_annot_page;
    private PDFLayout.PDFPos m_annot_pos;
    private float[] m_annot_rect;
    private float[] m_annot_rect0;
    private float m_annot_x0;
    private float m_annot_y0;
    public Bitmap.Config m_bmp_format;
    private int m_combo_item;
    private Document.DocImage m_dicon;
    public Document m_doc;
    private int m_edit_type;
    public GestureDetector m_gesture;
    public PDFLayout.PDFPos m_goto_pos;
    private boolean m_hold;
    private int m_hold_docx;
    private int m_hold_docy;
    private float m_hold_x;
    private float m_hold_y;
    private Bitmap m_icon;
    private ActivityManager.MemoryInfo m_info;
    private Paint m_info_paint;
    private Ink m_ink;
    public PDFLayout m_layout;
    private ILayoutView.PDFLayoutListener m_listener;
    private int[] m_note_indecs;
    private VPage[] m_note_pages;
    private PDFLayoutOPStack m_opstack;
    private PopupWindow m_pCombo;
    public int m_pageno;
    private Path m_polygon;
    private float[] m_rects;
    private PDFLayout.PDFPos m_save_pos;
    private VSel m_sel;
    private Bitmap m_sel_icon1;
    private Bitmap m_sel_icon2;
    public int m_status;
    private int m_view_mode;
    private float m_zoom_dis0;
    private PDFLayout.PDFPos m_zoom_pos;
    private float m_zoom_scale;
    public boolean m_zooming;

    public class PDFGestureListener extends GestureDetector.SimpleOnGestureListener {
        public boolean[] mCheckedItems;

        public class a implements DialogInterface.OnMultiChoiceClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
                PDFGestureListener.this.mCheckedItems[i] = z;
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public final /* synthetic */ int[] a;

            public b(int[] iArr) {
                this.a = iArr;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                boolean[] zArr = PDFGestureListener.this.mCheckedItems;
                zArr[i] = true;
                zArr[this.a[0]] = false;
            }
        }

        public class c implements DialogInterface.OnDismissListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (true) {
                    boolean[] zArr = PDFGestureListener.this.mCheckedItems;
                    if (i >= zArr.length) {
                        break;
                    }
                    if (zArr[i]) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    i++;
                }
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                PDFLayoutView.this.m_annot.SetListSels(iArr);
                PDFLayoutView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                if (PDFLayoutView.this.m_annot != null && Global.sExecuteAnnotJS) {
                    PDFLayoutView.this.executeAnnotJS();
                }
                PDFLayoutView pDFLayoutView = PDFLayoutView.this;
                pDFLayoutView.m_layout.vRenderSync(pDFLayoutView.m_annot_page);
                if (PDFLayoutView.this.m_listener != null) {
                    PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
                }
                PDFLayoutView.this.PDFEndAnnot();
            }
        }

        public class d implements AdapterView.OnItemClickListener {
            public d() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                PDFLayoutView.this.m_combo_item = i;
                PDFLayoutView.this.m_pCombo.dismiss();
            }
        }

        public class e implements PopupWindow.OnDismissListener {
            public e() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                if (PDFLayoutView.this.m_edit_type == 2) {
                    if (PDFLayoutView.this.m_combo_item >= 0) {
                        PDFLayoutView.this.m_annot.SetComboItem(PDFLayoutView.this.m_combo_item);
                        PDFLayoutView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                        if (PDFLayoutView.this.m_annot != null && Global.sExecuteAnnotJS) {
                            PDFLayoutView.this.executeAnnotJS();
                        }
                        PDFLayoutView pDFLayoutView = PDFLayoutView.this;
                        pDFLayoutView.m_layout.vRenderSync(pDFLayoutView.m_annot_page);
                        if (PDFLayoutView.this.m_listener != null) {
                            PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
                        }
                    }
                    PDFLayoutView.this.m_combo_item = -1;
                    PDFLayoutView.this.PDFEndAnnot();
                }
                PDFLayoutView.this.m_edit_type = 0;
            }
        }

        public class f implements UIAnnotMenu.IMemnuCallback {
            public f() {
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onCancel() {
                PDFLayoutView.this.PDFCancelAnnot();
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onPerform() {
                PDFLayoutView.this.PDFPerformAnnot();
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onRemove() {
                PDFLayoutView.this.PDFRemoveAnnot();
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onUpdate() {
                PDFLayoutView pDFLayoutView = PDFLayoutView.this;
                pDFLayoutView.m_layout.vRenderSync(pDFLayoutView.m_annot_page);
                if (PDFLayoutView.this.m_listener != null) {
                    PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
                }
                PDFLayoutView.this.PDFEndAnnot();
            }
        }

        public class g implements UIAnnotMenu.IMemnuCallback {
            public g() {
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onCancel() {
                PDFLayoutView.this.PDFEndAnnot();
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

        public class h implements UIAnnotMenu.IMemnuCallback {
            public h() {
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onCancel() {
                PDFLayoutView.this.PDFEndAnnot();
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onPerform() {
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onRemove() {
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onUpdate() {
                PDFLayoutView pDFLayoutView = PDFLayoutView.this;
                pDFLayoutView.m_layout.vRenderSync(pDFLayoutView.m_annot_page);
                if (PDFLayoutView.this.m_listener != null) {
                    PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
                }
                PDFLayoutView.this.PDFEndAnnot();
            }
        }

        public PDFGestureListener() {
        }

        private void handleSignatureField() {
            if (PDFLayoutView.this.m_annot.GetSignStatus() == 1) {
                new UIAnnotDlgSignProp(PDFLayoutView.this.getContext()).show(PDFLayoutView.this.m_annot, PDFLayoutView.this.m_doc, new g());
            } else {
                new UIAnnotDlgSign(PDFLayoutView.this.getContext()).show(PDFLayoutView.this.m_annot, PDFLayoutView.this.m_doc, new h());
            }
        }

        private void onListAnnot() {
            try {
                AlertDialog.Builder builder = new AlertDialog.Builder(PDFLayoutView.this.getContext());
                int iGetListItemCount = PDFLayoutView.this.m_annot.GetListItemCount();
                String[] strArr = new String[iGetListItemCount];
                for (int i = 0; i < iGetListItemCount; i++) {
                    strArr[i] = PDFLayoutView.this.m_annot.GetListItem(i);
                }
                int[] iArrGetListSels = PDFLayoutView.this.m_annot.GetListSels();
                this.mCheckedItems = new boolean[iGetListItemCount];
                for (int i2 : iArrGetListSels) {
                    this.mCheckedItems[i2] = true;
                }
                if (PDFLayoutView.this.m_annot.IsListMultiSel()) {
                    builder.setMultiChoiceItems(strArr, this.mCheckedItems, new a());
                } else {
                    builder.setSingleChoiceItems(strArr, iArrGetListSels[0], new b(iArrGetListSels));
                }
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.setOnDismissListener(new c());
                alertDialogCreate.show();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        private void updateSignature(Bitmap bitmap, boolean z) {
            if (PDFLayoutView.this.m_annot != null) {
                float[] fArrGetRect = PDFLayoutView.this.m_annot.GetRect();
                float f2 = fArrGetRect[2] - fArrGetRect[0];
                float f3 = fArrGetRect[3] - fArrGetRect[1];
                if (z) {
                    bitmap = Bitmap.createBitmap((int) f2, (int) f3, Bitmap.Config.ARGB_8888);
                }
                if (bitmap != null) {
                    Document.DocForm docFormCreateImageForm = CommonUtil.createImageForm(PDFLayoutView.this.m_doc, bitmap, f2, f3);
                    if (docFormCreateImageForm != null && PDFLayoutView.this.m_annot.SetIcon("Signature", docFormCreateImageForm)) {
                        PDFLayoutView pDFLayoutView = PDFLayoutView.this;
                        pDFLayoutView.m_layout.vRenderSync(pDFLayoutView.m_annot_page);
                        if (PDFLayoutView.this.m_listener != null) {
                            PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
                        }
                        PDFLayoutView.this.PDFEndAnnot();
                    }
                    bitmap.recycle();
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            PDFLayoutView pDFLayoutView = PDFLayoutView.this;
            return pDFLayoutView.m_layout != null && pDFLayoutView.m_status == 0 && motionEvent.getActionMasked() == 1 && PDFLayoutView.this.m_listener != null && PDFLayoutView.this.m_listener.OnPDFDoubleTapped(motionEvent.getX(), motionEvent.getY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            PDFLayoutView pDFLayoutView = PDFLayoutView.this;
            if (pDFLayoutView.m_layout == null || pDFLayoutView.m_status != 0 || !pDFLayoutView.m_hold) {
                return false;
            }
            float x = motionEvent2.getX() - motionEvent.getX();
            float y = motionEvent2.getY() - motionEvent.getY();
            PDFLayoutView pDFLayoutView2 = PDFLayoutView.this;
            return pDFLayoutView2.m_layout.vFling(pDFLayoutView2.m_hold_docx, PDFLayoutView.this.m_hold_docy, x, y, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            PDFLayoutView pDFLayoutView = PDFLayoutView.this;
            if (pDFLayoutView.m_layout == null || pDFLayoutView.m_status != 0 || pDFLayoutView.m_listener == null) {
                return;
            }
            PDFLayoutView.this.m_listener.OnPDFLongPressed(motionEvent.getX(), motionEvent.getY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            PDFLayoutView pDFLayoutView = PDFLayoutView.this;
            PDFLayout pDFLayout = pDFLayoutView.m_layout;
            if (pDFLayout == null) {
                return false;
            }
            int i = pDFLayoutView.m_status;
            if (i != 0 && i != 100) {
                return false;
            }
            pDFLayoutView.m_annot_pos = pDFLayout.vGetPos((int) motionEvent.getX(), (int) motionEvent.getY());
            PDFLayoutView pDFLayoutView2 = PDFLayoutView.this;
            pDFLayoutView2.m_annot_page = pDFLayoutView2.m_layout.vGetPage(pDFLayoutView2.m_annot_pos.pageno);
            PDFLayoutView pDFLayoutView3 = PDFLayoutView.this;
            Page pageGetPage = pDFLayoutView3.m_doc.GetPage(pDFLayoutView3.m_annot_page.GetPageNo());
            if (pageGetPage == null) {
                PDFLayoutView.this.m_annot = null;
            } else {
                PDFLayoutView pDFLayoutView4 = PDFLayoutView.this;
                pDFLayoutView4.m_annot = pageGetPage.GetAnnotFromPoint(pDFLayoutView4.m_annot_pos.x, PDFLayoutView.this.m_annot_pos.y);
            }
            if (PDFLayoutView.this.m_annot == null) {
                if (PDFLayoutView.this.m_listener != null) {
                    PDFLayoutView pDFLayoutView5 = PDFLayoutView.this;
                    if (pDFLayoutView5.m_status == 100) {
                        pDFLayoutView5.m_listener.OnPDFAnnotTapped(PDFLayoutView.this.m_annot_pos.pageno, null);
                    } else {
                        pDFLayoutView5.m_listener.OnPDFBlankTapped();
                    }
                }
                PDFLayoutView.this.m_annot_page = null;
                PDFLayoutView.this.m_annot_pos = null;
                PDFLayoutView.this.m_annot_rect = null;
                PDFLayoutView.this.m_status = 0;
            } else {
                pageGetPage.ObjsStart();
                PDFLayoutView pDFLayoutView6 = PDFLayoutView.this;
                pDFLayoutView6.m_annot_rect = pDFLayoutView6.m_annot.GetRect();
                float f2 = PDFLayoutView.this.m_annot_rect[1];
                PDFLayoutView.this.m_annot_rect[0] = PDFLayoutView.this.m_annot_page.GetVX(PDFLayoutView.this.m_annot_rect[0]) - PDFLayoutView.this.m_layout.vGetX();
                PDFLayoutView.this.m_annot_rect[1] = PDFLayoutView.this.m_annot_page.GetVY(PDFLayoutView.this.m_annot_rect[3]) - PDFLayoutView.this.m_layout.vGetY();
                PDFLayoutView.this.m_annot_rect[2] = PDFLayoutView.this.m_annot_page.GetVX(PDFLayoutView.this.m_annot_rect[2]) - PDFLayoutView.this.m_layout.vGetX();
                PDFLayoutView.this.m_annot_rect[3] = PDFLayoutView.this.m_annot_page.GetVY(f2) - PDFLayoutView.this.m_layout.vGetY();
                PDFLayoutView pDFLayoutView7 = PDFLayoutView.this;
                pDFLayoutView7.m_status = 100;
                int iGetCheckStatus = pDFLayoutView7.m_annot.GetCheckStatus();
                if (Global.g_annot_readonly && PDFLayoutView.this.m_annot.IsReadOnly()) {
                    Toast.makeText(PDFLayoutView.this.getContext(), "Readonly annotation", 0).show();
                    if (PDFLayoutView.this.m_listener != null) {
                        PDFLayoutView.this.m_listener.OnPDFAnnotTapped(PDFLayoutView.this.m_annot_pos.pageno, PDFLayoutView.this.m_annot);
                    }
                } else if (PDFLayoutView.this.PDFCanSave() && iGetCheckStatus >= 0) {
                    if (iGetCheckStatus == 0) {
                        PDFLayoutView.this.m_annot.SetCheckValue(true);
                        PDFLayoutView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                    } else if (iGetCheckStatus == 1) {
                        PDFLayoutView.this.m_annot.SetCheckValue(false);
                        PDFLayoutView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                    } else if (iGetCheckStatus == 2 || iGetCheckStatus == 3) {
                        PDFLayoutView.this.m_annot.SetRadio();
                        PDFLayoutView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                    }
                    if (PDFLayoutView.this.m_annot != null && Global.sExecuteAnnotJS) {
                        PDFLayoutView.this.executeAnnotJS();
                    }
                    PDFLayoutView pDFLayoutView8 = PDFLayoutView.this;
                    pDFLayoutView8.m_layout.vRenderSync(pDFLayoutView8.m_annot_page);
                    if (PDFLayoutView.this.m_listener != null) {
                        PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
                    }
                    PDFLayoutView.this.PDFEndAnnot();
                } else if (PDFLayoutView.this.PDFCanSave() && PDFLayoutView.this.m_annot.GetEditType() > 0) {
                    PDFLayoutView.this.onEditAnnot();
                } else if (PDFLayoutView.this.PDFCanSave() && PDFLayoutView.this.m_annot.GetComboItemCount() >= 0) {
                    try {
                        int[] iArr = new int[2];
                        PDFLayoutView.this.getLocationOnScreen(iArr);
                        int iGetComboItemCount = PDFLayoutView.this.m_annot.GetComboItemCount();
                        String[] strArr = new String[iGetComboItemCount];
                        for (int i2 = 0; i2 < iGetComboItemCount; i2++) {
                            strArr[i2] = PDFLayoutView.this.m_annot.GetComboItem(i2);
                        }
                        PDFLayoutView.this.m_pCombo = new PopupWindow(LayoutInflater.from(PDFLayoutView.this.getContext()).inflate(R.layout.pop_combo, (ViewGroup) null));
                        ColorDrawable colorDrawable = new ColorDrawable(0);
                        PDFLayoutView.this.m_pCombo.setFocusable(true);
                        PDFLayoutView.this.m_pCombo.setTouchable(true);
                        PDFLayoutView.this.m_pCombo.setBackgroundDrawable(colorDrawable);
                        PDFLayoutView.this.m_pCombo.setWidth((int) (PDFLayoutView.this.m_annot_rect[2] - PDFLayoutView.this.m_annot_rect[0]));
                        if (((PDFLayoutView.this.m_annot_rect[3] - PDFLayoutView.this.m_annot_rect[1]) - 4.0f) * iGetComboItemCount > 250.0f) {
                            PDFLayoutView.this.m_pCombo.setHeight(250);
                        } else {
                            PDFLayoutView.this.m_pCombo.setHeight(((int) ((PDFLayoutView.this.m_annot_rect[3] - PDFLayoutView.this.m_annot_rect[1]) - 4.0f)) * iGetComboItemCount);
                        }
                        ComboList comboList = (ComboList) PDFLayoutView.this.m_pCombo.getContentView().findViewById(R.id.annot_combo);
                        comboList.set_opts(strArr);
                        comboList.setOnItemClickListener(new d());
                        PDFLayoutView.this.m_edit_type = 2;
                        PDFLayoutView.this.m_combo_item = -1;
                        PDFLayoutView.this.m_pCombo.setOnDismissListener(new e());
                        PopupWindow popupWindow = PDFLayoutView.this.m_pCombo;
                        PDFLayoutView pDFLayoutView9 = PDFLayoutView.this;
                        popupWindow.showAtLocation(pDFLayoutView9, 0, ((int) pDFLayoutView9.m_annot_rect[0]) + iArr[0], (int) (PDFLayoutView.this.m_annot_rect[3] + iArr[1]));
                    } catch (Exception unused) {
                    }
                } else if (PDFLayoutView.this.PDFCanSave() && PDFLayoutView.this.m_annot.GetListItemCount() >= 0) {
                    onListAnnot();
                } else if (PDFLayoutView.this.PDFCanSave() && PDFLayoutView.this.m_annot.GetFieldType() == 4 && Global.sEnableGraphicalSignature) {
                    handleSignatureField();
                } else if (PDFLayoutView.this.m_annot.GetURI() != null && Global.g_auto_launch_link && PDFLayoutView.this.m_listener != null) {
                    PDFLayoutView.this.m_listener.OnPDFOpenURI(PDFLayoutView.this.m_annot.GetURI());
                    PDFLayoutView.this.PDFEndAnnot();
                } else if (PDFLayoutView.this.m_listener != null) {
                    PDFLayoutView.this.m_listener.OnPDFAnnotTapped(PDFLayoutView.this.m_annot_pos.pageno, PDFLayoutView.this.m_annot);
                    if (PDFLayoutView.this.PDFCanSave() && PDFLayoutView.this.m_aMenu != null) {
                        PDFLayoutView.this.m_aMenu.show(PDFLayoutView.this.m_annot, PDFLayoutView.this.m_annot_rect, new f());
                    }
                }
                PDFLayoutView.this.invalidate();
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public class a implements PopupEditAct.ActRetListener {
        public a() {
        }

        @Override // com.radaee.util.PopupEditAct.ActRetListener
        public final void OnEditValue(String str) {
            if (PDFLayoutView.this.m_annot != null) {
                PDFLayoutView.this.m_annot.SetEditText(str);
                PDFLayoutView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                if (PDFLayoutView.this.m_annot != null && Global.sExecuteAnnotJS) {
                    PDFLayoutView.this.executeAnnotJS();
                }
                PDFLayoutView pDFLayoutView = PDFLayoutView.this;
                pDFLayoutView.m_layout.vRenderSync(pDFLayoutView.m_annot_page);
                if (PDFLayoutView.this.m_listener != null) {
                    PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
                }
                PDFLayoutView.this.PDFEndAnnot();
                PDFLayoutView.this.m_edit_type = 0;
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ EditText b;

        public b(EditText editText, EditText editText2) {
            this.a = editText;
            this.b = editText2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            String string = this.a.getText().toString();
            String string2 = this.b.getText().toString();
            PDFLayoutView.this.m_annot.SetPopupSubject(string);
            PDFLayoutView.this.m_annot.SetPopupText(string2);
            PDFLayoutView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
            dialogInterface.dismiss();
            if (PDFLayoutView.this.m_listener != null) {
                PDFLayoutView.this.m_listener.OnPDFPageModified(PDFLayoutView.this.m_annot_page.GetPageNo());
            }
            PDFLayoutView.this.PDFEndAnnot();
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            PDFLayoutView.this.PDFEndAnnot();
        }
    }

    public class d implements Document.PDFJSDelegate {
        public d() {
        }

        @Override // com.radaee.pdf.Document.PDFJSDelegate
        public final int OnAlert(int i, String str, String str2) {
            return 1;
        }

        @Override // com.radaee.pdf.Document.PDFJSDelegate
        public final void OnConsole(int i, String str) {
        }

        @Override // com.radaee.pdf.Document.PDFJSDelegate
        public final boolean OnDocClose() {
            return false;
        }

        @Override // com.radaee.pdf.Document.PDFJSDelegate
        public final String OnTmpFile() {
            PDFLayoutView.access$1408();
            return Global.tmp_path + "/" + PDFLayoutView.tmp_idx + ".tmp";
        }

        @Override // com.radaee.pdf.Document.PDFJSDelegate
        public final void OnUncaughtException(int i, String str) {
        }
    }

    public PDFLayoutView(Context context) {
        super(context);
        this.m_bmp_format = Bitmap.Config.ALPHA_8;
        this.m_status = 0;
        this.m_zooming = false;
        this.m_pageno = 0;
        this.m_goto_pos = null;
        this.m_gesture = null;
        this.m_annot = null;
        this.m_annot_pos = null;
        this.m_annot_page = null;
        this.mReadOnly = false;
        this.m_ink = null;
        this.m_icon = null;
        this.m_dicon = null;
        this.m_sel = null;
        this.m_edit_type = 0;
        this.m_combo_item = -1;
        this.m_pCombo = null;
        this.m_aMenu = null;
        this.m_sel_icon1 = null;
        this.m_sel_icon2 = null;
        this.m_opstack = new PDFLayoutOPStack();
        this.m_info = new ActivityManager.MemoryInfo();
        this.m_info_paint = new Paint();
        this.m_hold = false;
        this.m_doc = null;
        this.m_gesture = new GestureDetector(context, new PDFGestureListener());
        setBackgroundColor(Global.readerViewBgColor);
        if (Global.debug_mode) {
            this.m_amgr = (ActivityManager) context.getSystemService("activity");
            this.m_info_paint.setARGB(255, 255, 0, 0);
            this.m_info_paint.setTextSize(30.0f);
        }
    }

    public static /* synthetic */ int access$1408() {
        int i = tmp_idx;
        tmp_idx = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeAnnotJS() {
        if (!TextUtils.isEmpty(this.m_annot.GetJS())) {
            runJS(this.m_annot.GetJS());
        }
        if (TextUtils.isEmpty(this.m_annot.GetAdditionalJS(1))) {
            return;
        }
        runJS(this.m_annot.GetAdditionalJS(1));
    }

    private void onAnnotCreated(Page.Annotation annotation) {
        if (annotation != null) {
            annotation.SetModifyDate(CommonUtil.getCurrentDate());
            if (TextUtils.isEmpty(Global.sAnnotAuthor)) {
                return;
            }
            annotation.SetPopupLabel(Global.sAnnotAuthor);
        }
    }

    private void onDrawAnnot(Canvas canvas) {
        if (this.m_status == 100 && Global.highlight_annotation) {
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.0f);
            paint.setARGB(128, 0, 0, 0);
            float[] fArr = this.m_annot_rect;
            canvas.drawRect(fArr[0], fArr[1], fArr[2], fArr[3], paint);
        }
    }

    private void onDrawEditbox(Canvas canvas) {
        float[] fArr;
        if (this.m_status != 9 || (fArr = this.m_rects) == null) {
            return;
        }
        int length = fArr.length;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(3.0f);
        paint.setARGB(128, 255, 0, 0);
        for (int i = 0; i < length; i += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i2 = i + 2;
            if (fArr3[i] > fArr3[i2]) {
                fArr2[0] = fArr3[i2];
                fArr2[2] = fArr3[i];
            } else {
                fArr2[0] = fArr3[i];
                fArr2[2] = fArr3[i2];
            }
            int i3 = i + 1;
            int i4 = i + 3;
            if (fArr3[i3] > fArr3[i4]) {
                fArr2[1] = fArr3[i4];
                fArr2[3] = fArr3[i3];
            } else {
                fArr2[1] = fArr3[i3];
                fArr2[3] = fArr3[i4];
            }
            canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], paint);
        }
    }

    private void onDrawEllipse(Canvas canvas) {
        float[] fArr;
        if (this.m_status != 5 || (fArr = this.m_rects) == null) {
            return;
        }
        int length = fArr.length;
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Global.ellipse_annot_width);
        int i = Global.ellipse_annot_color;
        paint.setARGB((i >> 24) & 255, (i >> 16) & 255, (i >> 8) & 255, i & 255);
        paint2.setStyle(Paint.Style.FILL);
        int i2 = Global.ellipse_annot_fill_color;
        paint2.setARGB((i2 >> 24) & 255, (i2 >> 16) & 255, (i2 >> 8) & 255, i2 & 255);
        for (int i3 = 0; i3 < length; i3 += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i4 = i3 + 2;
            if (fArr3[i3] > fArr3[i4]) {
                fArr2[0] = fArr3[i4];
                fArr2[2] = fArr3[i3];
            } else {
                fArr2[0] = fArr3[i3];
                fArr2[2] = fArr3[i4];
            }
            int i5 = i3 + 1;
            int i6 = i3 + 3;
            if (fArr3[i5] > fArr3[i6]) {
                fArr2[1] = fArr3[i6];
                fArr2[3] = fArr3[i5];
            } else {
                fArr2[1] = fArr3[i5];
                fArr2[3] = fArr3[i6];
            }
            RectF rectF = new RectF();
            rectF.left = fArr2[0];
            rectF.top = fArr2[1];
            rectF.right = fArr2[2];
            rectF.bottom = fArr2[3];
            canvas.drawOval(rectF, paint);
            rectF.left += 1.5f;
            rectF.top += 1.5f;
            rectF.right -= 1.5f;
            rectF.bottom -= 1.5f;
            canvas.drawOval(rectF, paint2);
        }
    }

    private void onDrawLine(Canvas canvas) {
        float[] fArr;
        if (this.m_status != 7 || (fArr = this.m_rects) == null) {
            return;
        }
        int length = fArr.length;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Global.line_annot_width);
        int i = Global.line_annot_color;
        paint.setARGB((i >> 24) & 255, (i >> 16) & 255, (i >> 8) & 255, i & 255);
        for (int i2 = 0; i2 < length; i2 += 4) {
            float[] fArr2 = this.m_rects;
            canvas.drawLine(fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3], paint);
        }
    }

    private void onDrawPolygon(Canvas canvas) {
        if (this.m_status != 10 || this.m_polygon == null) {
            return;
        }
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Global.line_annot_color);
        paint.setStrokeWidth(Global.line_annot_width);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStrokeJoin(Paint.Join.BEVEL);
        this.m_polygon.OnDraw(canvas, 0.0f, 0.0f, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Global.line_annot_fill_color);
        if (this.m_polygon.GetNodeCount() > 2) {
            this.m_polygon.OnDraw(canvas, 0.0f, 0.0f, paint);
        }
        this.m_polygon.onDrawPoint(canvas, 0.0f, 0.0f, CommonUtil.dp2px(getContext(), 4.0f), paint);
    }

    private void onDrawPolyline(Canvas canvas) {
        if (this.m_status != 11 || this.m_polygon == null) {
            return;
        }
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Global.line_annot_color);
        paint.setStrokeWidth(Global.line_annot_width);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStrokeJoin(Paint.Join.BEVEL);
        this.m_polygon.OnDraw(canvas, 0.0f, 0.0f, paint);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Global.line_annot_fill_color);
        this.m_polygon.onDrawPoint(canvas, 0.0f, 0.0f, CommonUtil.dp2px(getContext(), 4.0f), paint);
    }

    private void onDrawRect(Canvas canvas) {
        float[] fArr;
        if (this.m_status != 4 || (fArr = this.m_rects) == null) {
            return;
        }
        int length = fArr.length;
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Global.rect_annot_width);
        int i = Global.rect_annot_color;
        paint.setARGB((i >> 24) & 255, (i >> 16) & 255, (i >> 8) & 255, i & 255);
        paint2.setStyle(Paint.Style.FILL);
        int i2 = Global.rect_annot_fill_color;
        paint2.setARGB((i2 >> 24) & 255, (i2 >> 16) & 255, (i2 >> 8) & 255, i2 & 255);
        for (int i3 = 0; i3 < length; i3 += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i4 = i3 + 2;
            if (fArr3[i3] > fArr3[i4]) {
                fArr2[0] = fArr3[i4];
                fArr2[2] = fArr3[i3];
            } else {
                fArr2[0] = fArr3[i3];
                fArr2[2] = fArr3[i4];
            }
            int i5 = i3 + 1;
            int i6 = i3 + 3;
            if (fArr3[i5] > fArr3[i6]) {
                fArr2[1] = fArr3[i6];
                fArr2[3] = fArr3[i5];
            } else {
                fArr2[1] = fArr3[i5];
                fArr2[3] = fArr3[i6];
            }
            canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], paint);
            canvas.drawRect(fArr2[0] + 1.5f, fArr2[1] + 1.5f, fArr2[2] - 1.5f, fArr2[3] - 1.5f, paint2);
        }
    }

    private void onDrawSelect(Canvas canvas) {
        VPage vPage;
        if (this.m_status != 2 || this.m_sel == null || (vPage = this.m_annot_page) == null) {
            return;
        }
        int iGetVX = vPage.GetVX(0.0f) - this.m_layout.vGetX();
        VPage vPage2 = this.m_annot_page;
        int iGetVY = vPage2.GetVY(this.m_doc.GetPageHeight(vPage2.GetPageNo())) - this.m_layout.vGetY();
        float fVGetScale = this.m_layout.vGetScale();
        float fGetPageHeight = this.m_doc.GetPageHeight(this.m_annot_page.GetPageNo());
        this.m_sel.DrawSel(canvas, fVGetScale, fGetPageHeight, iGetVX, iGetVY);
        int[] iArrGetRect1 = this.m_sel.GetRect1(fVGetScale, fGetPageHeight, iGetVX, iGetVY);
        int[] iArrGetRect2 = this.m_sel.GetRect2(fVGetScale, fGetPageHeight, iGetVX, iGetVY);
        if (iArrGetRect1 == null || iArrGetRect2 == null || !Global.useSelIcons) {
            return;
        }
        canvas.drawBitmap(this.m_sel_icon1, iArrGetRect1[0] - r2.getWidth(), iArrGetRect1[1] - this.m_sel_icon1.getHeight(), (Paint) null);
        canvas.drawBitmap(this.m_sel_icon2, iArrGetRect2[2], iArrGetRect2[3], (Paint) null);
    }

    private void onDrawStamp(Canvas canvas) {
        float[] fArr;
        if (this.m_status != 8 || (fArr = this.m_rects) == null) {
            return;
        }
        int length = fArr.length;
        for (int i = 0; i < length; i += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i2 = i + 2;
            if (fArr3[i] > fArr3[i2]) {
                fArr2[0] = fArr3[i2];
                fArr2[2] = fArr3[i];
            } else {
                fArr2[0] = fArr3[i];
                fArr2[2] = fArr3[i2];
            }
            int i3 = i + 1;
            int i4 = i + 3;
            if (fArr3[i3] > fArr3[i4]) {
                fArr2[1] = fArr3[i4];
                fArr2[3] = fArr3[i3];
            } else {
                fArr2[1] = fArr3[i3];
                fArr2[3] = fArr3[i4];
            }
            if (this.m_icon != null) {
                Rect rect = new Rect();
                rect.left = (int) fArr2[0];
                rect.top = (int) fArr2[1];
                rect.right = (int) fArr2[2];
                rect.bottom = (int) fArr2[3];
                canvas.drawBitmap(this.m_icon, (Rect) null, rect, (Paint) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEditAnnot() {
        try {
            getLocationOnScreen(new int[2]);
            Intent intent = new Intent(getContext(), (Class<?>) PopupEditAct.class);
            intent.putExtra("txt", this.m_annot.GetEditText());
            intent.putExtra("x", this.m_annot_rect[0] + r1[0]);
            intent.putExtra("y", this.m_annot_rect[1] + r1[1]);
            float[] fArr = this.m_annot_rect;
            intent.putExtra("w", fArr[2] - fArr[0]);
            float[] fArr2 = this.m_annot_rect;
            intent.putExtra("h", fArr2[3] - fArr2[1]);
            intent.putExtra("type", this.m_annot.GetEditType());
            intent.putExtra("max", this.m_annot.GetEditMaxlen());
            intent.putExtra(zn.COL_SIZE, this.m_annot.GetEditTextSize() * this.m_layout.vGetScale());
            this.m_edit_type = 1;
            PopupEditAct.ms_listener = new a();
            getContext().startActivity(intent);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchAnnot(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 597
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.PDFLayoutView.onTouchAnnot(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchEditbox(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.PDFLayoutView.onTouchEditbox(android.view.MotionEvent):boolean");
    }

    private boolean onTouchEllipse(MotionEvent motionEvent) {
        int i = 0;
        if (this.m_status != 5) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i < length) {
                fArr2[i] = this.m_rects[i];
                i++;
            }
            fArr2[i + 0] = motionEvent.getX();
            fArr2[i + 1] = motionEvent.getY();
            fArr2[i + 2] = motionEvent.getX();
            fArr2[i + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        invalidate();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchInk(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r4.m_status
            r1 = 3
            if (r0 == r1) goto L7
            r5 = 0
            return r5
        L7:
            int r0 = r5.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L32
            if (r0 == r2) goto L24
            r3 = 2
            if (r0 == r3) goto L16
            if (r0 == r1) goto L24
            goto L5d
        L16:
            com.radaee.pdf.Ink r0 = r4.m_ink
            float r1 = r5.getX()
            float r5 = r5.getY()
            r0.OnMove(r1, r5)
            goto L5d
        L24:
            com.radaee.pdf.Ink r0 = r4.m_ink
            float r1 = r5.getX()
            float r5 = r5.getY()
            r0.OnUp(r1, r5)
            goto L5d
        L32:
            com.radaee.view.VPage r0 = r4.m_annot_page
            if (r0 != 0) goto L50
            com.radaee.view.PDFLayout r0 = r4.m_layout
            float r1 = r5.getX()
            int r1 = (int) r1
            float r3 = r5.getY()
            int r3 = (int) r3
            com.radaee.view.PDFLayout$PDFPos r0 = r0.vGetPos(r1, r3)
            com.radaee.view.PDFLayout r1 = r4.m_layout
            int r0 = r0.pageno
            com.radaee.view.VPage r0 = r1.vGetPage(r0)
            r4.m_annot_page = r0
        L50:
            com.radaee.pdf.Ink r0 = r4.m_ink
            float r1 = r5.getX()
            float r5 = r5.getY()
            r0.OnDown(r1, r5)
        L5d:
            r4.invalidate()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.PDFLayoutView.onTouchInk(android.view.MotionEvent):boolean");
    }

    private boolean onTouchLine(MotionEvent motionEvent) {
        int i = 0;
        if (this.m_status != 7) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i < length) {
                fArr2[i] = this.m_rects[i];
                i++;
            }
            fArr2[i + 0] = motionEvent.getX();
            fArr2[i + 1] = motionEvent.getY();
            fArr2[i + 2] = motionEvent.getX();
            fArr2[i + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        invalidate();
        return true;
    }

    private boolean onTouchNote(MotionEvent motionEvent) {
        if (this.m_status != 6) {
            return false;
        }
        if (motionEvent.getActionMasked() == 1) {
            PDFLayout.PDFPos pDFPosVGetPos = this.m_layout.vGetPos((int) motionEvent.getX(), (int) motionEvent.getY());
            VPage vPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
            Page pageGetPage = this.m_doc.GetPage(vPageVGetPage.GetPageNo());
            if (pageGetPage != null) {
                pageGetPage.ObjsStart();
                VPage[] vPageArr = this.m_note_pages;
                if (vPageArr == null) {
                    this.m_note_pages = new VPage[]{vPageVGetPage};
                    this.m_note_indecs = new int[]{pageGetPage.GetAnnotCount()};
                } else {
                    int length = vPageArr.length;
                    int i = 0;
                    while (i < length && this.m_note_pages[i] != vPageVGetPage) {
                        i++;
                    }
                    if (i >= length) {
                        int i2 = length + 1;
                        VPage[] vPageArr2 = new VPage[i2];
                        int[] iArr = new int[i2];
                        for (int i3 = 0; i3 < length; i3++) {
                            vPageArr2[i3] = this.m_note_pages[i3];
                            iArr[i3] = this.m_note_indecs[i3];
                        }
                        vPageArr2[length] = vPageVGetPage;
                        iArr[length] = pageGetPage.GetAnnotCount();
                        this.m_note_pages = vPageArr2;
                        this.m_note_indecs = iArr;
                    }
                }
                pageGetPage.AddAnnotText(new float[]{pDFPosVGetPos.x, pDFPosVGetPos.y});
                onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                this.m_layout.vRenderSync(vPageVGetPage);
                invalidate();
                pageGetPage.Close();
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(vPageVGetPage.GetPageNo());
                }
            }
        }
        return true;
    }

    private boolean onTouchPolygon(MotionEvent motionEvent) {
        if (this.m_status != 10) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            if (this.m_annot_page == null) {
                this.m_annot_page = this.m_layout.vGetPage(this.m_layout.vGetPos((int) motionEvent.getX(), (int) motionEvent.getY()).pageno);
            }
            if (this.m_polygon.GetNodeCount() < 1) {
                this.m_polygon.MoveTo(motionEvent.getX(), motionEvent.getY());
            } else {
                this.m_polygon.LineTo(motionEvent.getX(), motionEvent.getY());
            }
        }
        invalidate();
        return true;
    }

    private boolean onTouchPolyline(MotionEvent motionEvent) {
        if (this.m_status != 11) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            if (this.m_annot_page == null) {
                this.m_annot_page = this.m_layout.vGetPage(this.m_layout.vGetPos((int) motionEvent.getX(), (int) motionEvent.getY()).pageno);
            }
            if (this.m_polygon.GetNodeCount() < 1) {
                this.m_polygon.MoveTo(motionEvent.getX(), motionEvent.getY());
            } else {
                this.m_polygon.LineTo(motionEvent.getX(), motionEvent.getY());
            }
        }
        invalidate();
        return true;
    }

    private boolean onTouchRect(MotionEvent motionEvent) {
        int i = 0;
        if (this.m_status != 4) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i < length) {
                fArr2[i] = this.m_rects[i];
                i++;
            }
            fArr2[i + 0] = motionEvent.getX();
            fArr2[i + 1] = motionEvent.getY();
            fArr2[i + 2] = motionEvent.getX();
            fArr2[i + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        invalidate();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchSelect(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.PDFLayoutView.onTouchSelect(android.view.MotionEvent):boolean");
    }

    private boolean onTouchStamp(MotionEvent motionEvent) {
        int i = 0;
        if (this.m_status != 8) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i < length) {
                fArr2[i] = this.m_rects[i];
                i++;
            }
            fArr2[i + 0] = motionEvent.getX();
            fArr2[i + 1] = motionEvent.getY();
            fArr2[i + 2] = motionEvent.getX();
            fArr2[i + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        invalidate();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchZoom(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r7.m_status
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L7
            return r1
        L7:
            int r0 = r8.getActionMasked()
            r3 = 2
            if (r0 == r2) goto L55
            if (r0 == r3) goto L18
            r4 = 3
            if (r0 == r4) goto L55
            r4 = 6
            if (r0 == r4) goto L55
            goto Laa
        L18:
            int r0 = r7.m_status
            if (r0 != r2) goto Laa
            int r0 = r8.getPointerCount()
            if (r0 < r3) goto Laa
            float r0 = r8.getX(r1)
            float r3 = r8.getX(r2)
            float r0 = r0 - r3
            float r1 = r8.getY(r1)
            float r8 = r8.getY(r2)
            float r1 = r1 - r8
            float r0 = r0 * r0
            float r1 = r1 * r1
            float r1 = r1 + r0
            float r8 = com.radaee.pdf.Global.sqrtf(r1)
            com.radaee.view.PDFLayout r0 = r7.m_layout
            float r1 = r7.m_hold_x
            int r1 = (int) r1
            float r3 = r7.m_hold_y
            int r3 = (int) r3
            com.radaee.view.PDFLayout$PDFPos r4 = r7.m_zoom_pos
            float r5 = r7.m_zoom_scale
            float r5 = r5 * r8
            float r8 = r7.m_zoom_dis0
            float r5 = r5 / r8
            r0.vZoomSet(r1, r3, r4, r5)
            r7.invalidate()
            goto Laa
        L55:
            int r0 = r7.m_status
            if (r0 != r2) goto Laa
            int r0 = r8.getPointerCount()
            if (r0 != r3) goto Laa
            float r0 = r8.getX(r1)
            float r3 = r8.getX(r2)
            float r0 = r0 - r3
            float r3 = r8.getY(r1)
            float r8 = r8.getY(r2)
            float r3 = r3 - r8
            float r0 = r0 * r0
            float r3 = r3 * r3
            float r3 = r3 + r0
            float r8 = com.radaee.pdf.Global.sqrtf(r3)
            com.radaee.view.PDFLayout r0 = r7.m_layout
            float r3 = r7.m_hold_x
            int r3 = (int) r3
            float r4 = r7.m_hold_y
            int r4 = (int) r4
            com.radaee.view.PDFLayout$PDFPos r5 = r7.m_zoom_pos
            float r6 = r7.m_zoom_scale
            float r6 = r6 * r8
            float r8 = r7.m_zoom_dis0
            float r6 = r6 / r8
            r0.vZoomSet(r3, r4, r5, r6)
            r8 = -971227136(0xffffffffc61c4000, float:-10000.0)
            r7.m_hold_x = r8
            r7.m_hold_y = r8
            r7.m_status = r1
            r7.m_zooming = r2
            com.radaee.view.PDFLayout r8 = r7.m_layout
            r8.vZoomConfirmed()
            r7.invalidate()
            r7.m_hold = r1
            com.radaee.view.ILayoutView$PDFLayoutListener r8 = r7.m_listener
            if (r8 == 0) goto Laa
            r8.OnPDFZoomEnd()
        Laa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.PDFLayoutView.onTouchZoom(android.view.MotionEvent):boolean");
    }

    private void runJS(String str) {
        try {
            this.m_doc.RunJS(str, new d());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void BundleRestorePos(Bundle bundle) {
        if (this.m_layout != null) {
            PDFLayout.PDFPos pDFPos = new PDFLayout.PDFPos();
            pDFPos.pageno = bundle.getInt("view_page");
            pDFPos.x = bundle.getFloat("view_x");
            pDFPos.y = bundle.getFloat("view_y");
            if (this.m_layout.vGetHeight() <= 0 || this.m_layout.vGetWidth() <= 0) {
                this.m_goto_pos = pDFPos;
            } else {
                this.m_layout.vSetPos(0, 0, pDFPos);
                invalidate();
            }
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void BundleSavePos(Bundle bundle) {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            PDFLayout.PDFPos pDFPosVGetPos = pDFLayout.vGetPos(0, 0);
            bundle.putInt("view_page", pDFPosVGetPos.pageno);
            bundle.putFloat("view_x", pDFPosVGetPos.x);
            bundle.putFloat("view_y", pDFPosVGetPos.y);
        }
    }

    @Override // com.radaee.view.ILayoutView
    public int GetScreenX(float f, int i) {
        return this.m_layout.vGetPage(i).GetVX(f) - this.m_layout.vGetX();
    }

    @Override // com.radaee.view.ILayoutView
    public int GetScreenY(float f, int i) {
        return this.m_layout.vGetPage(i).GetVY(f) - this.m_layout.vGetY();
    }

    @Override // com.radaee.view.PDFLayout.LayoutListener
    public void OnCacheRendered(int i) {
        invalidate();
    }

    @Override // com.radaee.view.PDFLayout.LayoutListener
    public void OnFound(boolean z) {
        if (z) {
            invalidate();
        } else {
            Toast.makeText(getContext(), R.string.no_more_found, 0).show();
        }
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFSearchFinished(z);
        }
    }

    @Override // com.radaee.view.PDFLayout.LayoutListener
    public void OnPageChanged(int i) {
        this.m_pageno = i;
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFPageChanged(i);
        }
    }

    @Override // com.radaee.view.PDFLayout.LayoutListener
    public void OnPageDisplayed(Canvas canvas, VPage vPage) {
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFPageDisplayed(canvas, vPage);
        }
    }

    @Override // com.radaee.view.PDFLayout.LayoutListener
    public void OnPageRendered(int i) {
        PDFLayout pDFLayout;
        invalidate();
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener == null || (pDFLayout = this.m_layout) == null) {
            return;
        }
        pDFLayoutListener.OnPDFPageRendered(pDFLayout.vGetPage(i));
    }

    @Override // com.radaee.view.PDFLayout.LayoutListener
    public void OnTimer() {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null && this.m_zooming && pDFLayout.vZoomEnd()) {
            this.m_zooming = false;
            invalidate();
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFAddAnnotRect(float f, float f2, float f3, float f4, int i) {
        VPage vPageVGetPage = this.m_layout.vGetPage(i);
        Page pageGetPage = this.m_doc.GetPage(i);
        pageGetPage.ObjsStart();
        pageGetPage.AddAnnotRect(new float[]{f, f2, f + f3, f2 + f4}, vPageVGetPage.ToPDFSize(Global.rect_annot_width), Global.rect_annot_color, Global.rect_annot_fill_color);
        pageGetPage.Close();
        this.m_layout.vRenderSync(vPageVGetPage);
    }

    @Override // com.radaee.view.ILayoutView
    public final boolean PDFCanSave() {
        return !this.mReadOnly && this.m_doc.CanSave();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFCancelAnnot() {
        if (this.m_status == 6) {
            PDFSetNote(2);
        }
        if (this.m_status == 4) {
            PDFSetRect(2);
        }
        if (this.m_status == 3) {
            PDFSetInk(2);
        }
        if (this.m_status == 7) {
            PDFSetLine(2);
        }
        if (this.m_status == 8) {
            PDFSetStamp(2);
        }
        if (this.m_status == 5) {
            PDFSetEllipse(2);
        }
        if (this.m_status == 9) {
            PDFSetEditbox(2);
        }
        if (this.m_status == 10) {
            PDFSetPolygon(2);
        }
        if (this.m_status == 11) {
            PDFSetPolyline(2);
        }
        if (this.m_status == 100) {
            PDFEndAnnot();
        }
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFClose() {
        if (this.m_layout != null) {
            PDFCancelAnnot();
            PDFEndAnnot();
            this.m_layout.vClose();
            this.m_layout = null;
            this.m_status = 0;
            this.m_zooming = false;
            this.m_pageno = -1;
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFEditAnnot() {
        if (this.m_status != 100) {
            return;
        }
        if (!PDFCanSave()) {
            Toast.makeText(getContext(), R.string.cannot_write_or_encrypted, 0).show();
            PDFEndAnnot();
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(getContext()).inflate(R.layout.dlg_note, (ViewGroup) null);
        EditText editText = (EditText) relativeLayout.findViewById(R.id.txt_subj);
        EditText editText2 = (EditText) relativeLayout.findViewById(R.id.txt_content);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setPositiveButton(R.string.ok, new b(editText, editText2));
        builder.setNegativeButton(R.string.cancel, new c());
        builder.setTitle(R.string.note_content);
        builder.setCancelable(false);
        builder.setView(relativeLayout);
        editText.setText(this.m_annot.GetPopupSubject());
        editText2.setText(this.m_annot.GetPopupText());
        editText.setEnabled((Global.g_annot_readonly && this.m_annot.IsReadOnly()) ? false : true);
        editText2.setEnabled((Global.g_annot_readonly && this.m_annot.IsReadOnly()) ? false : true);
        builder.create().show();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFEndAnnot() {
        if (this.m_status != 100) {
            return;
        }
        UIAnnotMenu uIAnnotMenu = this.m_aMenu;
        if (uIAnnotMenu != null) {
            uIAnnotMenu.hide();
        }
        this.m_annot_page = null;
        this.m_annot_pos = null;
        this.m_annot = null;
        invalidate();
        this.m_status = 0;
        try {
            PopupWindow popupWindow = this.m_pCombo;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            this.m_pCombo.dismiss();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.radaee.view.ILayoutView
    public final void PDFFind(int i) {
        this.m_layout.vFind(i);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFFindEnd() {
        this.m_layout.vFindEnd();
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public final void PDFFindStart(String str, boolean z, boolean z2) {
        this.m_layout.vFindStart(str, z, z2);
    }

    @Override // com.radaee.view.ILayoutView
    public final int PDFGetCurrPage() {
        return this.m_pageno;
    }

    @Override // com.radaee.view.ILayoutView
    public final Document PDFGetDoc() {
        return this.m_doc;
    }

    public float PDFGetMinScale() {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            return pDFLayout.vGetMinScale();
        }
        return 1.0f;
    }

    public final PDFLayout.PDFPos PDFGetPos(int i, int i2) {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            return pDFLayout.vGetPos(i, i2);
        }
        return null;
    }

    public float PDFGetScale() {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            return pDFLayout.vGetScale();
        }
        return 1.0f;
    }

    public float PDFGetX() {
        if (this.m_layout != null) {
            return r0.vGetX();
        }
        return 0.0f;
    }

    public float PDFGetY() {
        if (this.m_layout != null) {
            return r0.vGetY();
        }
        return 0.0f;
    }

    public float PDFGetZoom() {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            return pDFLayout.vGetZoom();
        }
        return 0.0f;
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFGotoPage(int i) {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout == null) {
            return;
        }
        if (pDFLayout.vGetHeight() > 0 && this.m_layout.vGetWidth() > 0) {
            this.m_layout.vGotoPage(i);
            invalidate();
            return;
        }
        PDFLayout.PDFPos pDFPos = new PDFLayout.PDFPos();
        this.m_goto_pos = pDFPos;
        pDFPos.pageno = i;
        pDFPos.x = 0.0f;
        pDFPos.y = this.m_doc.GetPageHeight(i) + 1.0f;
    }

    public boolean PDFIsOpen() {
        Document document;
        return (this.m_layout == null || (document = this.m_doc) == null || !document.IsOpened()) ? false : true;
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFOpen(Document document, ILayoutView.PDFLayoutListener pDFLayoutListener) {
        this.m_doc = document;
        this.m_listener = pDFLayoutListener;
        PDFSetView(Global.def_view);
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFPerformAnnot() {
        Page pageGetPage;
        ILayoutView.PDFLayoutListener pDFLayoutListener;
        if (this.m_status != 100 || (pageGetPage = this.m_doc.GetPage(this.m_annot_page.GetPageNo())) == null || this.m_annot == null) {
            return;
        }
        pageGetPage.ObjsStart();
        int iGetDest = this.m_annot.GetDest();
        if (iGetDest >= 0) {
            this.m_layout.vGotoPage(iGetDest);
            invalidate();
        }
        String strGetJS = this.m_annot.GetJS();
        if (Global.sExecuteAnnotJS) {
            executeAnnotJS();
        }
        ILayoutView.PDFLayoutListener pDFLayoutListener2 = this.m_listener;
        if (pDFLayoutListener2 != null && strGetJS != null) {
            pDFLayoutListener2.OnPDFOpenJS(strGetJS);
        }
        String strGetURI = this.m_annot.GetURI();
        ILayoutView.PDFLayoutListener pDFLayoutListener3 = this.m_listener;
        if (pDFLayoutListener3 != null && strGetURI != null) {
            pDFLayoutListener3.OnPDFOpenURI(strGetURI);
        }
        String strGetMovie = this.m_annot.GetMovie();
        if (strGetMovie != null) {
            int iLastIndexOf = strGetMovie.lastIndexOf(92);
            if (iLastIndexOf < 0) {
                iLastIndexOf = strGetMovie.lastIndexOf(47);
            }
            if (iLastIndexOf < 0) {
                iLastIndexOf = strGetMovie.lastIndexOf(58);
            }
            String str = Global.tmp_path + "/" + strGetMovie.substring(iLastIndexOf + 1);
            this.m_annot.GetMovieData(str);
            ILayoutView.PDFLayoutListener pDFLayoutListener4 = this.m_listener;
            if (pDFLayoutListener4 != null) {
                pDFLayoutListener4.OnPDFOpenMovie(str);
            }
        }
        String strGetSound = this.m_annot.GetSound();
        if (strGetSound != null) {
            int[] iArr = new int[4];
            int iLastIndexOf2 = strGetSound.lastIndexOf(92);
            if (iLastIndexOf2 < 0) {
                iLastIndexOf2 = strGetSound.lastIndexOf(47);
            }
            if (iLastIndexOf2 < 0) {
                iLastIndexOf2 = strGetSound.lastIndexOf(58);
            }
            String str2 = Global.tmp_path + "/" + strGetSound.substring(iLastIndexOf2 + 1);
            this.m_annot.GetSoundData(iArr, str2);
            ILayoutView.PDFLayoutListener pDFLayoutListener5 = this.m_listener;
            if (pDFLayoutListener5 != null) {
                pDFLayoutListener5.OnPDFOpenSound(iArr, str2);
            }
        }
        String strGetAttachment = this.m_annot.GetAttachment();
        if (strGetAttachment != null) {
            int iLastIndexOf3 = strGetAttachment.lastIndexOf(92);
            if (iLastIndexOf3 < 0) {
                iLastIndexOf3 = strGetAttachment.lastIndexOf(47);
            }
            if (iLastIndexOf3 < 0) {
                iLastIndexOf3 = strGetAttachment.lastIndexOf(58);
            }
            String str3 = Global.tmp_path + "/" + strGetAttachment.substring(iLastIndexOf3 + 1);
            this.m_annot.GetAttachmentData(str3);
            ILayoutView.PDFLayoutListener pDFLayoutListener6 = this.m_listener;
            if (pDFLayoutListener6 != null) {
                pDFLayoutListener6.OnPDFOpenAttachment(str3);
            }
        }
        String strGet3D = this.m_annot.Get3D();
        if (strGet3D != null) {
            int iLastIndexOf4 = strGet3D.lastIndexOf(92);
            if (iLastIndexOf4 < 0) {
                iLastIndexOf4 = strGet3D.lastIndexOf(47);
            }
            if (iLastIndexOf4 < 0) {
                iLastIndexOf4 = strGet3D.lastIndexOf(58);
            }
            String str4 = Global.tmp_path + "/" + strGet3D.substring(iLastIndexOf4 + 1);
            this.m_annot.Get3DData(str4);
            ILayoutView.PDFLayoutListener pDFLayoutListener7 = this.m_listener;
            if (pDFLayoutListener7 != null) {
                pDFLayoutListener7.OnPDFOpen3D(str4);
            }
        }
        if (this.m_annot.GetReset() && PDFCanSave()) {
            this.m_annot.SetReset();
            this.m_layout.vRenderSync(this.m_annot_page);
            ILayoutView.PDFLayoutListener pDFLayoutListener8 = this.m_listener;
            if (pDFLayoutListener8 != null) {
                pDFLayoutListener8.OnPDFPageModified(this.m_annot_page.GetPageNo());
            }
        }
        String strGetSubmitTarget = this.m_annot.GetSubmitTarget();
        if (strGetSubmitTarget != null && (pDFLayoutListener = this.m_listener) != null) {
            StringBuilder sbE = v1.e(strGetSubmitTarget, "?");
            sbE.append(this.m_annot.GetSubmitTarget());
            pDFLayoutListener.OnPDFOpenURI(sbE.toString());
        }
        pageGetPage.Close();
        PDFEndAnnot();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFRedo() {
        na2 na2VarRedo = this.m_opstack.redo();
        if (na2VarRedo == null) {
            Toast.makeText(getContext(), R.string.no_more_redo, 0).show();
            return;
        }
        na2VarRedo.b(this.m_doc);
        PDFGotoPage(na2VarRedo.a);
        PDFLayout pDFLayout = this.m_layout;
        pDFLayout.vRenderSync(pDFLayout.vGetPage(na2VarRedo.a));
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFRemoveAnnot() {
        if (this.m_status != 100) {
            return;
        }
        if (!PDFCanSave() || ((Global.g_annot_readonly && this.m_annot.IsReadOnly()) || (Global.g_annot_lock && this.m_annot.IsLocked()))) {
            Toast.makeText(getContext(), R.string.cannot_write_or_encrypted, 0).show();
            PDFEndAnnot();
            return;
        }
        Page pageGetPage = this.m_doc.GetPage(this.m_annot_page.GetPageNo());
        pageGetPage.ObjsStart();
        this.m_opstack.push(new ma2(this.m_annot_page.GetPageNo(), pageGetPage, this.m_annot.GetIndexInPage()));
        pageGetPage.Close();
        this.m_annot.RemoveFromPage();
        this.m_annot = null;
        this.m_layout.vRenderSync(this.m_annot_page);
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFPageModified(this.m_annot_page.GetPageNo());
        }
        PDFEndAnnot();
    }

    public void PDFRestoreView() {
        this.m_opstack = new PDFLayoutOPStack();
        int i = this.m_view_mode;
        if (i == 1) {
            this.m_layout = new PDFLayoutHorz(getContext());
        } else if (i == 6) {
            PDFLayoutDual pDFLayoutDual = new PDFLayoutDual(getContext());
            pDFLayoutDual.vSetLayoutPara(null, null, Global.rtol, false);
            this.m_layout = pDFLayoutDual;
        } else if (i == 3) {
            PDFLayoutDual pDFLayoutDual2 = new PDFLayoutDual(getContext());
            int iGetPageCount = this.m_doc.GetPageCount();
            boolean[] zArr = new boolean[iGetPageCount];
            for (int i2 = 0; i2 < iGetPageCount; i2++) {
                zArr[i2] = false;
            }
            pDFLayoutDual2.vSetLayoutPara(null, zArr, Global.rtol, false);
            this.m_layout = pDFLayoutDual2;
        } else if (i != 4) {
            this.m_layout = new PDFLayoutVert(getContext());
        } else {
            PDFLayoutDual pDFLayoutDual3 = new PDFLayoutDual(getContext());
            int iGetPageCount2 = this.m_doc.GetPageCount();
            boolean[] zArr2 = new boolean[iGetPageCount2];
            for (int i3 = 0; i3 < iGetPageCount2; i3++) {
                zArr2[i3] = true;
            }
            pDFLayoutDual3.vSetLayoutPara(null, zArr2, Global.rtol, false);
            this.m_layout = pDFLayoutDual3;
        }
        this.m_layout.vOpen(this.m_doc, this);
        Bitmap.Config config = this.m_bmp_format;
        if (config != Bitmap.Config.ALPHA_8) {
            this.m_layout.vSetBmpFormat(config);
            this.m_bmp_format = Bitmap.Config.ALPHA_8;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            this.m_layout.vResize(getWidth(), getHeight());
            PDFLayout.PDFPos pDFPos = this.m_goto_pos;
            if (pDFPos != null) {
                this.m_layout.vSetPos(0, 0, pDFPos);
                this.m_goto_pos = null;
                invalidate();
            } else {
                PDFLayout.PDFPos pDFPos2 = this.m_save_pos;
                if (pDFPos2 != null) {
                    int i4 = this.m_view_mode;
                    if (i4 == 3 || i4 == 4 || i4 == 6) {
                        this.m_layout.vGotoPage(pDFPos2.pageno);
                    } else {
                        this.m_layout.vSetPos(0, 0, pDFPos2);
                    }
                    this.m_layout.vMoveEnd();
                }
            }
        }
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public boolean PDFSave() {
        return this.m_doc.Save();
    }

    public void PDFSaveView() {
        int width = getWidth();
        int height = getHeight();
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            this.m_save_pos = pDFLayout.vGetPos(width >> 1, height >> 1);
        } else {
            this.m_save_pos = null;
        }
        PDFSetEditbox(2);
        PDFLayout pDFLayout2 = this.m_layout;
        if (pDFLayout2 != null) {
            this.m_layout = null;
            pDFLayout2.vClose();
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFScrolltoPage(int i) {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout == null) {
            return;
        }
        if (pDFLayout.vGetHeight() > 0 && this.m_layout.vGetWidth() > 0) {
            this.m_layout.vScrolltoPage(i);
            invalidate();
            return;
        }
        PDFLayout.PDFPos pDFPos = new PDFLayout.PDFPos();
        this.m_goto_pos = pDFPos;
        pDFPos.pageno = i;
        pDFPos.x = 0.0f;
        pDFPos.y = this.m_doc.GetPageHeight(i) + 1.0f;
    }

    @Override // com.radaee.view.ILayoutView
    public boolean PDFSetAttachment(String str) {
        ILayoutView.PDFLayoutListener pDFLayoutListener;
        Page pageGetPage = this.m_doc.GetPage(0);
        if (pageGetPage == null) {
            return false;
        }
        boolean zAddAnnotAttachment = pageGetPage.AddAnnotAttachment(str, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f});
        if (zAddAnnotAttachment && (pDFLayoutListener = this.m_listener) != null) {
            pDFLayoutListener.OnPDFPageModified(0);
        }
        pageGetPage.Close();
        return zAddAnnotAttachment;
    }

    public void PDFSetBmpFormat(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return;
        }
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            pDFLayout.vSetBmpFormat(config);
            this.m_bmp_format = Bitmap.Config.ALPHA_8;
            invalidate();
        } else if (this.m_bmp_format != config) {
            this.m_bmp_format = config;
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetEditbox(int i) {
        if (i == 0) {
            this.m_status = 9;
            return;
        }
        if (i != 1) {
            this.m_status = 0;
            this.m_rects = null;
            invalidate();
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            VPage[] vPageArr = new VPage[length];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3 += 4) {
                PDFLayout pDFLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i4 = i3 + 1;
                PDFLayout.PDFPos pDFPosVGetPos = pDFLayout.vGetPos((int) fArr2[i3], (int) fArr2[i4]);
                VPage vPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(vPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = vPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[4];
                    float[] fArr4 = this.m_rects;
                    int i5 = i3 + 2;
                    if (fArr4[i3] > fArr4[i5]) {
                        fArr3[0] = fArr4[i5];
                        fArr3[2] = fArr4[i3];
                    } else {
                        fArr3[0] = fArr4[i3];
                        fArr3[2] = fArr4[i5];
                    }
                    int i6 = i3 + 3;
                    if (fArr4[i4] > fArr4[i6]) {
                        fArr3[1] = fArr4[i6];
                        fArr3[3] = fArr4[i4];
                    } else {
                        fArr3[1] = fArr4[i4];
                        fArr3[3] = fArr4[i6];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    if (fArr3[2] - fArr3[0] < 80.0f) {
                        fArr3[2] = fArr3[0] + 80.0f;
                    }
                    if (fArr3[3] - fArr3[1] < 16.0f) {
                        fArr3[1] = fArr3[3] - 16.0f;
                    }
                    pageGetPage.AddAnnotEditbox(fArr3, SupportMenu.CATEGORY_MASK, vPageVGetPage.ToPDFSize(3.0f), 0, 12.0f, SupportMenu.CATEGORY_MASK);
                    matrixCreateInvertMatrix.Destroy();
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i2) {
                            vPageArr[i7] = vPageVGetPage;
                            i2++;
                            break;
                        } else if (vPageArr[i7] == vPageVGetPage) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    pageGetPage.Close();
                }
            }
            for (int i8 = 0; i8 < i2; i8++) {
                VPage vPage = vPageArr[i8];
                this.m_layout.vRenderSync(vPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(vPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetEllipse(int i) {
        if (i == 0) {
            this.m_status = 5;
            return;
        }
        if (i != 1) {
            this.m_status = 0;
            this.m_rects = null;
            invalidate();
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            VPage[] vPageArr = new VPage[length];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3 += 4) {
                PDFLayout pDFLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i4 = i3 + 1;
                PDFLayout.PDFPos pDFPosVGetPos = pDFLayout.vGetPos((int) fArr2[i3], (int) fArr2[i4]);
                VPage vPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(vPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = vPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[4];
                    float[] fArr4 = this.m_rects;
                    int i5 = i3 + 2;
                    if (fArr4[i3] > fArr4[i5]) {
                        fArr3[0] = fArr4[i5];
                        fArr3[2] = fArr4[i3];
                    } else {
                        fArr3[0] = fArr4[i3];
                        fArr3[2] = fArr4[i5];
                    }
                    int i6 = i3 + 3;
                    if (fArr4[i4] > fArr4[i6]) {
                        fArr3[1] = fArr4[i6];
                        fArr3[3] = fArr4[i4];
                    } else {
                        fArr3[1] = fArr4[i4];
                        fArr3[3] = fArr4[i6];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    pageGetPage.AddAnnotEllipse(fArr3, vPageVGetPage.ToPDFSize(Global.ellipse_annot_width), Global.ellipse_annot_color, Global.ellipse_annot_fill_color);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    pageGetPage.Close();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i2) {
                            vPageArr[i7] = vPageVGetPage;
                            i2++;
                            break;
                        } else if (vPageArr[i7] == vPageVGetPage) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
            for (int i8 = 0; i8 < i2; i8++) {
                VPage vPage = vPageArr[i8];
                this.m_layout.vRenderSync(vPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(vPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetInk(int i) {
        Page pageGetPage;
        if (i == 0) {
            this.m_status = 3;
            this.m_ink = new Ink(Global.inkWidth);
            return;
        }
        if (i != 1) {
            this.m_status = 0;
            this.m_ink.Destroy();
            this.m_ink = null;
            this.m_annot_page = null;
            invalidate();
            return;
        }
        this.m_status = 0;
        VPage vPage = this.m_annot_page;
        if (vPage != null && (pageGetPage = this.m_doc.GetPage(vPage.GetPageNo())) != null) {
            pageGetPage.ObjsStart();
            Matrix matrixCreateInvertMatrix = this.m_annot_page.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
            matrixCreateInvertMatrix.TransformInk(this.m_ink);
            pageGetPage.AddAnnotInk(this.m_ink);
            matrixCreateInvertMatrix.Destroy();
            onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
            this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, pageGetPage.GetAnnotCount() - 1));
            this.m_layout.vRenderSync(this.m_annot_page);
            pageGetPage.Close();
            ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
            if (pDFLayoutListener != null) {
                pDFLayoutListener.OnPDFPageModified(this.m_annot_page.GetPageNo());
            }
        }
        Ink ink = this.m_ink;
        if (ink != null) {
            ink.Destroy();
        }
        this.m_ink = null;
        this.m_annot_page = null;
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetLine(int i) {
        int i2;
        if (i == 0) {
            this.m_status = 7;
            return;
        }
        char c2 = 0;
        if (i != 1) {
            this.m_status = 0;
            this.m_rects = null;
            invalidate();
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            float[] fArr2 = new float[2];
            float[] fArr3 = new float[2];
            VPage[] vPageArr = new VPage[length];
            int i3 = 0;
            int i4 = 0;
            while (i4 < length) {
                PDFLayout pDFLayout = this.m_layout;
                float[] fArr4 = this.m_rects;
                int i5 = i4 + 1;
                PDFLayout.PDFPos pDFPosVGetPos = pDFLayout.vGetPos((int) fArr4[i4], (int) fArr4[i5]);
                VPage vPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                float[] fArr5 = this.m_rects;
                fArr2[c2] = fArr5[i4];
                fArr2[1] = fArr5[i5];
                fArr3[c2] = fArr5[i4 + 2];
                fArr3[1] = fArr5[i4 + 3];
                Page pageGetPage = this.m_doc.GetPage(vPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = vPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    matrixCreateInvertMatrix.TransformPoint(fArr2);
                    matrixCreateInvertMatrix.TransformPoint(fArr3);
                    int i6 = i3;
                    i2 = i4;
                    pageGetPage.AddAnnotLine(fArr2, fArr3, Global.line_annot_style1, Global.line_annot_style2, vPageVGetPage.ToPDFSize(Global.line_annot_width), Global.line_annot_color, Global.line_annot_fill_color);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    pageGetPage.Close();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i6) {
                            vPageArr[i7] = vPageVGetPage;
                            i3 = i6 + 1;
                            break;
                        } else {
                            if (vPageArr[i7] == vPageVGetPage) {
                                i3 = i6;
                                break;
                            }
                            i7++;
                        }
                    }
                } else {
                    i2 = i4;
                }
                i4 = i2 + 4;
                c2 = 0;
            }
            int i8 = i3;
            for (int i9 = 0; i9 < i8; i9++) {
                VPage vPage = vPageArr[i9];
                this.m_layout.vRenderSync(vPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(vPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetNote(int i) {
        VPage[] vPageArr;
        if (i == 0) {
            this.m_note_pages = null;
            this.m_note_indecs = null;
            this.m_status = 6;
            return;
        }
        if (i == 1) {
            if (this.m_listener != null && (vPageArr = this.m_note_pages) != null) {
                int length = vPageArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    this.m_listener.OnPDFPageModified(this.m_note_pages[i2].GetPageNo());
                }
            }
            this.m_note_pages = null;
            this.m_note_indecs = null;
            this.m_status = 0;
            return;
        }
        VPage[] vPageArr2 = this.m_note_pages;
        if (vPageArr2 != null) {
            int length2 = vPageArr2.length;
            for (int i3 = 0; i3 < length2; i3++) {
                VPage vPage = this.m_note_pages[i3];
                Page pageGetPage = this.m_doc.GetPage(vPage.GetPageNo());
                pageGetPage.ObjsStart();
                int i4 = this.m_note_indecs[i3];
                while (true) {
                    Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(i4);
                    if (annotationGetAnnot != null) {
                        annotationGetAnnot.RemoveFromPage();
                        this.m_opstack.undo();
                    }
                }
                pageGetPage.Close();
                this.m_layout.vRenderSync(vPage);
            }
            this.m_note_pages = null;
            this.m_note_indecs = null;
            invalidate();
        }
        this.m_status = 0;
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetPolygon(int i) {
        Page pageGetPage;
        if (i == 0) {
            this.m_status = 10;
            this.m_polygon = new Path();
            return;
        }
        if (i != 1) {
            this.m_status = 0;
            this.m_polygon.Destroy();
            this.m_polygon = null;
            this.m_annot_page = null;
            invalidate();
            return;
        }
        this.m_status = 0;
        VPage vPage = this.m_annot_page;
        if (vPage != null && (pageGetPage = this.m_doc.GetPage(vPage.GetPageNo())) != null && this.m_polygon.GetNodeCount() > 2) {
            pageGetPage.ObjsStart();
            Matrix matrixCreateInvertMatrix = this.m_annot_page.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
            matrixCreateInvertMatrix.TransformPath(this.m_polygon);
            pageGetPage.AddAnnotPolygon(this.m_polygon, Global.line_annot_color, Global.line_annot_fill_color, this.m_annot_page.ToPDFSize(Global.line_annot_width));
            matrixCreateInvertMatrix.Destroy();
            int iGetAnnotCount = pageGetPage.GetAnnotCount() - 1;
            onAnnotCreated(pageGetPage.GetAnnot(iGetAnnotCount));
            this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, iGetAnnotCount));
            this.m_layout.vRenderSync(this.m_annot_page);
            pageGetPage.Close();
            ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
            if (pDFLayoutListener != null) {
                pDFLayoutListener.OnPDFPageModified(this.m_annot_page.GetPageNo());
            }
        }
        Path path = this.m_polygon;
        if (path != null) {
            path.Destroy();
        }
        this.m_polygon = null;
        this.m_annot_page = null;
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetPolyline(int i) {
        Page pageGetPage;
        if (i == 0) {
            this.m_status = 11;
            this.m_polygon = new Path();
            return;
        }
        if (i != 1) {
            this.m_status = 0;
            this.m_polygon.Destroy();
            this.m_polygon = null;
            this.m_annot_page = null;
            invalidate();
            return;
        }
        this.m_status = 0;
        VPage vPage = this.m_annot_page;
        if (vPage != null && (pageGetPage = this.m_doc.GetPage(vPage.GetPageNo())) != null && this.m_polygon.GetNodeCount() > 1) {
            pageGetPage.ObjsStart();
            Matrix matrixCreateInvertMatrix = this.m_annot_page.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
            matrixCreateInvertMatrix.TransformPath(this.m_polygon);
            pageGetPage.AddAnnotPolyline(this.m_polygon, 0, 0, Global.line_annot_color, Global.line_annot_fill_color, this.m_annot_page.ToPDFSize(Global.line_annot_width));
            matrixCreateInvertMatrix.Destroy();
            int iGetAnnotCount = pageGetPage.GetAnnotCount() - 1;
            onAnnotCreated(pageGetPage.GetAnnot(iGetAnnotCount));
            this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, iGetAnnotCount));
            this.m_layout.vRenderSync(this.m_annot_page);
            pageGetPage.Close();
            ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
            if (pDFLayoutListener != null) {
                pDFLayoutListener.OnPDFPageModified(this.m_annot_page.GetPageNo());
            }
        }
        Path path = this.m_polygon;
        if (path != null) {
            path.Destroy();
        }
        this.m_polygon = null;
        this.m_annot_page = null;
        invalidate();
    }

    public final void PDFSetPos(PDFLayout.PDFPos pDFPos, int i, int i2) {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            pDFLayout.vSetPos(i, i2, pDFPos);
            invalidate();
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetRect(int i) {
        int i2 = 4;
        if (i == 0) {
            this.m_status = 4;
            return;
        }
        if (i != 1) {
            this.m_status = 0;
            this.m_rects = null;
            invalidate();
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            VPage[] vPageArr = new VPage[length];
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                PDFLayout pDFLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i5 = i3 + 1;
                PDFLayout.PDFPos pDFPosVGetPos = pDFLayout.vGetPos((int) fArr2[i3], (int) fArr2[i5]);
                VPage vPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(vPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = vPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[i2];
                    float[] fArr4 = this.m_rects;
                    int i6 = i3 + 2;
                    if (fArr4[i3] > fArr4[i6]) {
                        fArr3[0] = fArr4[i6];
                        fArr3[2] = fArr4[i3];
                    } else {
                        fArr3[0] = fArr4[i3];
                        fArr3[2] = fArr4[i6];
                    }
                    int i7 = i3 + 3;
                    if (fArr4[i5] > fArr4[i7]) {
                        fArr3[1] = fArr4[i7];
                        fArr3[3] = fArr4[i5];
                    } else {
                        fArr3[1] = fArr4[i5];
                        fArr3[3] = fArr4[i7];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    pageGetPage.AddAnnotRect(fArr3, vPageVGetPage.ToPDFSize(Global.rect_annot_width), Global.rect_annot_color, Global.rect_annot_fill_color);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i4) {
                            vPageArr[i8] = vPageVGetPage;
                            i4++;
                            break;
                        } else if (vPageArr[i8] == vPageVGetPage) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    pageGetPage.Close();
                }
                i3 += 4;
                i2 = 4;
            }
            for (int i9 = 0; i9 < i4; i9++) {
                VPage vPage = vPageArr[i9];
                this.m_layout.vRenderSync(vPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(vPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public boolean PDFSetSelMarkup(int i) {
        VSel vSel;
        if (this.m_status != 2 || (vSel = this.m_sel) == null || !vSel.SetSelMarkup(i)) {
            return false;
        }
        Page pageGetPage = this.m_sel.GetPage();
        onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
        this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, pageGetPage.GetAnnotCount() - 1));
        this.m_layout.vRenderSync(this.m_annot_page);
        invalidate();
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFPageModified(this.m_annot_page.GetPageNo());
        }
        return true;
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetSelect() {
        if (this.m_status != 2) {
            if (Global.useSelIcons) {
                this.m_sel_icon1 = BitmapFactory.decodeResource(getResources(), R.drawable.pt_start);
                this.m_sel_icon2 = BitmapFactory.decodeResource(getResources(), R.drawable.pt_end);
            }
            this.m_annot_page = null;
            this.m_status = 2;
            return;
        }
        if (Global.useSelIcons) {
            this.m_sel_icon1.recycle();
            this.m_sel_icon2.recycle();
            this.m_sel_icon1 = null;
            this.m_sel_icon2 = null;
        }
        this.m_annot_page = null;
        this.m_status = 0;
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetStamp(int i) {
        if (i == 0) {
            this.m_status = 8;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.pdf_custom_stamp);
            this.m_icon = bitmapDecodeResource;
            if (bitmapDecodeResource != null) {
                this.m_dicon = this.m_doc.NewImage(bitmapDecodeResource, true);
                return;
            }
            return;
        }
        if (i != 1) {
            this.m_status = 0;
            this.m_rects = null;
            invalidate();
            Bitmap bitmap = this.m_icon;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.m_icon = null;
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            VPage[] vPageArr = new VPage[length];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3 += 4) {
                PDFLayout pDFLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i4 = i3 + 1;
                PDFLayout.PDFPos pDFPosVGetPos = pDFLayout.vGetPos((int) fArr2[i3], (int) fArr2[i4]);
                VPage vPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(vPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    Matrix matrixCreateInvertMatrix = vPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[4];
                    float[] fArr4 = this.m_rects;
                    int i5 = i3 + 2;
                    if (fArr4[i3] > fArr4[i5]) {
                        fArr3[0] = fArr4[i5];
                        fArr3[2] = fArr4[i3];
                    } else {
                        fArr3[0] = fArr4[i3];
                        fArr3[2] = fArr4[i5];
                    }
                    int i6 = i3 + 3;
                    if (fArr4[i4] > fArr4[i6]) {
                        fArr3[1] = fArr4[i6];
                        fArr3[3] = fArr4[i4];
                    } else {
                        fArr3[1] = fArr4[i4];
                        fArr3[3] = fArr4[i6];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    pageGetPage.ObjsStart();
                    pageGetPage.AddAnnotBitmap(this.m_dicon, fArr3);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    pageGetPage.Close();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i2) {
                            vPageArr[i7] = vPageVGetPage;
                            i2++;
                            break;
                        } else if (vPageArr[i7] == vPageVGetPage) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                }
            }
            for (int i8 = 0; i8 < i2; i8++) {
                VPage vPage = vPageArr[i8];
                this.m_layout.vRenderSync(vPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(vPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        invalidate();
        Bitmap bitmap2 = this.m_icon;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.m_icon = null;
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFSetView(int i) {
        PDFLayout pDFLayout = this.m_layout;
        PDFLayout.PDFPos pDFPosVGetPos = pDFLayout != null ? pDFLayout.vGetPos(0, 0) : null;
        PDFClose();
        this.m_view_mode = i;
        if (i == 1) {
            this.m_layout = new PDFLayoutHorz(getContext());
        } else if (i == 6) {
            PDFLayoutDual pDFLayoutDual = new PDFLayoutDual(getContext());
            pDFLayoutDual.vSetLayoutPara(null, null, Global.rtol, false);
            this.m_layout = pDFLayoutDual;
        } else if (i == 3) {
            PDFLayoutDual pDFLayoutDual2 = new PDFLayoutDual(getContext());
            int iGetPageCount = this.m_doc.GetPageCount();
            boolean[] zArr = new boolean[iGetPageCount];
            for (int i2 = 0; i2 < iGetPageCount; i2++) {
                zArr[i2] = false;
            }
            pDFLayoutDual2.vSetLayoutPara(null, zArr, Global.rtol, false);
            this.m_layout = pDFLayoutDual2;
        } else if (i != 4) {
            this.m_layout = new PDFLayoutVert(getContext());
        } else {
            PDFLayoutDual pDFLayoutDual3 = new PDFLayoutDual(getContext());
            int iGetPageCount2 = this.m_doc.GetPageCount();
            boolean[] zArr2 = new boolean[iGetPageCount2];
            for (int i3 = 0; i3 < iGetPageCount2; i3++) {
                zArr2[i3] = true;
            }
            pDFLayoutDual3.vSetLayoutPara(null, zArr2, Global.rtol, false);
            this.m_layout = pDFLayoutDual3;
        }
        Global.def_view = i;
        this.m_layout.vOpen(this.m_doc, this);
        Bitmap.Config config = this.m_bmp_format;
        if (config != Bitmap.Config.ALPHA_8) {
            this.m_layout.vSetBmpFormat(config);
            this.m_bmp_format = Bitmap.Config.ALPHA_8;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            this.m_layout.vResize(getWidth(), getHeight());
            PDFLayout.PDFPos pDFPos = this.m_goto_pos;
            if (pDFPos != null) {
                this.m_layout.vSetPos(0, 0, pDFPos);
                this.m_goto_pos = null;
                invalidate();
            } else if (pDFPosVGetPos != null) {
                if (i == 3 || i == 4 || i == 6) {
                    this.m_layout.vGotoPage(pDFPosVGetPos.pageno);
                } else {
                    this.m_layout.vSetPos(0, 0, pDFPosVGetPos);
                }
                this.m_layout.vMoveEnd();
            }
        }
        invalidate();
    }

    public void PDFSetZoom(int i, int i2, PDFLayout.PDFPos pDFPos, float f) {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            pDFLayout.vZoomSet(i, i2, pDFPos, f);
        }
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFUndo() {
        na2 na2VarUndo = this.m_opstack.undo();
        if (na2VarUndo == null) {
            Toast.makeText(getContext(), R.string.no_more_undo, 0).show();
            return;
        }
        na2VarUndo.c(this.m_doc);
        PDFGotoPage(na2VarUndo.a);
        PDFLayout pDFLayout = this.m_layout;
        pDFLayout.vRenderSync(pDFLayout.vGetPage(na2VarUndo.a));
        invalidate();
    }

    @Override // com.radaee.view.ILayoutView
    public void PDFUpdateCurrPage() {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            pDFLayout.vRenderSync(pDFLayout.vGetPage(this.m_pageno));
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout == null || !pDFLayout.vScrollCompute()) {
            return;
        }
        invalidate();
    }

    public void finalize() throws Throwable {
        PDFClose();
        super.finalize();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void onDraw(Canvas canvas) {
        ActivityManager activityManager;
        Ink ink;
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            boolean z = true;
            if (!this.m_zooming && this.m_status != 1) {
                z = false;
            }
            pDFLayout.vDraw(canvas, z);
            onDrawSelect(canvas);
            onDrawRect(canvas);
            onDrawEllipse(canvas);
            onDrawAnnot(canvas);
            onDrawLine(canvas);
            onDrawStamp(canvas);
            onDrawEditbox(canvas);
            onDrawPolygon(canvas);
            onDrawPolyline(canvas);
            if (this.m_status == 3 && (ink = this.m_ink) != null) {
                ink.OnDraw(canvas, 0.0f, 0.0f);
            }
        }
        if (!Global.debug_mode || (activityManager = this.m_amgr) == null) {
            return;
        }
        try {
            activityManager.getMemoryInfo(this.m_info);
            canvas.drawText("AvialMem:" + (this.m_info.availMem / 1048576) + " M", 20.0f, 150.0f, this.m_info_paint);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout == null || this.m_status == 100 || i <= 0 || i2 <= 0) {
            return;
        }
        pDFLayout.vResize(i, i2);
        PDFLayout.PDFPos pDFPos = this.m_goto_pos;
        if (pDFPos != null) {
            this.m_pageno = pDFPos.pageno;
            this.m_layout.vSetPos(0, 0, pDFPos);
            this.m_goto_pos = null;
            invalidate();
        }
        PDFLayout pDFLayout2 = this.m_layout;
        pDFLayout2.vZoomSet(pDFLayout2.vGetWidth() / 2, this.m_layout.vGetHeight() / 2, this.m_layout.vGetPos(0, 0), 1.0f);
        PDFGotoPage(this.m_pageno);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m_layout == null) {
            return false;
        }
        if (onTouchNone(motionEvent) || onTouchZoom(motionEvent) || onTouchSelect(motionEvent) || onTouchInk(motionEvent) || onTouchRect(motionEvent) || onTouchEllipse(motionEvent) || onTouchNote(motionEvent) || onTouchLine(motionEvent) || onTouchStamp(motionEvent) || onTouchEditbox(motionEvent) || onTouchPolygon(motionEvent) || onTouchPolyline(motionEvent)) {
            return true;
        }
        onTouchAnnot(motionEvent);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchNone(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.PDFLayoutView.onTouchNone(android.view.MotionEvent):boolean");
    }

    public void refreshPageAsync(int i) {
        if (this.m_layout == null || i >= this.m_doc.GetPageCount()) {
            return;
        }
        PDFLayout pDFLayout = this.m_layout;
        pDFLayout.vRenderAsync(pDFLayout.vGetPage(i));
    }

    public void setAnnotMenu(UIAnnotMenu uIAnnotMenu) {
        this.m_aMenu = uIAnnotMenu;
    }

    public void setReadOnly(boolean z) {
        this.mReadOnly = z;
    }

    public float[] toPDFRect(float[] fArr) {
        PDFLayout pDFLayout = this.m_layout;
        if (pDFLayout != null) {
            pDFLayout.vGetPage(PDFGetCurrPage()).CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY()).TransformRect(fArr);
        }
        return fArr;
    }

    public final void PDFFindStart(String str, boolean z, boolean z2, boolean z3) {
        this.m_layout.vFindStart(str, z, z2, z3);
    }

    public PDFLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_bmp_format = Bitmap.Config.ALPHA_8;
        this.m_status = 0;
        this.m_zooming = false;
        this.m_pageno = 0;
        this.m_goto_pos = null;
        this.m_gesture = null;
        this.m_annot = null;
        this.m_annot_pos = null;
        this.m_annot_page = null;
        this.mReadOnly = false;
        this.m_ink = null;
        this.m_icon = null;
        this.m_dicon = null;
        this.m_sel = null;
        this.m_edit_type = 0;
        this.m_combo_item = -1;
        this.m_pCombo = null;
        this.m_aMenu = null;
        this.m_sel_icon1 = null;
        this.m_sel_icon2 = null;
        this.m_opstack = new PDFLayoutOPStack();
        this.m_info = new ActivityManager.MemoryInfo();
        this.m_info_paint = new Paint();
        this.m_hold = false;
        this.m_doc = null;
        this.m_gesture = new GestureDetector(context, new PDFGestureListener());
        setBackgroundColor(Global.readerViewBgColor);
        if (Global.debug_mode) {
            this.m_amgr = (ActivityManager) context.getSystemService("activity");
            this.m_info_paint.setARGB(255, 255, 0, 0);
            this.m_info_paint.setTextSize(30.0f);
        }
    }
}
