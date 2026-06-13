package com.radaee.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.radaee.pdf.Document;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class PDFPageGridAdt extends BaseAdapter {
    private static float ms_density;
    private Context m_ctx;
    private Document m_doc;
    private boolean m_modified;
    private d[] m_pages;
    private d[] m_pages_org;
    private e m_thread;

    public class a implements View.OnClickListener {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = this.a;
            int i = dVar.i + 90;
            dVar.i = i;
            int i2 = i % 360;
            dVar.i = i2;
            int i3 = i2 - dVar.h;
            if (i3 < 0) {
                i3 += 360;
            }
            dVar.b.setPivotX(r3.getWidth() / 2);
            this.a.b.setPivotY(r3.getHeight() / 2);
            this.a.b.setRotation(i3);
            PDFPageGridAdt.this.m_modified = true;
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ d a;

        public b(d dVar) {
            this.a = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PDFPageGridAdt.this.m_pages.length < 2) {
                return;
            }
            this.a.j = true;
            PDFPageGridAdt.this.m_thread.a(this.a);
            PDFPageGridAdt.this.m_modified = true;
            PDFPageGridAdt.this.refresh_pages();
        }
    }

    public class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message == null) {
                return;
            }
            d dVar = (d) message.obj;
            if (message.what == 1) {
                dVar.c = null;
                dVar.k = 0;
            }
            dVar.b.setImageBitmap(dVar.c);
        }
    }

    public class d {
        public RelativeLayout a;
        public ImageView b;
        public Bitmap c;
        public Page d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public boolean j;
        public int k;

        public d() {
        }
    }

    public class e extends Thread {
        public Handler b;
        public a a = null;
        public boolean c = false;
        public boolean d = false;

        public class a extends Handler {
            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message == null) {
                    getLooper().quit();
                    return;
                }
                int i = message.what;
                boolean z = true;
                if (i != 0) {
                    if (i != 1) {
                        super.handleMessage(message);
                        getLooper().quit();
                        return;
                    }
                    d dVar = (d) message.obj;
                    Page page = dVar.d;
                    if (page != null) {
                        page.Close();
                        dVar.d = null;
                    }
                    Handler handler = e.this.b;
                    handler.sendMessage(handler.obtainMessage(1, dVar));
                    super.handleMessage(message);
                    return;
                }
                d dVar2 = (d) message.obj;
                if (dVar2.k < 0) {
                    z = false;
                } else {
                    float fGetPageWidth = PDFPageGridAdt.this.m_doc.GetPageWidth(dVar2.g);
                    float fGetPageHeight = PDFPageGridAdt.this.m_doc.GetPageHeight(dVar2.g);
                    float f = dVar2.e / fGetPageWidth;
                    float f2 = dVar2.f / fGetPageHeight;
                    if (f > f2) {
                        f = f2;
                    }
                    int i2 = (int) (fGetPageHeight * f);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (fGetPageWidth * f), i2, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.eraseColor(-1);
                    Page pageGetPage = PDFPageGridAdt.this.m_doc.GetPage(dVar2.g);
                    Matrix matrix = new Matrix(f, -f, 0.0f, i2);
                    dVar2.d = pageGetPage;
                    pageGetPage.RenderToBmp(bitmapCreateBitmap, matrix);
                    matrix.Destroy();
                    if (dVar2.k < 0) {
                        bitmapCreateBitmap.recycle();
                        z = false;
                    } else {
                        dVar2.c = bitmapCreateBitmap;
                        dVar2.k = 2;
                    }
                }
                if (z) {
                    Handler handler2 = e.this.b;
                    handler2.sendMessage(handler2.obtainMessage(0, dVar2));
                }
                super.handleMessage(message);
            }
        }

        public e(Handler handler) {
            this.b = handler;
        }

        public final synchronized void a(d dVar) {
            boolean z;
            if (dVar.k > 0) {
                dVar.k = -1;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                a aVar = this.a;
                aVar.sendMessage(aVar.obtainMessage(1, dVar));
            }
        }

        @Override // java.lang.Thread
        public final synchronized void destroy() {
            try {
                this.a.sendEmptyMessage(100);
                join();
                this.a = null;
                this.b = null;
            } catch (InterruptedException unused) {
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Looper.prepare();
            setPriority(10);
            this.a = new a(Looper.myLooper());
            synchronized (this) {
                if (this.d) {
                    notify();
                } else {
                    this.c = true;
                }
            }
            Looper.loop();
        }

        @Override // java.lang.Thread
        public final void start() {
            super.start();
            synchronized (this) {
                try {
                    if (this.c) {
                        this.c = false;
                    } else {
                        this.d = true;
                        wait();
                        this.d = false;
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public PDFPageGridAdt(Context context, Document document) {
        this.m_ctx = context;
        this.m_doc = document;
        ms_density = context.getResources().getDisplayMetrics().density;
        int iGetPageCount = this.m_doc.GetPageCount();
        this.m_pages_org = new d[iGetPageCount];
        this.m_pages = new d[iGetPageCount];
        for (int i = 0; i < iGetPageCount; i++) {
            d dVar = new d();
            RelativeLayout relativeLayout = (RelativeLayout) View.inflate(this.m_ctx, R.layout.item_page, null);
            dVar.a = relativeLayout;
            dVar.b = (ImageView) relativeLayout.findViewById(R.id.img_page);
            int i2 = (int) (ms_density * 100.0f);
            dVar.e = i2;
            dVar.f = i2;
            dVar.g = i;
            Page pageGetPage = this.m_doc.GetPage(i);
            int iGetRotate = pageGetPage.GetRotate();
            dVar.i = iGetRotate;
            dVar.h = iGetRotate;
            pageGetPage.Close();
            this.m_pages_org[i] = dVar;
            this.m_pages[i] = dVar;
            ((ImageView) dVar.a.findViewById(R.id.img_rotate)).setOnClickListener(new a(dVar));
            ((ImageView) dVar.a.findViewById(R.id.img_delete)).setOnClickListener(new b(dVar));
        }
        e eVar = new e(new c(Looper.getMainLooper()));
        this.m_thread = eVar;
        eVar.start();
    }

    private int dp2px(float f) {
        return (int) ((f * ms_density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refresh_pages() {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            d[] dVarArr = this.m_pages_org;
            if (i2 >= dVarArr.length) {
                break;
            }
            if (!dVarArr[i2].j) {
                i3++;
            }
            i2++;
        }
        this.m_pages = new d[i3];
        int i4 = 0;
        while (true) {
            d[] dVarArr2 = this.m_pages_org;
            if (i >= dVarArr2.length) {
                notifyDataSetChanged();
                return;
            }
            d dVar = dVarArr2[i];
            if (!dVar.j) {
                this.m_pages[i4] = dVar;
                i4++;
            }
            i++;
        }
    }

    public void close() {
        this.m_thread.destroy();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.m_doc == null) {
            return 0;
        }
        return this.m_pages.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (this.m_doc == null) {
            return null;
        }
        return this.m_pages[i];
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    public boolean[] getRemoval() {
        boolean[] zArr = new boolean[this.m_pages_org.length];
        int i = 0;
        while (true) {
            d[] dVarArr = this.m_pages_org;
            if (i >= dVarArr.length) {
                return zArr;
            }
            zArr[i] = dVarArr[i].j;
            i++;
        }
    }

    public int[] getRotate() {
        int[] iArr = new int[this.m_pages_org.length];
        int i = 0;
        while (true) {
            d[] dVarArr = this.m_pages_org;
            if (i >= dVarArr.length) {
                return iArr;
            }
            iArr[i] = (dVarArr[i].h << 16) | dVarArr[i].i;
            i++;
        }
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        d dVar;
        if (this.m_doc == null || (dVar = this.m_pages[i]) == null) {
            return null;
        }
        return dVar.a;
    }

    public boolean isModified() {
        return this.m_modified;
    }

    public void refresh_range(int i, int i2) {
        int i3 = 0;
        while (i3 < i) {
            this.m_thread.a(this.m_pages[i3]);
            i3++;
        }
        while (i3 < i2) {
            e eVar = this.m_thread;
            int i4 = i3 + 1;
            d dVar = this.m_pages[i3];
            synchronized (eVar) {
                boolean z = true;
                if (dVar.k == 0) {
                    dVar.k = 1;
                } else {
                    z = false;
                }
                if (z) {
                    e.a aVar = eVar.a;
                    aVar.sendMessage(aVar.obtainMessage(0, dVar));
                }
            }
            i3 = i4;
        }
        while (true) {
            d[] dVarArr = this.m_pages;
            if (i3 >= dVarArr.length) {
                return;
            }
            this.m_thread.a(dVarArr[i3]);
            i3++;
        }
    }
}
