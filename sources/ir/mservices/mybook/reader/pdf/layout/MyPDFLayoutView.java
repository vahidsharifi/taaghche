package ir.mservices.mybook.reader.pdf.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;
import com.radaee.reader.PDFLayoutView;
import com.radaee.view.ILayoutView;
import com.radaee.view.PDFLayout;
import defpackage.qk2;
import defpackage.z62;

/* JADX INFO: loaded from: classes2.dex */
public class MyPDFLayoutView extends PDFLayoutView {
    public z62 a;
    public Context b;
    public int c;
    public float d;
    public float e;
    public float f;
    public PDFLayout.PDFPos g;
    public DecelerateInterpolator h;
    public float i;
    public float j;
    public long k;
    public boolean l;
    public a m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MyPDFLayoutView myPDFLayoutView = MyPDFLayoutView.this;
            long j = (long) (myPDFLayoutView.k + 100.0f);
            myPDFLayoutView.k = j;
            if (j >= 1000) {
                myPDFLayoutView.m_status = 0;
                myPDFLayoutView.m_zooming = true;
                myPDFLayoutView.m_layout.vZoomConfirmed();
                MyPDFLayoutView.this.invalidate();
                return;
            }
            float interpolation = myPDFLayoutView.h.getInterpolation(j / 1000.0f);
            MyPDFLayoutView myPDFLayoutView2 = MyPDFLayoutView.this;
            float fVGetMinScale = (((1.0f - interpolation) * myPDFLayoutView2.i) + (myPDFLayoutView2.j * interpolation)) / myPDFLayoutView2.m_layout.vGetMinScale();
            MyPDFLayoutView myPDFLayoutView3 = MyPDFLayoutView.this;
            myPDFLayoutView3.m_layout.vZoomSet((int) myPDFLayoutView3.e, (int) myPDFLayoutView3.f, myPDFLayoutView3.g, fVGetMinScale);
            MyPDFLayoutView.this.invalidate();
            MyPDFLayoutView.this.postDelayed(this, 20L);
        }
    }

    public class b extends PDFLayoutView.PDFGestureListener {
        public b() {
            super();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00c1  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x012a  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x01a3  */
        @Override // com.radaee.reader.PDFLayoutView.PDFGestureListener, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onDoubleTap(android.view.MotionEvent r21) {
            /*
                Method dump skipped, instruction units count: 423
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: ir.mservices.mybook.reader.pdf.layout.MyPDFLayoutView.b.onDoubleTap(android.view.MotionEvent):boolean");
        }
    }

    public static class c {
        public int a;
        public int b;
        public float c;
        public float d;
        public float e;
        public float f;

        public c(float[] fArr) {
            this.c = fArr[0];
            this.d = fArr[1];
            this.e = fArr[2];
            this.f = fArr[3];
        }

        public final float a() {
            return (this.f + this.d) / 2.0f;
        }

        public final void b(float[] fArr) {
            this.c = Math.min(this.c, fArr[0]);
            this.d = Math.min(this.d, fArr[1]);
            this.e = Math.max(this.e, fArr[2]);
            this.f = Math.max(this.f, fArr[3]);
        }
    }

    public static class d {
        public int a;
        public float b;
        public float c;
        public float d;
        public float e;
        public int f;
        public int g;

        public d(int i, c cVar) {
            this.a = i;
            this.b = cVar.c;
            this.c = cVar.d;
            this.d = cVar.e;
            this.e = cVar.f;
            this.f = cVar.a;
            this.g = cVar.b;
        }

        public final void a(c cVar) {
            this.b = Math.min(this.b, cVar.c);
            this.c = Math.min(this.c, cVar.d);
            this.d = Math.max(this.d, cVar.e);
            this.e = Math.max(this.e, cVar.f);
            this.f = Math.min(this.f, cVar.a);
            this.g = Math.max(this.g, cVar.b);
        }
    }

    public MyPDFLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = null;
        this.c = -1;
        this.d = -1.0f;
        this.h = new DecelerateInterpolator(2.0f);
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0L;
        this.l = false;
        this.m = new a();
        this.m_gesture = new GestureDetector(context, new b());
    }

    @Override // com.radaee.reader.PDFLayoutView, com.radaee.view.ILayoutView
    public final void PDFFindEnd() {
        this.m_layout.vFindEnd();
    }

    public final void a(Document document, boolean z, ILayoutView.PDFLayoutListener pDFLayoutListener, z62 z62Var, Context context) {
        this.a = z62Var;
        this.b = context;
        Global.rtol = z;
        super.PDFOpen(document, pDFLayoutListener);
    }

    public final c b(Page page, int i) {
        float[] fArr = new float[4];
        page.ObjsGetCharRect(i, fArr);
        float f = fArr[3] - fArr[1];
        float f2 = (fArr[1] + fArr[3]) / 2.0f;
        c cVar = new c(fArr);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = i - 1; i4 >= 0; i4--) {
            page.ObjsGetCharRect(i4, fArr);
            if (Math.abs(((fArr[1] + fArr[3]) / 2.0f) - f2) >= f) {
                break;
            }
            if (!" ".equals(page.ObjsGetString(i4, i4))) {
                cVar.b(fArr);
            }
            i3++;
        }
        int iObjsGetCharCount = page.ObjsGetCharCount();
        for (int i5 = i + 1; i5 < iObjsGetCharCount; i5++) {
            page.ObjsGetCharRect(i5, fArr);
            if (Math.abs(((fArr[1] + fArr[3]) / 2.0f) - f2) >= f) {
                break;
            }
            if (!" ".equals(page.ObjsGetString(i5, i5))) {
                cVar.b(fArr);
            }
            i2++;
        }
        cVar.a = i - i3;
        cVar.b = i + i2;
        return cVar;
    }

    public final void c(float f, float f2) {
        this.m_status = 1;
        this.m_layout.vZoomStart();
        this.k = 0L;
        this.i = this.m_layout.vGetScale();
        this.j = this.m_layout.vGetMinScale();
        this.e = f;
        this.f = f2;
        this.c = -1;
        post(this.m);
    }

    public final void d(PDFLayout.PDFPos pDFPos, float f, float f2) {
        float fVGetScale = this.m_layout.vGetScale();
        this.i = fVGetScale;
        if (fVGetScale >= this.m_layout.vGetMinScale() * 1.8f) {
            c(f, f2);
            return;
        }
        PDFLayout.PDFPos pDFPos2 = new PDFLayout.PDFPos();
        this.g = pDFPos2;
        pDFPos2.pageno = pDFPos.pageno;
        pDFPos2.x = pDFPos.x;
        pDFPos2.y = pDFPos.y;
        this.m_status = 1;
        this.m_layout.vZoomStart();
        this.k = 50L;
        this.j = this.m_layout.vGetMinScale() * 2.5f;
        this.e = f;
        this.f = f2;
        this.c = -1;
        this.l = true;
        post(this.m);
    }

    @Override // com.radaee.reader.PDFLayoutView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m_layout == null) {
            return false;
        }
        if (this.c != -1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.d = motionEvent.getX();
            } else if (action != 1) {
                if (action == 2 && !this.l && this.d != -1.0f && Math.abs(motionEvent.getX() - this.d) > qk2.c(85.0f, this.b)) {
                    this.c = -1;
                    this.d = -1.0f;
                }
            } else if (this.l) {
                this.l = false;
            } else if (this.d != -1.0f && Math.abs(motionEvent.getX() - this.d) > qk2.c(85.0f, this.b)) {
                this.c = -1;
                this.d = -1.0f;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
