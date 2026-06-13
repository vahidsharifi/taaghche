package com.radaee.reader;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import com.radaee.annotui.UIAnnotDlgSign;
import com.radaee.annotui.UIAnnotDlgSignProp;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.annotui.UIAnnotPopCombo;
import com.radaee.annotui.UIAnnotPopEdit;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Ink;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;
import com.radaee.pdf.Path;
import com.radaee.reader.GLCanvas;
import com.radaee.util.CommonUtil;
import com.radaee.view.GLLayout;
import com.radaee.view.GLLayout.PDFPos;
import com.radaee.view.GLLayoutCurl;
import com.radaee.view.GLLayoutDual;
import com.radaee.view.GLLayoutDual2;
import com.radaee.view.GLLayoutHorz;
import com.radaee.view.GLLayoutReflow;
import com.radaee.view.GLLayoutVert;
import com.radaee.view.GLPage;
import com.radaee.view.ILayoutView;
import com.radaee.view.VSel;
import com.radaee.viewlib.R;
import defpackage.la2;
import defpackage.ma2;
import defpackage.na2;
import defpackage.v1;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public class GLView extends GLSurfaceView implements GLCanvas.CanvasListener {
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
    private GLPage m_annot_page;
    private Page m_annot_pg;
    private GLLayout.PDFPos m_annot_pos;
    private float[] m_annot_rect;
    private float[] m_annot_rect0;
    private float m_annot_x0;
    private float m_annot_y0;
    private int m_back_color;
    private GLCanvas m_canvas;
    private int m_cur_pageno;
    private Document.DocImage m_dicon;
    private Document m_doc;
    private int m_edit_type;
    private GestureDetector m_gesture;
    private GL10 m_gl10;
    private GLLayout.PDFPos m_goto_pos;
    private int m_h;
    private boolean m_hold;
    private int m_hold_docx;
    private int m_hold_docy;
    private float m_hold_x;
    private float m_hold_y;
    private Bitmap m_icon;
    private ActivityManager.MemoryInfo m_info;
    private Paint m_info_paint;
    private Ink m_ink;
    private GLLayout m_layout;
    private ILayoutView.PDFLayoutListener m_listener;
    private int[] m_note_indecs;
    private GLPage[] m_note_pages;
    private PDFLayoutOPStack m_opstack;
    private UIAnnotPopCombo m_pCombo;
    private UIAnnotPopEdit m_pEdit;
    private int m_page_gap;
    private Path m_polygon;
    private float[] m_rects;
    private GLLayout.PDFPos m_save_pos;
    private VSel m_sel;
    private Bitmap m_sel_icon1;
    private Bitmap m_sel_icon2;
    private int m_status;
    private int m_view_mode;
    private int m_w;
    private float m_zoom_dis0;
    private GLLayout.PDFPos m_zoom_pos;
    private float m_zoom_scale;

    public class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: com.radaee.reader.GLView$a$a, reason: collision with other inner class name */
        public class RunnableC0101a implements Runnable {
            public final /* synthetic */ int a;

            public RunnableC0101a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                GLView.this.m_listener.OnPDFPageChanged(this.a);
            }
        }

        public a() {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            GLView.this.m_gl10 = gl10;
            if (GLView.this.m_layout == null) {
                return;
            }
            if (GLView.this.m_goto_pos != null) {
                GLView.this.m_layout.vSetPos(0, 0, GLView.this.m_goto_pos);
                GLView.this.m_goto_pos = null;
            }
            gl10.glClear(16384);
            gl10.glClearColor(((GLView.this.m_back_color >> 16) & 255) / 255.0f, ((GLView.this.m_back_color >> 8) & 255) / 255.0f, (GLView.this.m_back_color & 255) / 255.0f, ((GLView.this.m_back_color >> 24) & 255) / 255.0f);
            gl10.glEnableClientState(32884);
            gl10.glEnableClientState(32888);
            GLView.this.m_layout.gl_draw(gl10);
            if (Global.dark_mode) {
                gl10.glEnable(3058);
                gl10.glLogicOp(5382);
                GLView.this.m_layout.gl_fill_color(gl10, 0, 0, GLView.this.m_w, GLView.this.m_h, 1.0f, 1.0f, 1.0f);
                gl10.glDisable(3058);
            }
            gl10.glDisableClientState(32884);
            gl10.glDisableClientState(32888);
            int iVGetPage = GLView.this.m_layout.vGetPage(GLView.this.m_w >> 2, GLView.this.m_h >> 2);
            if (iVGetPage != GLView.this.m_cur_pageno && GLView.this.m_listener != null) {
                GLView.this.m_cur_pageno = iVGetPage;
                GLView.this.post(new RunnableC0101a(iVGetPage));
            }
            if ((Global.debug_mode || GLView.this.m_layout.vHasFind()) && GLView.this.m_canvas != null) {
                GLView.this.m_canvas.postInvalidate();
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLView.this.m_w = i;
            GLView.this.m_h = i2;
            gl10.glViewport(0, 0, GLView.this.m_w, GLView.this.m_h);
            gl10.glMatrixMode(5889);
            gl10.glLoadIdentity();
            gl10.glOrthof(0.0f, GLView.this.m_w, GLView.this.m_h, 0.0f, 1.0f, -1.0f);
            gl10.glEnable(3553);
            gl10.glEnableClientState(32884);
            gl10.glEnableClientState(32888);
            gl10.glEnable(3042);
            gl10.glBlendFunc(770, 771);
            gl10.glDisable(3008);
            gl10.glDisable(2960);
            gl10.glDisable(2929);
            gl10.glDepthMask(false);
            GLView.this.m_gl10 = gl10;
            if (GLView.this.m_layout == null) {
                return;
            }
            GLView.this.m_layout.gl_reset(gl10);
            GLView.this.m_layout.gl_resize(GLView.this.m_w, GLView.this.m_h);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            Looper.prepare();
            gl10.glEnable(3042);
            gl10.glBlendFunc(770, 771);
            if (GLView.this.m_layout != null) {
                GLView.this.m_layout.gl_surface_create(gl10);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public b(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.gl_move((int) this.a, (int) this.b);
            GLView.this.m_layout.vSetX((int) ((GLView.this.m_hold_x + GLView.this.m_hold_docx) - this.a));
            GLView.this.m_layout.vSetY((int) ((GLView.this.m_hold_y + GLView.this.m_hold_docy) - this.b));
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public c(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.vSetX((int) ((GLView.this.m_hold_x + GLView.this.m_hold_docx) - this.a));
            GLView.this.m_layout.vSetY((int) ((GLView.this.m_hold_y + GLView.this.m_hold_docy) - this.b));
            GLView.this.m_layout.gl_move_end();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView gLView = GLView.this;
            gLView.m_zoom_pos = gLView.m_layout.vGetPos((int) GLView.this.m_hold_x, (int) GLView.this.m_hold_y);
            GLView.this.m_layout.gl_zoom_start(GLView.this.m_gl10);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ float a;

        public e(float f) {
            this.a = f;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.gl_zoom_set((GLView.this.m_zoom_scale * this.a) / GLView.this.m_zoom_dis0);
            GLView.this.m_layout.gl_zoom_set_pos((int) GLView.this.m_hold_x, (int) GLView.this.m_hold_y, GLView.this.m_zoom_pos);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ float a;

        public f(float f) {
            this.a = f;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.gl_zoom_set((GLView.this.m_zoom_scale * this.a) / GLView.this.m_zoom_dis0);
            GLView.this.m_layout.vSetPos((int) GLView.this.m_hold_x, (int) GLView.this.m_hold_y, GLView.this.m_zoom_pos);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.gl_zoom_confirm(GLView.this.m_gl10);
            GLView.this.m_hold_x = -10000.0f;
            GLView.this.m_hold_y = -10000.0f;
        }
    }

    public class h implements DialogInterface.OnClickListener {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ EditText b;

        public h(EditText editText, EditText editText2) {
            this.a = editText;
            this.b = editText2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            String string = this.a.getText().toString();
            String string2 = this.b.getText().toString();
            GLView.this.m_annot.SetPopupSubject(string);
            GLView.this.m_annot.SetPopupText(string2);
            GLView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
            dialogInterface.dismiss();
            if (GLView.this.m_listener != null) {
                GLView.this.m_listener.OnPDFPageModified(GLView.this.m_annot_page.GetPageNo());
            }
            GLView.this.PDFEndAnnot();
        }
    }

    public class i implements DialogInterface.OnClickListener {
        public i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            GLView.this.PDFEndAnnot();
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ GLLayout.PDFPos a;

        public j(GLLayout.PDFPos pDFPos) {
            this.a = pDFPos;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.vSetPos(0, 0, this.a);
        }
    }

    public class k implements Runnable {
        public final /* synthetic */ int a;

        public k(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.vGotoPage(this.a);
        }
    }

    public class l implements Document.PDFJSDelegate {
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
            GLView.access$3208();
            return Global.tmp_path + "/" + GLView.tmp_idx + ".tmp";
        }

        @Override // com.radaee.pdf.Document.PDFJSDelegate
        public final void OnUncaughtException(int i, String str) {
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (GLView.this.m_gl10 == null || GLView.this.m_layout == null) {
                return;
            }
            GLView.this.m_layout.gl_surface_create(GLView.this.m_gl10);
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (GLView.this.m_gl10 == null || GLView.this.m_layout == null) {
                return;
            }
            GLView.this.m_layout.gl_surface_destroy(GLView.this.m_gl10);
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (GLView.this.m_layout != null) {
                GLLayout gLLayout = GLView.this.m_layout;
                GL10 gl10 = GLView.this.m_gl10;
                GLView.this.m_layout = null;
                GLView.this.m_gl10 = null;
                gLLayout.gl_close(gl10);
                GLView.this.m_doc = null;
            }
            synchronized (GLView.this) {
                GLView.this.notify();
            }
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (GLView.this.m_layout != null) {
                GLLayout gLLayout = GLView.this.m_layout;
                GLView.this.m_layout = null;
                gLLayout.gl_close(GLView.this.m_gl10);
            }
            synchronized (GLView.this) {
                GLView.this.notify();
            }
        }
    }

    public class q implements Runnable {

        public class a implements GLLayout.GLListener {
            public a() {
            }

            @Override // com.radaee.view.GLLayout.GLListener
            public final void OnBlockRendered(int i) {
                if (GLView.this.m_listener != null) {
                    GLView.this.m_listener.OnPDFPageRendered(GLView.this.m_layout.vGetPage(i));
                }
            }

            @Override // com.radaee.view.GLLayout.GLListener
            public final void OnFound(boolean z) {
                if (!z) {
                    Toast.makeText(GLView.this.getContext(), "no more found", 0).show();
                    return;
                }
                if (GLView.this.m_listener != null) {
                    GLView.this.m_listener.OnPDFSearchFinished(z);
                }
                if (GLView.this.m_canvas != null) {
                    GLView.this.invalidate();
                }
            }
        }

        public q() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLLayout gLLayoutHorz;
            switch (GLView.this.m_view_mode) {
                case 1:
                    gLLayoutHorz = new GLLayoutHorz(GLView.this.getContext(), false, Global.fit_different_page_size);
                    break;
                case 2:
                    gLLayoutHorz = new GLLayoutCurl(GLView.this.getContext());
                    break;
                case 3:
                    gLLayoutHorz = new GLLayoutDual(GLView.this.getContext(), 0, Global.fit_different_page_size ? 2 : 3, false, null, null);
                    break;
                case 4:
                case 6:
                    int iGetPageCount = GLView.this.m_doc.GetPageCount();
                    boolean[] zArr = new boolean[iGetPageCount];
                    zArr[0] = false;
                    int i = 1;
                    int i2 = 1;
                    while (i < iGetPageCount) {
                        if (GLView.this.m_doc.GetPageWidth(i) / GLView.this.m_doc.GetPageHeight(i) > 1.0f) {
                            zArr[i2] = false;
                        } else {
                            int i3 = i + 1;
                            if (GLView.this.m_doc.GetPageWidth(i3) / GLView.this.m_doc.GetPageHeight(i3) > 1.0f) {
                                zArr[i2] = false;
                            } else {
                                zArr[i2] = true;
                                i = i3;
                            }
                        }
                        i2++;
                        i++;
                    }
                    gLLayoutHorz = new GLLayoutDual(GLView.this.getContext(), 0, Global.fit_different_page_size ? 3 : 2, false, zArr, null);
                    break;
                case 5:
                    gLLayoutHorz = new GLLayoutReflow(GLView.this.getContext());
                    break;
                case 7:
                    gLLayoutHorz = new GLLayoutDual2(GLView.this.getContext(), 0, Global.fit_different_page_size ? 1 : 3, false, null, null);
                    break;
                default:
                    gLLayoutHorz = new GLLayoutVert(GLView.this.getContext(), 0, Global.fit_different_page_size);
                    break;
            }
            gLLayoutHorz.vOpen(GLView.this.m_doc, new a(), GLView.this.m_page_gap);
            if (GLView.this.m_layout != null && GLView.this.m_gl10 != null) {
                GLView.this.m_layout.gl_close(GLView.this.m_gl10);
            }
            GLView.this.m_layout = gLLayoutHorz;
            if (GLView.this.m_gl10 != null) {
                GLView.this.m_layout.gl_surface_create(GLView.this.m_gl10);
                GLView.this.m_layout.gl_resize(GLView.this.m_w, GLView.this.m_h);
                if (GLView.this.m_save_pos != null) {
                    if (GLView.this.m_save_pos.pageno >= GLView.this.m_doc.GetPageCount()) {
                        GLView.this.m_save_pos.pageno = GLView.this.m_doc.GetPageCount() - 1;
                    }
                    if (GLView.this.m_view_mode == 3 || GLView.this.m_view_mode == 4 || GLView.this.m_view_mode == 6) {
                        GLView.this.m_layout.vGotoPage(GLView.this.m_save_pos.pageno);
                    } else {
                        GLView.this.m_layout.vSetPos(GLView.this.m_w >> 1, GLView.this.m_h >> 1, GLView.this.m_save_pos);
                        GLView.this.m_layout.gl_move_end();
                    }
                }
            }
            GLView.this.m_save_pos = null;
        }
    }

    public class r implements Runnable {
        public final /* synthetic */ int a;

        public class a implements GLLayout.GLListener {
            public a() {
            }

            @Override // com.radaee.view.GLLayout.GLListener
            public final void OnBlockRendered(int i) {
                if (GLView.this.m_listener != null) {
                    GLView.this.m_listener.OnPDFPageRendered(GLView.this.m_layout.vGetPage(i));
                }
            }

            @Override // com.radaee.view.GLLayout.GLListener
            public final void OnFound(boolean z) {
                if (!z) {
                    Toast.makeText(GLView.this.getContext(), "no more found", 0).show();
                    return;
                }
                if (GLView.this.m_listener != null) {
                    GLView.this.m_listener.OnPDFSearchFinished(z);
                }
                if (GLView.this.m_canvas != null) {
                    GLView.this.invalidate();
                }
            }
        }

        public r(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLLayout gLLayoutHorz;
            GLView.this.m_view_mode = this.a;
            GLLayout.PDFPos pDFPosVGetPos = GLView.this.m_layout != null ? GLView.this.m_layout.vGetPos(GLView.this.m_w >> 1, GLView.this.m_h >> 1) : null;
            switch (GLView.this.m_view_mode) {
                case 1:
                    gLLayoutHorz = new GLLayoutHorz(GLView.this.getContext(), false, Global.fit_different_page_size);
                    break;
                case 2:
                    gLLayoutHorz = new GLLayoutCurl(GLView.this.getContext());
                    break;
                case 3:
                    gLLayoutHorz = new GLLayoutDual(GLView.this.getContext(), 0, Global.fit_different_page_size ? 2 : 3, false, null, null);
                    break;
                case 4:
                case 6:
                    int iGetPageCount = GLView.this.m_doc.GetPageCount();
                    boolean[] zArr = new boolean[iGetPageCount];
                    zArr[0] = false;
                    int i = 1;
                    int i2 = 1;
                    while (i < iGetPageCount) {
                        if (GLView.this.m_doc.GetPageWidth(i) / GLView.this.m_doc.GetPageHeight(i) > 1.0f) {
                            zArr[i2] = false;
                        } else {
                            int i3 = i + 1;
                            if (GLView.this.m_doc.GetPageWidth(i3) / GLView.this.m_doc.GetPageHeight(i3) > 1.0f) {
                                zArr[i2] = false;
                            } else {
                                zArr[i2] = true;
                                i = i3;
                            }
                        }
                        i2++;
                        i++;
                    }
                    gLLayoutHorz = new GLLayoutDual(GLView.this.getContext(), 0, Global.fit_different_page_size ? 3 : 2, false, zArr, null);
                    break;
                case 5:
                    gLLayoutHorz = new GLLayoutReflow(GLView.this.getContext());
                    break;
                case 7:
                    gLLayoutHorz = new GLLayoutDual2(GLView.this.getContext(), 0, Global.fit_different_page_size ? 1 : 3, false, null, null);
                    break;
                default:
                    gLLayoutHorz = new GLLayoutVert(GLView.this.getContext(), 0, Global.fit_different_page_size);
                    break;
            }
            gLLayoutHorz.vOpen(GLView.this.m_doc, new a(), GLView.this.m_page_gap);
            if (GLView.this.m_layout != null && GLView.this.m_gl10 != null) {
                GLView.this.m_layout.gl_close(GLView.this.m_gl10);
            }
            GLView.this.m_layout = gLLayoutHorz;
            if (GLView.this.m_gl10 != null) {
                GLView.this.m_layout.gl_surface_create(GLView.this.m_gl10);
                GLView.this.m_layout.gl_resize(GLView.this.m_w, GLView.this.m_h);
                if (pDFPosVGetPos != null) {
                    int i4 = this.a;
                    if (i4 == 3 || i4 == 4 || i4 == 6) {
                        GLView.this.m_layout.vGotoPage(pDFPosVGetPos.pageno);
                    } else {
                        GLView.this.m_layout.vSetPos(GLView.this.m_w >> 1, GLView.this.m_h >> 1, pDFPosVGetPos);
                        GLView.this.m_layout.gl_move_end();
                    }
                }
            }
        }
    }

    public class s implements PopupWindow.OnDismissListener {
        public s() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            if (GLView.this.m_annot != null) {
                GLView.this.m_annot.SetEditText(GLView.this.m_pEdit.getEditText());
                GLView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                GLView.this.m_layout.gl_render(GLView.this.m_annot_page);
                if (GLView.this.m_listener != null) {
                    GLView.this.m_listener.OnPDFPageModified(GLView.this.m_annot_page.GetPageNo());
                }
                GLView.this.PDFEndAnnot();
                GLView.this.m_edit_type = 0;
            }
        }
    }

    public class t implements Runnable {
        public t() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            GLView.this.m_layout.gl_down((int) GLView.this.m_hold_x, (int) GLView.this.m_hold_y);
            GLView gLView = GLView.this;
            gLView.m_hold_docx = gLView.m_layout.vGetX();
            GLView gLView2 = GLView.this;
            gLView2.m_hold_docy = gLView2.m_layout.vGetY();
            GLView.this.m_layout.gl_abort_scroll();
        }
    }

    public class u extends GestureDetector.SimpleOnGestureListener {
        public boolean[] a;

        public class a implements Runnable {
            public final /* synthetic */ float a;
            public final /* synthetic */ float b;
            public final /* synthetic */ float c;
            public final /* synthetic */ float d;

            public a(float f, float f2, float f3, float f4) {
                this.a = f;
                this.b = f2;
                this.c = f3;
                this.d = f4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                GLView.this.m_layout.gl_fling(GLView.this.m_hold_docx, GLView.this.m_hold_docy, this.a, this.b, this.c, this.d);
            }
        }

        public class b implements PopupWindow.OnDismissListener {
            public b() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                if (GLView.this.m_annot != null) {
                    if (GLView.this.m_annot.GetType() == 3) {
                        float[] fArrGetRect = GLView.this.m_annot.GetRect();
                        float contentHeight = GLView.this.m_pEdit.getContentHeight() / GLView.this.m_annot_page.GetScale();
                        float[] fArr = new float[4];
                        fArr[0] = fArrGetRect[0];
                        fArr[2] = fArrGetRect[2];
                        fArr[3] = fArrGetRect[3];
                        fArr[1] = fArr[3] - contentHeight;
                        GLView.this.m_annot.SetRect(fArr[0], fArr[1], fArr[2], fArr[3]);
                    }
                    GLView.this.m_annot.SetEditText(GLView.this.m_pEdit.getEditText());
                    GLView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                    if (GLView.this.m_annot != null && Global.sExecuteAnnotJS) {
                        GLView.this.executeAnnotJS();
                    }
                    GLView.this.m_layout.gl_render(GLView.this.m_annot_page);
                    if (GLView.this.m_listener != null) {
                        GLView.this.m_listener.OnPDFPageModified(GLView.this.m_annot_page.GetPageNo());
                    }
                    GLView.this.PDFEndAnnot();
                    GLView.this.m_edit_type = 0;
                }
            }
        }

        public class c implements PopupWindow.OnDismissListener {
            public c() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                if (GLView.this.m_edit_type == 2) {
                    int selItem = GLView.this.m_pCombo.getSelItem();
                    if (selItem >= 0) {
                        GLView.this.m_annot.SetComboItem(selItem);
                        GLView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                        if (GLView.this.m_annot != null && Global.sExecuteAnnotJS) {
                            GLView.this.executeAnnotJS();
                        }
                        GLView.this.m_layout.gl_render(GLView.this.m_annot_page);
                        if (GLView.this.m_listener != null) {
                            GLView.this.m_listener.OnPDFPageModified(GLView.this.m_annot_page.GetPageNo());
                        }
                    }
                    GLView.this.PDFEndAnnot();
                }
                GLView.this.m_edit_type = 0;
            }
        }

        public class d implements UIAnnotMenu.IMemnuCallback {
            public d() {
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onCancel() {
                GLView.this.PDFCancelAnnot();
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onPerform() {
                GLView.this.PDFPerformAnnot();
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onRemove() {
                GLView.this.PDFRemoveAnnot();
            }

            @Override // com.radaee.annotui.UIAnnotMenu.IMemnuCallback
            public final void onUpdate() {
                GLView.this.m_layout.gl_render(GLView.this.m_annot_page);
                if (GLView.this.m_listener != null && GLView.this.m_annot_page != null) {
                    GLView.this.m_listener.OnPDFPageModified(GLView.this.m_annot_page.GetPageNo());
                }
                GLView.this.PDFEndAnnot();
            }
        }

        public u() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return GLView.this.m_status == 0 && motionEvent.getActionMasked() == 1 && GLView.this.m_listener != null && GLView.this.m_listener.OnPDFDoubleTapped(motionEvent.getX(), motionEvent.getY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (GLView.this.m_status != 0 || !GLView.this.m_hold) {
                return false;
            }
            GLView.this.queueEvent(new a(motionEvent2.getX() - motionEvent.getX(), motionEvent2.getY() - motionEvent.getY(), f, f2));
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (GLView.this.m_layout == null || !(GLView.this.m_status == 0 || GLView.this.m_status == 100)) {
                return false;
            }
            int iGl_click = GLView.this.m_layout.gl_click((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iGl_click == 1) {
                if (GLView.this.m_listener != null) {
                    GLView.this.m_listener.OnPDFBlankTapped();
                }
                return true;
            }
            if (iGl_click != 2) {
                if (GLView.this.m_annot_pg != null) {
                    GLView.this.m_annot_pg.Close();
                    GLView.this.m_annot_pg = null;
                }
                GLView gLView = GLView.this;
                gLView.m_annot_pos = gLView.m_layout.vGetPos((int) motionEvent.getX(), (int) motionEvent.getY());
                GLView gLView2 = GLView.this;
                gLView2.m_annot_page = gLView2.m_layout.vGetPage(GLView.this.m_annot_pos.pageno);
                GLView gLView3 = GLView.this;
                gLView3.m_annot_pg = gLView3.m_doc.GetPage(GLView.this.m_annot_page.GetPageNo());
                if (GLView.this.m_annot_pg == null) {
                    GLView.this.m_annot = null;
                } else {
                    GLView.this.m_annot_pg.ObjsStart();
                    GLView gLView4 = GLView.this;
                    gLView4.m_annot = gLView4.m_annot_pg.GetAnnotFromPoint(GLView.this.m_annot_pos.x, GLView.this.m_annot_pos.y);
                }
                if (GLView.this.m_annot == null) {
                    GLView.this.m_annot_page = null;
                    GLView.this.m_annot_rect = null;
                    if (GLView.this.m_listener != null) {
                        if (GLView.this.m_status == 100) {
                            GLView.this.m_listener.OnPDFAnnotTapped(GLView.this.m_annot_pos.pageno, null);
                        } else {
                            GLView.this.m_listener.OnPDFBlankTapped();
                        }
                    }
                    GLView.this.m_annot_pos = null;
                    GLView.this.m_annot_pg.Close();
                    GLView.this.PDFEndAnnot();
                    GLView.this.m_status = 0;
                } else {
                    GLView gLView5 = GLView.this;
                    gLView5.m_annot_rect = gLView5.m_annot.GetRect();
                    float f = GLView.this.m_annot_rect[1];
                    GLView.this.m_annot_rect[0] = GLView.this.m_annot_page.GetVX(GLView.this.m_annot_rect[0]) - GLView.this.m_layout.vGetX();
                    GLView.this.m_annot_rect[1] = GLView.this.m_annot_page.GetVY(GLView.this.m_annot_rect[3]) - GLView.this.m_layout.vGetY();
                    GLView.this.m_annot_rect[2] = GLView.this.m_annot_page.GetVX(GLView.this.m_annot_rect[2]) - GLView.this.m_layout.vGetX();
                    GLView.this.m_annot_rect[3] = GLView.this.m_annot_page.GetVY(f) - GLView.this.m_layout.vGetY();
                    GLView.this.m_status = 100;
                    int iGetCheckStatus = GLView.this.m_annot.GetCheckStatus();
                    if (Global.g_annot_readonly && GLView.this.m_annot.IsReadOnly()) {
                        Toast.makeText(GLView.this.getContext(), "Readonly annotation", 0).show();
                        if (GLView.this.m_listener != null) {
                            GLView.this.m_listener.OnPDFAnnotTapped(GLView.this.m_annot_pos.pageno, GLView.this.m_annot);
                        }
                    } else if (GLView.this.PDFCanSave() && iGetCheckStatus >= 0) {
                        if (iGetCheckStatus == 0) {
                            GLView.this.m_annot.SetCheckValue(true);
                            GLView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                        } else if (iGetCheckStatus == 1) {
                            GLView.this.m_annot.SetCheckValue(false);
                            GLView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                        } else if (iGetCheckStatus == 2 || iGetCheckStatus == 3) {
                            GLView.this.m_annot.SetRadio();
                            GLView.this.m_annot.SetModifyDate(CommonUtil.getCurrentDate());
                        }
                        if (GLView.this.m_annot != null && Global.sExecuteAnnotJS) {
                            GLView.this.executeAnnotJS();
                        }
                        GLView.this.m_layout.gl_render(GLView.this.m_annot_page);
                        if (GLView.this.m_listener != null) {
                            GLView.this.m_listener.OnPDFPageModified(GLView.this.m_annot_page.GetPageNo());
                        }
                        GLView.this.PDFEndAnnot();
                    } else if (GLView.this.PDFCanSave() && GLView.this.m_annot.GetEditType() > 0) {
                        if (GLView.this.m_pEdit == null) {
                            GLView.this.m_pEdit = new UIAnnotPopEdit(GLView.this);
                        }
                        GLView.this.m_pEdit.update(GLView.this.m_annot, GLView.this.m_annot_rect, GLView.this.m_annot_page.GetScale());
                        GLView.this.m_edit_type = 1;
                        GLView.this.m_pEdit.setOnDismissListener(new b());
                        int[] iArr = new int[2];
                        GLView.this.getLocationOnScreen(iArr);
                        UIAnnotPopEdit uIAnnotPopEdit = GLView.this.m_pEdit;
                        GLView gLView6 = GLView.this;
                        uIAnnotPopEdit.show(gLView6, ((int) gLView6.m_annot_rect[0]) + iArr[0], (int) (GLView.this.m_annot_rect[1] + iArr[1]));
                    } else if (GLView.this.PDFCanSave() && GLView.this.m_annot.GetComboItemCount() >= 0) {
                        try {
                            if (GLView.this.m_pCombo == null) {
                                GLView.this.m_pCombo = new UIAnnotPopCombo(GLView.this);
                            }
                            GLView.this.m_pCombo.update(GLView.this.m_annot, GLView.this.m_annot_rect);
                            GLView.this.m_edit_type = 2;
                            GLView.this.m_pCombo.setOnDismissListener(new c());
                            int[] iArr2 = new int[2];
                            GLView.this.getLocationOnScreen(iArr2);
                            UIAnnotPopCombo uIAnnotPopCombo = GLView.this.m_pCombo;
                            GLView gLView7 = GLView.this;
                            uIAnnotPopCombo.show(gLView7, ((int) gLView7.m_annot_rect[0]) + iArr2[0], (int) (GLView.this.m_annot_rect[3] + iArr2[1]));
                        } catch (Exception unused) {
                        }
                    } else if (GLView.this.PDFCanSave() && GLView.this.m_annot.GetListItemCount() >= 0) {
                        try {
                            AlertDialog.Builder builder = new AlertDialog.Builder(GLView.this.getContext());
                            int iGetListItemCount = GLView.this.m_annot.GetListItemCount();
                            String[] strArr = new String[iGetListItemCount];
                            for (int i = 0; i < iGetListItemCount; i++) {
                                strArr[i] = GLView.this.m_annot.GetListItem(i);
                            }
                            int[] iArrGetListSels = GLView.this.m_annot.GetListSels();
                            this.a = new boolean[iGetListItemCount];
                            for (int i2 : iArrGetListSels) {
                                this.a[i2] = true;
                            }
                            if (GLView.this.m_annot.IsListMultiSel()) {
                                builder.setMultiChoiceItems(strArr, this.a, new com.radaee.reader.c(this));
                            } else {
                                builder.setSingleChoiceItems(strArr, iArrGetListSels[0], new com.radaee.reader.d(this, iArrGetListSels));
                            }
                            AlertDialog alertDialogCreate = builder.create();
                            alertDialogCreate.setOnDismissListener(new com.radaee.reader.e(this));
                            alertDialogCreate.show();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else if (GLView.this.PDFCanSave() && GLView.this.m_annot.GetFieldType() == 4 && Global.sEnableGraphicalSignature) {
                        if (GLView.this.m_annot.GetSignStatus() == 1) {
                            new UIAnnotDlgSignProp(GLView.this.getContext()).show(GLView.this.m_annot, GLView.this.m_doc, new com.radaee.reader.a(this));
                        } else {
                            new UIAnnotDlgSign(GLView.this.getContext()).show(GLView.this.m_annot, GLView.this.m_doc, new com.radaee.reader.b(this));
                        }
                    } else if (GLView.this.m_annot.GetURI() != null && Global.g_auto_launch_link && GLView.this.m_listener != null) {
                        GLView.this.m_listener.OnPDFOpenURI(GLView.this.m_annot.GetURI());
                        GLView.this.PDFEndAnnot();
                    } else if (GLView.this.m_listener != null) {
                        GLView.this.m_listener.OnPDFAnnotTapped(GLView.this.m_annot_pos.pageno, GLView.this.m_annot);
                        if (GLView.this.PDFCanSave() && GLView.this.m_aMenu != null) {
                            GLView.this.m_aMenu.show(GLView.this.m_annot, GLView.this.m_annot_rect, new d());
                        }
                    }
                    if (GLView.this.m_canvas != null) {
                        GLView.this.m_canvas.invalidate();
                    }
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public GLView(Context context) {
        super(context);
        this.m_status = 0;
        this.m_back_color = -4144960;
        this.mReadOnly = false;
        this.m_page_gap = 4;
        this.m_cur_pageno = 0;
        this.m_hold = false;
        this.m_info = new ActivityManager.MemoryInfo();
        this.m_info_paint = new Paint();
        this.m_annot = null;
        this.m_annot_pos = null;
        this.m_annot_page = null;
        this.m_annot_pg = null;
        this.m_ink = null;
        this.m_icon = null;
        this.m_dicon = null;
        this.m_opstack = new PDFLayoutOPStack();
        this.m_sel_icon1 = null;
        this.m_sel_icon2 = null;
        this.m_pEdit = null;
        this.m_pCombo = null;
        this.m_aMenu = null;
        this.m_edit_type = 0;
        this.m_sel = null;
        this.m_goto_pos = null;
        init(context);
    }

    public static /* synthetic */ int access$3208() {
        int i2 = tmp_idx;
        tmp_idx = i2 + 1;
        return i2;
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

    private void init(Context context) {
        this.m_gesture = new GestureDetector(context, new u());
        getHolder().setFormat(1);
        this.m_doc = null;
        setRenderer(new a());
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
        if (this.m_status == 100) {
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
        for (int i2 = 0; i2 < length; i2 += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i3 = i2 + 2;
            if (fArr3[i2] > fArr3[i3]) {
                fArr2[0] = fArr3[i3];
                fArr2[2] = fArr3[i2];
            } else {
                fArr2[0] = fArr3[i2];
                fArr2[2] = fArr3[i3];
            }
            int i4 = i2 + 1;
            int i5 = i2 + 3;
            if (fArr3[i4] > fArr3[i5]) {
                fArr2[1] = fArr3[i5];
                fArr2[3] = fArr3[i4];
            } else {
                fArr2[1] = fArr3[i4];
                fArr2[3] = fArr3[i5];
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
        paint.setStrokeWidth(3.0f);
        paint.setARGB(128, 255, 0, 0);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setARGB(128, 0, 0, 255);
        for (int i2 = 0; i2 < length; i2 += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i3 = i2 + 2;
            if (fArr3[i2] > fArr3[i3]) {
                fArr2[0] = fArr3[i3];
                fArr2[2] = fArr3[i2];
            } else {
                fArr2[0] = fArr3[i2];
                fArr2[2] = fArr3[i3];
            }
            int i4 = i2 + 1;
            int i5 = i2 + 3;
            if (fArr3[i4] > fArr3[i5]) {
                fArr2[1] = fArr3[i5];
                fArr2[3] = fArr3[i4];
            } else {
                fArr2[1] = fArr3[i4];
                fArr2[3] = fArr3[i5];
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
        paint.setStrokeWidth(3.0f);
        paint.setARGB(128, 255, 0, 0);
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
        paint.setStrokeWidth(3.0f);
        paint.setARGB(128, 255, 0, 0);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setARGB(128, 0, 0, 255);
        for (int i2 = 0; i2 < length; i2 += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i3 = i2 + 2;
            if (fArr3[i2] > fArr3[i3]) {
                fArr2[0] = fArr3[i3];
                fArr2[2] = fArr3[i2];
            } else {
                fArr2[0] = fArr3[i2];
                fArr2[2] = fArr3[i3];
            }
            int i4 = i2 + 1;
            int i5 = i2 + 3;
            if (fArr3[i4] > fArr3[i5]) {
                fArr2[1] = fArr3[i5];
                fArr2[3] = fArr3[i4];
            } else {
                fArr2[1] = fArr3[i4];
                fArr2[3] = fArr3[i5];
            }
            canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], paint);
            canvas.drawRect(fArr2[0] + 1.5f, fArr2[1] + 1.5f, fArr2[2] - 1.5f, fArr2[3] - 1.5f, paint2);
        }
    }

    private void onDrawSelect(Canvas canvas) {
        GLPage gLPage;
        if (this.m_status != 2 || this.m_sel == null || (gLPage = this.m_annot_page) == null) {
            return;
        }
        float fGetPageHeight = this.m_doc.GetPageHeight(gLPage.GetPageNo());
        int iGetVX = this.m_annot_page.GetVX(0.0f) - this.m_layout.vGetX();
        int iGetVY = this.m_annot_page.GetVY(fGetPageHeight) - this.m_layout.vGetY();
        float fGetScale = this.m_annot_page.GetScale();
        this.m_sel.DrawSel(canvas, fGetScale, fGetPageHeight, iGetVX, iGetVY);
        int[] iArrGetRect1 = this.m_sel.GetRect1(fGetScale, fGetPageHeight, iGetVX, iGetVY);
        int[] iArrGetRect2 = this.m_sel.GetRect2(fGetScale, fGetPageHeight, iGetVX, iGetVY);
        if (iArrGetRect1 == null || iArrGetRect2 == null) {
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
        for (int i2 = 0; i2 < length; i2 += 4) {
            float[] fArr2 = new float[4];
            float[] fArr3 = this.m_rects;
            int i3 = i2 + 2;
            if (fArr3[i2] > fArr3[i3]) {
                fArr2[0] = fArr3[i3];
                fArr2[2] = fArr3[i2];
            } else {
                fArr2[0] = fArr3[i2];
                fArr2[2] = fArr3[i3];
            }
            int i4 = i2 + 1;
            int i5 = i2 + 3;
            if (fArr3[i4] > fArr3[i5]) {
                fArr2[1] = fArr3[i5];
                fArr2[3] = fArr3[i4];
            } else {
                fArr2[1] = fArr3[i4];
                fArr2[3] = fArr3[i5];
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchAnnot(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.GLView.onTouchAnnot(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchEditbox(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.GLView.onTouchEditbox(android.view.MotionEvent):boolean");
    }

    private boolean onTouchEllipse(MotionEvent motionEvent) {
        int i2 = 0;
        if (this.m_status != 5) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i2 < length) {
                fArr2[i2] = this.m_rects[i2];
                i2++;
            }
            fArr2[i2 + 0] = motionEvent.getX();
            fArr2[i2 + 1] = motionEvent.getY();
            fArr2[i2 + 2] = motionEvent.getX();
            fArr2[i2 + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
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
            com.radaee.view.GLPage r0 = r4.m_annot_page
            if (r0 != 0) goto L50
            com.radaee.view.GLLayout r0 = r4.m_layout
            float r1 = r5.getX()
            int r1 = (int) r1
            float r3 = r5.getY()
            int r3 = (int) r3
            com.radaee.view.GLLayout$PDFPos r0 = r0.vGetPos(r1, r3)
            com.radaee.view.GLLayout r1 = r4.m_layout
            int r0 = r0.pageno
            com.radaee.view.GLPage r0 = r1.vGetPage(r0)
            r4.m_annot_page = r0
        L50:
            com.radaee.pdf.Ink r0 = r4.m_ink
            float r1 = r5.getX()
            float r5 = r5.getY()
            r0.OnDown(r1, r5)
        L5d:
            com.radaee.reader.GLCanvas r5 = r4.m_canvas
            if (r5 == 0) goto L64
            r5.invalidate()
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.GLView.onTouchInk(android.view.MotionEvent):boolean");
    }

    private boolean onTouchLine(MotionEvent motionEvent) {
        int i2 = 0;
        if (this.m_status != 7) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i2 < length) {
                fArr2[i2] = this.m_rects[i2];
                i2++;
            }
            fArr2[i2 + 0] = motionEvent.getX();
            fArr2[i2 + 1] = motionEvent.getY();
            fArr2[i2 + 2] = motionEvent.getX();
            fArr2[i2 + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchNone(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r5.m_status
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            android.view.GestureDetector r0 = r5.m_gesture
            boolean r0 = r0.onTouchEvent(r6)
            r2 = 1
            if (r0 == 0) goto L10
            return r2
        L10:
            int r0 = r6.getActionMasked()
            if (r0 == 0) goto Lb0
            if (r0 == r2) goto L99
            r3 = 2
            if (r0 == r3) goto L84
            r4 = 3
            if (r0 == r4) goto L99
            r4 = 5
            if (r0 == r4) goto L23
            goto Lc6
        L23:
            com.radaee.view.GLLayout r0 = r5.m_layout
            boolean r0 = r0.vSupportZoom()
            if (r0 == 0) goto Lc6
            int r0 = r6.getPointerCount()
            if (r0 < r3) goto Lc6
            r5.m_status = r2
            float r0 = r6.getX(r1)
            float r3 = r6.getX(r2)
            float r3 = r3 + r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 * r0
            r5.m_hold_x = r3
            float r3 = r6.getY(r1)
            float r4 = r6.getY(r2)
            float r4 = r4 + r3
            float r4 = r4 * r0
            r5.m_hold_y = r4
            float r0 = r6.getX(r1)
            float r3 = r6.getX(r2)
            float r0 = r0 - r3
            float r1 = r6.getY(r1)
            float r6 = r6.getY(r2)
            float r1 = r1 - r6
            float r0 = r0 * r0
            float r1 = r1 * r1
            float r1 = r1 + r0
            float r6 = com.radaee.pdf.Global.sqrtf(r1)
            r5.m_zoom_dis0 = r6
            com.radaee.view.GLLayout r6 = r5.m_layout
            float r6 = r6.vGetZoom()
            r5.m_zoom_scale = r6
            com.radaee.reader.GLView$d r6 = new com.radaee.reader.GLView$d
            r6.<init>()
            r5.queueEvent(r6)
            com.radaee.view.ILayoutView$PDFLayoutListener r6 = r5.m_listener
            if (r6 == 0) goto Lc6
            r6.OnPDFZoomStart()
            goto Lc6
        L84:
            boolean r0 = r5.m_hold
            if (r0 == 0) goto Lc6
            float r0 = r6.getX()
            float r6 = r6.getY()
            com.radaee.reader.GLView$b r1 = new com.radaee.reader.GLView$b
            r1.<init>(r0, r6)
            r5.queueEvent(r1)
            goto Lc6
        L99:
            boolean r0 = r5.m_hold
            if (r0 == 0) goto Lc6
            r5.m_hold = r1
            float r0 = r6.getX()
            float r6 = r6.getY()
            com.radaee.reader.GLView$c r1 = new com.radaee.reader.GLView$c
            r1.<init>(r0, r6)
            r5.queueEvent(r1)
            goto Lc6
        Lb0:
            float r0 = r6.getX()
            r5.m_hold_x = r0
            float r6 = r6.getY()
            r5.m_hold_y = r6
            r5.m_hold = r2
            com.radaee.reader.GLView$t r6 = new com.radaee.reader.GLView$t
            r6.<init>()
            r5.queueEvent(r6)
        Lc6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.GLView.onTouchNone(android.view.MotionEvent):boolean");
    }

    private boolean onTouchNote(MotionEvent motionEvent) {
        if (this.m_status != 6) {
            return false;
        }
        if (motionEvent.getActionMasked() == 1) {
            GLLayout.PDFPos pDFPosVGetPos = this.m_layout.vGetPos((int) motionEvent.getX(), (int) motionEvent.getY());
            GLPage gLPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
            Page pageGetPage = this.m_doc.GetPage(gLPageVGetPage.GetPageNo());
            if (pageGetPage != null) {
                pageGetPage.ObjsStart();
                GLPage[] gLPageArr = this.m_note_pages;
                if (gLPageArr == null) {
                    this.m_note_pages = new GLPage[]{gLPageVGetPage};
                    this.m_note_indecs = new int[]{pageGetPage.GetAnnotCount()};
                } else {
                    int length = gLPageArr.length;
                    int i2 = 0;
                    while (i2 < length && this.m_note_pages[i2] != gLPageVGetPage) {
                        i2++;
                    }
                    if (i2 >= length) {
                        int i3 = length + 1;
                        GLPage[] gLPageArr2 = new GLPage[i3];
                        int[] iArr = new int[i3];
                        for (int i4 = 0; i4 < length; i4++) {
                            gLPageArr2[i4] = this.m_note_pages[i4];
                            iArr[i4] = this.m_note_indecs[i4];
                        }
                        gLPageArr2[length] = gLPageVGetPage;
                        iArr[length] = pageGetPage.GetAnnotCount();
                        this.m_note_pages = gLPageArr2;
                        this.m_note_indecs = iArr;
                    }
                }
                pageGetPage.AddAnnotText(new float[]{pDFPosVGetPos.x, pDFPosVGetPos.y});
                onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                this.m_layout.gl_render(gLPageVGetPage);
                GLCanvas gLCanvas = this.m_canvas;
                if (gLCanvas != null) {
                    gLCanvas.invalidate();
                }
                pageGetPage.Close();
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(gLPageVGetPage.GetPageNo());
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
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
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
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
        return true;
    }

    private boolean onTouchRect(MotionEvent motionEvent) {
        int i2 = 0;
        if (this.m_status != 4) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i2 < length) {
                fArr2[i2] = this.m_rects[i2];
                i2++;
            }
            fArr2[i2 + 0] = motionEvent.getX();
            fArr2[i2 + 1] = motionEvent.getY();
            fArr2[i2 + 2] = motionEvent.getX();
            fArr2[i2 + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchSelect(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.GLView.onTouchSelect(android.view.MotionEvent):boolean");
    }

    private boolean onTouchStamp(MotionEvent motionEvent) {
        int i2 = 0;
        if (this.m_status != 8) {
            return false;
        }
        float[] fArr = this.m_rects;
        int length = fArr != null ? fArr.length : 0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float[] fArr2 = new float[length + 4];
            while (i2 < length) {
                fArr2[i2] = this.m_rects[i2];
                i2++;
            }
            fArr2[i2 + 0] = motionEvent.getX();
            fArr2[i2 + 1] = motionEvent.getY();
            fArr2[i2 + 2] = motionEvent.getX();
            fArr2[i2 + 3] = motionEvent.getY();
            this.m_rects = fArr2;
        } else if (actionMasked == 1 || actionMasked == 2 || actionMasked == 3) {
            this.m_rects[length - 2] = motionEvent.getX();
            this.m_rects[length - 1] = motionEvent.getY();
        }
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchZoom(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r6.m_status
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L7
            return r1
        L7:
            int r0 = r7.getActionMasked()
            r3 = 5
            r4 = 2
            if (r0 == r2) goto L4b
            if (r0 == r4) goto L19
            r5 = 3
            if (r0 == r5) goto L4b
            r5 = 6
            if (r0 == r5) goto L4b
            goto L8f
        L19:
            int r0 = r6.m_status
            if (r0 != r2) goto L8f
            int r0 = r7.getPointerCount()
            if (r0 < r4) goto L8f
            int r0 = com.radaee.pdf.Global.def_view
            if (r0 == r3) goto L8f
            float r0 = r7.getX(r1)
            float r3 = r7.getX(r2)
            float r0 = r0 - r3
            float r1 = r7.getY(r1)
            float r7 = r7.getY(r2)
            float r1 = r1 - r7
            float r0 = r0 * r0
            float r1 = r1 * r1
            float r1 = r1 + r0
            float r7 = com.radaee.pdf.Global.sqrtf(r1)
            com.radaee.reader.GLView$e r0 = new com.radaee.reader.GLView$e
            r0.<init>(r7)
            r6.queueEvent(r0)
            goto L8f
        L4b:
            int r0 = r6.m_status
            if (r0 != r2) goto L8f
            int r0 = r7.getPointerCount()
            if (r0 != r4) goto L8f
            int r0 = com.radaee.pdf.Global.def_view
            if (r0 != r3) goto L7c
            float r0 = r7.getX(r1)
            float r3 = r7.getX(r2)
            float r0 = r0 - r3
            float r3 = r7.getY(r1)
            float r7 = r7.getY(r2)
            float r3 = r3 - r7
            float r0 = r0 * r0
            float r3 = r3 * r3
            float r3 = r3 + r0
            float r7 = com.radaee.pdf.Global.sqrtf(r3)
            com.radaee.reader.GLView$f r0 = new com.radaee.reader.GLView$f
            r0.<init>(r7)
            r6.queueEvent(r0)
        L7c:
            r6.m_status = r1
            r6.m_hold = r1
            com.radaee.reader.GLView$g r7 = new com.radaee.reader.GLView$g
            r7.<init>()
            r6.queueEvent(r7)
            com.radaee.view.ILayoutView$PDFLayoutListener r7 = r6.m_listener
            if (r7 == 0) goto L8f
            r7.OnPDFZoomEnd()
        L8f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.reader.GLView.onTouchZoom(android.view.MotionEvent):boolean");
    }

    private void runJS(String str) {
        try {
            this.m_doc.RunJS(str, new l());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void BundleRestorePos(Bundle bundle) {
        GLLayout gLLayout = this.m_layout;
        if (gLLayout != null) {
            gLLayout.getClass();
            GLLayout.PDFPos pDFPos = gLLayout.new PDFPos();
            pDFPos.pageno = bundle.getInt("view_page");
            pDFPos.x = bundle.getFloat("view_x");
            pDFPos.y = bundle.getFloat("view_y");
            if (this.m_w <= 0 || this.m_h <= 0) {
                this.m_goto_pos = pDFPos;
            } else {
                queueEvent(new j(pDFPos));
            }
        }
    }

    public void BundleSavePos(Bundle bundle) {
        GLLayout gLLayout = this.m_layout;
        if (gLLayout != null) {
            GLLayout.PDFPos pDFPosVGetPos = gLLayout.vGetPos(0, 0);
            bundle.putInt("view_page", pDFPosVGetPos.pageno);
            bundle.putFloat("view_x", pDFPosVGetPos.x);
            bundle.putFloat("view_y", pDFPosVGetPos.y);
        }
    }

    public void PDFAddAnnotRect(float f2, float f3, float f4, float f5, int i2) {
        GLPage gLPageVGetPage = this.m_layout.vGetPage(i2);
        Page pageGetPage = this.m_doc.GetPage(i2);
        pageGetPage.ObjsStart();
        pageGetPage.AddAnnotRect(new float[]{f2, f3, f2 + f4, f3 + f5}, gLPageVGetPage.ToPDFSize(Global.rect_annot_width), Global.rect_annot_color, Global.rect_annot_fill_color);
        pageGetPage.Close();
        this.m_layout.gl_render(gLPageVGetPage);
    }

    public boolean PDFCanSave() {
        GLLayout gLLayout;
        return (this.mReadOnly || (gLLayout = this.m_layout) == null || !gLLayout.vCanSave()) ? false : true;
    }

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
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
    }

    public void PDFClose() {
        PDFCancelAnnot();
        queueEvent(new o());
        synchronized (this) {
            try {
                wait();
            } catch (Exception unused) {
            }
        }
    }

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
        builder.setPositiveButton("OK", new h(editText, editText2));
        builder.setNegativeButton("Cancel", new i());
        builder.setTitle("Note Content");
        builder.setCancelable(false);
        builder.setView(relativeLayout);
        editText.setText(this.m_annot.GetPopupSubject());
        editText2.setText(this.m_annot.GetPopupText());
        editText.setEnabled((Global.g_annot_readonly && this.m_annot.IsReadOnly()) ? false : true);
        editText2.setEnabled((Global.g_annot_readonly && this.m_annot.IsReadOnly()) ? false : true);
        builder.create().show();
    }

    public void PDFEndAnnot() {
        if (this.m_status != 100) {
            return;
        }
        UIAnnotMenu uIAnnotMenu = this.m_aMenu;
        if (uIAnnotMenu != null) {
            uIAnnotMenu.hide();
        }
        Page page = this.m_annot_pg;
        if (page != null) {
            page.Close();
            this.m_annot_pg = null;
        }
        this.m_annot_page = null;
        this.m_annot_pos = null;
        this.m_annot = null;
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
        this.m_status = 0;
        try {
            UIAnnotPopEdit uIAnnotPopEdit = this.m_pEdit;
            if (uIAnnotPopEdit != null && uIAnnotPopEdit.isShowing()) {
                this.m_pEdit.dismiss();
            }
            UIAnnotPopCombo uIAnnotPopCombo = this.m_pCombo;
            if (uIAnnotPopCombo != null && uIAnnotPopCombo.isShowing()) {
                this.m_pCombo.dismiss();
            }
        } catch (Exception unused) {
        }
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFAnnotTapped(-1, null);
        }
    }

    public final void PDFFind(int i2) {
        this.m_layout.vFind(i2);
    }

    public final void PDFFindEnd() {
        this.m_layout.vFindEnd();
    }

    public final void PDFFindStart(String str, boolean z, boolean z2) {
        this.m_layout.vFindStart(str, z, z2);
    }

    public int PDFGetCurrPage() {
        return this.m_cur_pageno;
    }

    public Document PDFGetDoc() {
        return this.m_doc;
    }

    public final GLLayout.PDFPos PDFGetPos(int i2, int i3) {
        GLLayout gLLayout = this.m_layout;
        if (gLLayout != null) {
            return gLLayout.vGetPos(i2, i3);
        }
        return null;
    }

    public void PDFGotoPage(int i2) {
        GLLayout gLLayout = this.m_layout;
        if (gLLayout == null) {
            return;
        }
        if (this.m_w <= 0 || this.m_h <= 0) {
            gLLayout.getClass();
            GLLayout.PDFPos pDFPos = gLLayout.new PDFPos();
            pDFPos.pageno = i2;
            pDFPos.x = 0.0f;
            pDFPos.y = this.m_doc.GetPageHeight(i2) + 1.0f;
            this.m_goto_pos = pDFPos;
        } else {
            queueEvent(new k(i2));
        }
        this.m_canvas.postInvalidate();
    }

    public void PDFOpen(Document document, ILayoutView.PDFLayoutListener pDFLayoutListener, GLCanvas gLCanvas, int i2) {
        this.m_doc = document;
        this.m_listener = pDFLayoutListener;
        this.m_canvas = gLCanvas;
        this.m_page_gap = (i2 + 1) & (-2);
        PDFSetView(Global.def_view);
    }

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
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
            }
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
            this.m_layout.gl_render(this.m_annot_page);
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

    public void PDFRedo() {
        na2 na2VarRedo = this.m_opstack.redo();
        if (na2VarRedo == null) {
            Toast.makeText(getContext(), "No more redo.", 0).show();
            return;
        }
        na2VarRedo.b(this.m_doc);
        int iA = na2VarRedo.a(0);
        int iA2 = na2VarRedo.a(1);
        if (iA == iA2) {
            PDFGotoPage(na2VarRedo.a);
            GLLayout gLLayout = this.m_layout;
            gLLayout.gl_render(gLLayout.vGetPage(na2VarRedo.a));
            ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
            if (pDFLayoutListener != null) {
                pDFLayoutListener.OnPDFPageModified(na2VarRedo.a);
                return;
            }
            return;
        }
        PDFGotoPage(na2VarRedo.a);
        GLLayout gLLayout2 = this.m_layout;
        gLLayout2.gl_render(gLLayout2.vGetPage(iA));
        GLLayout gLLayout3 = this.m_layout;
        gLLayout3.gl_render(gLLayout3.vGetPage(iA2));
        ILayoutView.PDFLayoutListener pDFLayoutListener2 = this.m_listener;
        if (pDFLayoutListener2 != null) {
            pDFLayoutListener2.OnPDFPageModified(iA);
            this.m_listener.OnPDFPageModified(iA2);
        }
    }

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
        this.m_layout.gl_render(this.m_annot_page);
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFPageModified(this.m_annot_page.GetPageNo());
        }
        PDFEndAnnot();
    }

    public void PDFRestoreView() {
        this.m_opstack = new PDFLayoutOPStack();
        queueEvent(new q());
    }

    public boolean PDFSave() {
        return this.m_doc.Save();
    }

    public void PDFSaveView() {
        GLLayout gLLayout = this.m_layout;
        if (gLLayout != null) {
            this.m_save_pos = gLLayout.vGetPos(this.m_w >> 1, this.m_h >> 1);
        } else {
            this.m_save_pos = null;
        }
        PDFSetEditbox(2);
        queueEvent(new p());
        synchronized (this) {
            try {
                wait();
            } catch (Exception unused) {
            }
        }
    }

    public void PDFScrolltoPage(int i2) {
        GLLayout gLLayout = this.m_layout;
        if (gLLayout == null) {
            return;
        }
        if (this.m_w <= 0 || this.m_h <= 0) {
            gLLayout.getClass();
            GLLayout.PDFPos pDFPos = gLLayout.new PDFPos();
            pDFPos.pageno = i2;
            pDFPos.x = 0.0f;
            pDFPos.y = this.m_doc.GetPageHeight(i2) + 1.0f;
            this.m_goto_pos = pDFPos;
        } else {
            gLLayout.vScrolltoPage(i2);
        }
        this.m_canvas.postInvalidate();
    }

    public void PDFSetBGColor(int i2) {
        this.m_back_color = i2;
    }

    public void PDFSetEditbox(int i2) {
        if (i2 == 0) {
            this.m_status = 9;
            return;
        }
        if (i2 != 1) {
            this.m_status = 0;
            this.m_rects = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            GLPage[] gLPageArr = new GLPage[length];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4 += 4) {
                GLLayout gLLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i5 = i4 + 1;
                GLLayout.PDFPos pDFPosVGetPos = gLLayout.vGetPos((int) fArr2[i4], (int) fArr2[i5]);
                GLPage gLPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(gLPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = gLPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[4];
                    float[] fArr4 = this.m_rects;
                    int i6 = i4 + 2;
                    if (fArr4[i4] > fArr4[i6]) {
                        fArr3[0] = fArr4[i6];
                        fArr3[2] = fArr4[i4];
                    } else {
                        fArr3[0] = fArr4[i4];
                        fArr3[2] = fArr4[i6];
                    }
                    int i7 = i4 + 3;
                    if (fArr4[i5] > fArr4[i7]) {
                        fArr3[1] = fArr4[i7];
                        fArr3[3] = fArr4[i5];
                    } else {
                        fArr3[1] = fArr4[i5];
                        fArr3[3] = fArr4[i7];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    if (fArr3[2] - fArr3[0] < 80.0f) {
                        fArr3[2] = fArr3[0] + 80.0f;
                    }
                    if (fArr3[3] - fArr3[1] < 16.0f) {
                        fArr3[1] = fArr3[3] - 16.0f;
                    }
                    pageGetPage.AddAnnotEditbox(fArr3, SupportMenu.CATEGORY_MASK, gLPageVGetPage.ToPDFSize(3.0f), 0, 12.0f, SupportMenu.CATEGORY_MASK);
                    matrixCreateInvertMatrix.Destroy();
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i3) {
                            gLPageArr[i8] = gLPageVGetPage;
                            i3++;
                            break;
                        } else if (gLPageArr[i8] == gLPageVGetPage) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    pageGetPage.Close();
                }
            }
            for (int i9 = 0; i9 < i3; i9++) {
                GLPage gLPage = gLPageArr[i9];
                this.m_layout.gl_render(gLPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(gLPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public void PDFSetEllipse(int i2) {
        if (i2 == 0) {
            this.m_status = 5;
            return;
        }
        if (i2 != 1) {
            this.m_status = 0;
            this.m_rects = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            GLPage[] gLPageArr = new GLPage[length];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4 += 4) {
                GLLayout gLLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i5 = i4 + 1;
                GLLayout.PDFPos pDFPosVGetPos = gLLayout.vGetPos((int) fArr2[i4], (int) fArr2[i5]);
                GLPage gLPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(gLPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = gLPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[4];
                    float[] fArr4 = this.m_rects;
                    int i6 = i4 + 2;
                    if (fArr4[i4] > fArr4[i6]) {
                        fArr3[0] = fArr4[i6];
                        fArr3[2] = fArr4[i4];
                    } else {
                        fArr3[0] = fArr4[i4];
                        fArr3[2] = fArr4[i6];
                    }
                    int i7 = i4 + 3;
                    if (fArr4[i5] > fArr4[i7]) {
                        fArr3[1] = fArr4[i7];
                        fArr3[3] = fArr4[i5];
                    } else {
                        fArr3[1] = fArr4[i5];
                        fArr3[3] = fArr4[i7];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    pageGetPage.AddAnnotEllipse(fArr3, gLPageVGetPage.ToPDFSize(3.0f), Global.ellipse_annot_color, Global.ellipse_annot_fill_color);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    pageGetPage.Close();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i3) {
                            gLPageArr[i8] = gLPageVGetPage;
                            i3++;
                            break;
                        } else if (gLPageArr[i8] == gLPageVGetPage) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
            }
            for (int i9 = 0; i9 < i3; i9++) {
                GLPage gLPage = gLPageArr[i9];
                this.m_layout.gl_render(gLPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(gLPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public void PDFSetInk(int i2) {
        Page pageGetPage;
        if (i2 == 0) {
            this.m_status = 3;
            this.m_ink = new Ink(Global.inkWidth);
            return;
        }
        if (i2 != 1) {
            this.m_status = 0;
            this.m_ink.Destroy();
            this.m_ink = null;
            this.m_annot_page = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        this.m_status = 0;
        GLPage gLPage = this.m_annot_page;
        if (gLPage != null && (pageGetPage = this.m_doc.GetPage(gLPage.GetPageNo())) != null) {
            pageGetPage.ObjsStart();
            Matrix matrixCreateInvertMatrix = this.m_annot_page.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
            matrixCreateInvertMatrix.TransformInk(this.m_ink);
            pageGetPage.AddAnnotInk(this.m_ink);
            matrixCreateInvertMatrix.Destroy();
            int iGetAnnotCount = pageGetPage.GetAnnotCount() - 1;
            onAnnotCreated(pageGetPage.GetAnnot(iGetAnnotCount));
            this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, iGetAnnotCount));
            this.m_layout.gl_render(this.m_annot_page);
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
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public void PDFSetLine(int i2) {
        int i3;
        if (i2 == 0) {
            this.m_status = 7;
            return;
        }
        char c2 = 0;
        if (i2 != 1) {
            this.m_status = 0;
            this.m_rects = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            float[] fArr2 = new float[2];
            float[] fArr3 = new float[2];
            GLPage[] gLPageArr = new GLPage[length];
            int i4 = 0;
            int i5 = 0;
            while (i5 < length) {
                GLLayout gLLayout = this.m_layout;
                float[] fArr4 = this.m_rects;
                int i6 = i5 + 1;
                GLLayout.PDFPos pDFPosVGetPos = gLLayout.vGetPos((int) fArr4[i5], (int) fArr4[i6]);
                GLPage gLPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                float[] fArr5 = this.m_rects;
                fArr2[c2] = fArr5[i5];
                fArr2[1] = fArr5[i6];
                fArr3[c2] = fArr5[i5 + 2];
                fArr3[1] = fArr5[i5 + 3];
                Page pageGetPage = this.m_doc.GetPage(gLPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = gLPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    matrixCreateInvertMatrix.TransformPoint(fArr2);
                    matrixCreateInvertMatrix.TransformPoint(fArr3);
                    int i7 = i4;
                    i3 = i5;
                    pageGetPage.AddAnnotLine(fArr2, fArr3, 1, 0, gLPageVGetPage.ToPDFSize(3.0f), Global.line_annot_color, Global.line_annot_fill_color);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    pageGetPage.Close();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i7) {
                            gLPageArr[i8] = gLPageVGetPage;
                            i4 = i7 + 1;
                            break;
                        } else {
                            if (gLPageArr[i8] == gLPageVGetPage) {
                                i4 = i7;
                                break;
                            }
                            i8++;
                        }
                    }
                } else {
                    i3 = i5;
                }
                i5 = i3 + 4;
                c2 = 0;
            }
            int i9 = i4;
            for (int i10 = 0; i10 < i9; i10++) {
                GLPage gLPage = gLPageArr[i10];
                this.m_layout.gl_render(gLPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(gLPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public void PDFSetNote(int i2) {
        GLPage[] gLPageArr;
        if (i2 == 0) {
            this.m_note_pages = null;
            this.m_note_indecs = null;
            this.m_status = 6;
            return;
        }
        if (i2 == 1) {
            if (this.m_listener != null && (gLPageArr = this.m_note_pages) != null) {
                int length = gLPageArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    this.m_listener.OnPDFPageModified(this.m_note_pages[i3].GetPageNo());
                }
            }
            this.m_note_pages = null;
            this.m_note_indecs = null;
            this.m_status = 0;
            return;
        }
        GLPage[] gLPageArr2 = this.m_note_pages;
        if (gLPageArr2 != null) {
            int length2 = gLPageArr2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                GLPage gLPage = this.m_note_pages[i4];
                Page pageGetPage = this.m_doc.GetPage(gLPage.GetPageNo());
                pageGetPage.ObjsStart();
                int i5 = this.m_note_indecs[i4];
                while (true) {
                    Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(i5);
                    if (annotationGetAnnot != null) {
                        annotationGetAnnot.RemoveFromPage();
                        this.m_opstack.undo();
                    }
                }
                pageGetPage.Close();
                this.m_layout.gl_render(gLPage);
            }
            this.m_note_pages = null;
            this.m_note_indecs = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
            }
        }
        this.m_status = 0;
    }

    public void PDFSetPolygon(int i2) {
        Page pageGetPage;
        if (i2 == 0) {
            this.m_status = 10;
            this.m_polygon = new Path();
            return;
        }
        if (i2 != 1) {
            this.m_status = 0;
            this.m_polygon.Destroy();
            this.m_polygon = null;
            this.m_annot_page = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        this.m_status = 0;
        GLPage gLPage = this.m_annot_page;
        if (gLPage != null && (pageGetPage = this.m_doc.GetPage(gLPage.GetPageNo())) != null && this.m_polygon.GetNodeCount() > 2) {
            pageGetPage.ObjsStart();
            Matrix matrixCreateInvertMatrix = this.m_annot_page.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
            matrixCreateInvertMatrix.TransformPath(this.m_polygon);
            pageGetPage.AddAnnotPolygon(this.m_polygon, Global.line_annot_color, Global.line_annot_fill_color, this.m_annot_page.ToPDFSize(Global.line_annot_width));
            matrixCreateInvertMatrix.Destroy();
            int iGetAnnotCount = pageGetPage.GetAnnotCount() - 1;
            onAnnotCreated(pageGetPage.GetAnnot(iGetAnnotCount));
            this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, iGetAnnotCount));
            this.m_layout.gl_render(this.m_annot_page);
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
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public void PDFSetPolyline(int i2) {
        Page pageGetPage;
        if (i2 == 0) {
            this.m_status = 11;
            this.m_polygon = new Path();
            return;
        }
        if (i2 != 1) {
            this.m_status = 0;
            this.m_polygon.Destroy();
            this.m_polygon = null;
            this.m_annot_page = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        this.m_status = 0;
        GLPage gLPage = this.m_annot_page;
        if (gLPage != null && (pageGetPage = this.m_doc.GetPage(gLPage.GetPageNo())) != null && this.m_polygon.GetNodeCount() > 1) {
            pageGetPage.ObjsStart();
            Matrix matrixCreateInvertMatrix = this.m_annot_page.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
            matrixCreateInvertMatrix.TransformPath(this.m_polygon);
            pageGetPage.AddAnnotPolyline(this.m_polygon, 0, 0, Global.line_annot_color, Global.line_annot_fill_color, this.m_annot_page.ToPDFSize(Global.line_annot_width));
            matrixCreateInvertMatrix.Destroy();
            int iGetAnnotCount = pageGetPage.GetAnnotCount() - 1;
            onAnnotCreated(pageGetPage.GetAnnot(iGetAnnotCount));
            this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, iGetAnnotCount));
            this.m_layout.gl_render(this.m_annot_page);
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
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public void PDFSetRect(int i2) {
        int i3 = 4;
        if (i2 == 0) {
            this.m_status = 4;
            return;
        }
        if (i2 != 1) {
            this.m_status = 0;
            this.m_rects = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        float[] fArr = this.m_rects;
        if (fArr != null) {
            int length = fArr.length;
            GLPage[] gLPageArr = new GLPage[length];
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                GLLayout gLLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i6 = i4 + 1;
                GLLayout.PDFPos pDFPosVGetPos = gLLayout.vGetPos((int) fArr2[i4], (int) fArr2[i6]);
                GLPage gLPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(gLPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    pageGetPage.ObjsStart();
                    Matrix matrixCreateInvertMatrix = gLPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[i3];
                    float[] fArr4 = this.m_rects;
                    int i7 = i4 + 2;
                    if (fArr4[i4] > fArr4[i7]) {
                        fArr3[0] = fArr4[i7];
                        fArr3[2] = fArr4[i4];
                    } else {
                        fArr3[0] = fArr4[i4];
                        fArr3[2] = fArr4[i7];
                    }
                    int i8 = i4 + 3;
                    if (fArr4[i6] > fArr4[i8]) {
                        fArr3[1] = fArr4[i8];
                        fArr3[3] = fArr4[i6];
                    } else {
                        fArr3[1] = fArr4[i6];
                        fArr3[3] = fArr4[i8];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    pageGetPage.AddAnnotRect(fArr3, gLPageVGetPage.ToPDFSize(3.0f), Global.rect_annot_color, Global.rect_annot_fill_color);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    int i9 = 0;
                    while (true) {
                        if (i9 >= i5) {
                            gLPageArr[i9] = gLPageVGetPage;
                            i5++;
                            break;
                        } else if (gLPageArr[i9] == gLPageVGetPage) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                    pageGetPage.Close();
                }
                i4 += 4;
                i3 = 4;
            }
            for (int i10 = 0; i10 < i5; i10++) {
                GLPage gLPage = gLPageArr[i10];
                this.m_layout.gl_render(gLPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(gLPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public boolean PDFSetSelMarkup(int i2) {
        VSel vSel;
        if (this.m_status != 2 || (vSel = this.m_sel) == null || !vSel.SetSelMarkup(i2)) {
            return false;
        }
        Page pageGetPage = this.m_sel.GetPage();
        onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
        this.m_opstack.push(new la2(this.m_annot_page.GetPageNo(), pageGetPage, pageGetPage.GetAnnotCount() - 1));
        this.m_layout.gl_render(this.m_annot_page);
        GLCanvas gLCanvas = this.m_canvas;
        if (gLCanvas != null) {
            gLCanvas.invalidate();
        }
        ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
        if (pDFLayoutListener != null) {
            pDFLayoutListener.OnPDFPageModified(this.m_annot_page.GetPageNo());
        }
        return true;
    }

    public void PDFSetSelect() {
        if (this.m_status != 2) {
            this.m_sel_icon1 = BitmapFactory.decodeResource(getResources(), R.drawable.pt_start);
            this.m_sel_icon2 = BitmapFactory.decodeResource(getResources(), R.drawable.pt_end);
            this.m_annot_page = null;
            this.m_status = 2;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
                return;
            }
            return;
        }
        this.m_sel_icon1.recycle();
        this.m_sel_icon2.recycle();
        this.m_sel_icon1 = null;
        this.m_sel_icon2 = null;
        this.m_annot_page = null;
        this.m_status = 0;
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
    }

    public void PDFSetStamp(int i2) {
        if (i2 == 0) {
            this.m_status = 8;
            if (this.m_dicon == null) {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.pdf_custom_stamp);
                this.m_icon = bitmapDecodeResource;
                if (bitmapDecodeResource != null) {
                    this.m_dicon = this.m_doc.NewImage(bitmapDecodeResource, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 1) {
            this.m_status = 0;
            this.m_rects = null;
            GLCanvas gLCanvas = this.m_canvas;
            if (gLCanvas != null) {
                gLCanvas.invalidate();
            }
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
            GLPage[] gLPageArr = new GLPage[length];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4 += 4) {
                GLLayout gLLayout = this.m_layout;
                float[] fArr2 = this.m_rects;
                int i5 = i4 + 1;
                GLLayout.PDFPos pDFPosVGetPos = gLLayout.vGetPos((int) fArr2[i4], (int) fArr2[i5]);
                GLPage gLPageVGetPage = this.m_layout.vGetPage(pDFPosVGetPos.pageno);
                Page pageGetPage = this.m_doc.GetPage(gLPageVGetPage.GetPageNo());
                if (pageGetPage != null) {
                    Matrix matrixCreateInvertMatrix = gLPageVGetPage.CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY());
                    float[] fArr3 = new float[4];
                    float[] fArr4 = this.m_rects;
                    int i6 = i4 + 2;
                    if (fArr4[i4] > fArr4[i6]) {
                        fArr3[0] = fArr4[i6];
                        fArr3[2] = fArr4[i4];
                    } else {
                        fArr3[0] = fArr4[i4];
                        fArr3[2] = fArr4[i6];
                    }
                    int i7 = i4 + 3;
                    if (fArr4[i5] > fArr4[i7]) {
                        fArr3[1] = fArr4[i7];
                        fArr3[3] = fArr4[i5];
                    } else {
                        fArr3[1] = fArr4[i5];
                        fArr3[3] = fArr4[i7];
                    }
                    matrixCreateInvertMatrix.TransformRect(fArr3);
                    pageGetPage.ObjsStart();
                    pageGetPage.AddAnnotBitmap(this.m_dicon, fArr3);
                    matrixCreateInvertMatrix.Destroy();
                    onAnnotCreated(pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1));
                    this.m_opstack.push(new la2(pDFPosVGetPos.pageno, pageGetPage, pageGetPage.GetAnnotCount() - 1));
                    pageGetPage.Close();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i3) {
                            gLPageArr[i8] = gLPageVGetPage;
                            i3++;
                            break;
                        } else if (gLPageArr[i8] == gLPageVGetPage) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
            }
            for (int i9 = 0; i9 < i3; i9++) {
                GLPage gLPage = gLPageArr[i9];
                this.m_layout.gl_render(gLPage);
                ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
                if (pDFLayoutListener != null) {
                    pDFLayoutListener.OnPDFPageModified(gLPage.GetPageNo());
                }
            }
        }
        this.m_status = 0;
        this.m_rects = null;
        GLCanvas gLCanvas2 = this.m_canvas;
        if (gLCanvas2 != null) {
            gLCanvas2.invalidate();
        }
        Bitmap bitmap2 = this.m_icon;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.m_icon = null;
    }

    public void PDFSetView(int i2) {
        queueEvent(new r(i2));
    }

    public void PDFUndo() {
        na2 na2VarUndo = this.m_opstack.undo();
        if (na2VarUndo == null) {
            Toast.makeText(getContext(), "No more undo.", 0).show();
            return;
        }
        na2VarUndo.c(this.m_doc);
        int iA = na2VarUndo.a(0);
        int iA2 = na2VarUndo.a(1);
        if (iA == iA2) {
            PDFGotoPage(na2VarUndo.a);
            GLLayout gLLayout = this.m_layout;
            gLLayout.gl_render(gLLayout.vGetPage(na2VarUndo.a));
            ILayoutView.PDFLayoutListener pDFLayoutListener = this.m_listener;
            if (pDFLayoutListener != null) {
                pDFLayoutListener.OnPDFPageModified(na2VarUndo.a);
                return;
            }
            return;
        }
        PDFGotoPage(na2VarUndo.a);
        GLLayout gLLayout2 = this.m_layout;
        gLLayout2.gl_render(gLLayout2.vGetPage(iA));
        GLLayout gLLayout3 = this.m_layout;
        gLLayout3.gl_render(gLLayout3.vGetPage(iA2));
        ILayoutView.PDFLayoutListener pDFLayoutListener2 = this.m_listener;
        if (pDFLayoutListener2 != null) {
            pDFLayoutListener2.OnPDFPageModified(iA);
            this.m_listener.OnPDFPageModified(iA2);
        }
    }

    public void PDFUpdateCurrPage() {
        GLPage gLPageVGetPage;
        GLLayout gLLayout = this.m_layout;
        if (gLLayout == null || (gLPageVGetPage = gLLayout.vGetPage(this.m_cur_pageno)) == null) {
            return;
        }
        this.m_layout.gl_render(gLPageVGetPage);
    }

    @Override // com.radaee.reader.GLCanvas.CanvasListener
    public void drawLayer(Canvas canvas) {
        Ink ink;
        GLLayout gLLayout = this.m_layout;
        if (gLLayout != null) {
            gLLayout.vFindDraw(canvas);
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
        if (Global.debug_mode) {
            try {
                if (this.m_amgr == null) {
                    this.m_amgr = (ActivityManager) getContext().getSystemService("activity");
                    this.m_info_paint.setARGB(255, 255, 0, 0);
                    this.m_info_paint.setTextSize(30.0f);
                }
                this.m_amgr.getMemoryInfo(this.m_info);
                canvas.drawText("AvialMem:" + (this.m_info.availMem / 1048576) + " M", 20.0f, 150.0f, this.m_info_paint);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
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

    public void setAnnotMenu(UIAnnotMenu uIAnnotMenu) {
        this.m_aMenu = uIAnnotMenu;
    }

    public void setReadOnly(boolean z) {
        this.mReadOnly = z;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        queueEvent(new m());
        super.surfaceCreated(surfaceHolder);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        queueEvent(new n());
        super.surfaceDestroyed(surfaceHolder);
    }

    public float[] toPDFRect(float[] fArr) {
        GLLayout gLLayout = this.m_layout;
        if (gLLayout != null) {
            gLLayout.vGetPage(PDFGetCurrPage()).CreateInvertMatrix(this.m_layout.vGetX(), this.m_layout.vGetY()).TransformRect(fArr);
        }
        return fArr;
    }

    public GLView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_status = 0;
        this.m_back_color = -4144960;
        this.mReadOnly = false;
        this.m_page_gap = 4;
        this.m_cur_pageno = 0;
        this.m_hold = false;
        this.m_info = new ActivityManager.MemoryInfo();
        this.m_info_paint = new Paint();
        this.m_annot = null;
        this.m_annot_pos = null;
        this.m_annot_page = null;
        this.m_annot_pg = null;
        this.m_ink = null;
        this.m_icon = null;
        this.m_dicon = null;
        this.m_opstack = new PDFLayoutOPStack();
        this.m_sel_icon1 = null;
        this.m_sel_icon2 = null;
        this.m_pEdit = null;
        this.m_pCombo = null;
        this.m_aMenu = null;
        this.m_edit_type = 0;
        this.m_sel = null;
        this.m_goto_pos = null;
        init(context);
    }
}
