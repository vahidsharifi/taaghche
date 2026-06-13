package ir.taaghche.taaghche_epub.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a21;
import defpackage.by2;
import defpackage.de2;
import defpackage.ea0;
import defpackage.eg1;
import defpackage.ij3;
import defpackage.ks0;
import defpackage.ls0;
import defpackage.mm3;
import defpackage.z92;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class EpubReaderView extends FrameLayout implements eg1 {
    public static float y = 100.0f;
    public SparseArray<f> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public float e;
    public float f;
    public ArrayList<ls0> g;
    public ArrayList<ks0> h;
    public ArrayList<mm3> i;
    public FrameLayout j;
    public LinearLayout k;
    public TextView l;
    public TextView m;
    public de2 n;
    public View o;
    public View p;
    public View q;
    public float r;
    public ij3 s;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Iterator<ks0> it = EpubReaderView.this.h.iterator();
            while (it.hasNext()) {
                it.next().g();
            }
            return true;
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Iterator<ks0> it = EpubReaderView.this.h.iterator();
            while (it.hasNext()) {
                it.next().f();
            }
            return true;
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ GestureDetector a;

        public c(GestureDetector gestureDetector) {
            this.a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.a.onTouchEvent(motionEvent);
        }
    }

    public class d implements View.OnTouchListener {
        public final /* synthetic */ GestureDetector a;

        public d(GestureDetector gestureDetector) {
            this.a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.a.onTouchEvent(motionEvent);
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EpubReaderView epubReaderView = EpubReaderView.this;
            int i = this.a;
            Iterator<ks0> it = epubReaderView.h.iterator();
            while (it.hasNext()) {
                it.next().a(view, i);
            }
        }
    }

    public class f {
        public int a;
        public z92 b;

        public f(int i, z92 z92Var) {
            this.a = i;
            this.b = z92Var;
        }
    }

    public EpubReaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new SparseArray<>();
        this.b = false;
        this.c = false;
        this.d = false;
        this.r = 0.0f;
        j(context, attributeSet);
    }

    public final void a(int i, int i2, int i3, int i4, Object obj) {
        if (this.a.get(i) != null) {
            this.a.get(i).b.setStrokeColor(i(i2));
            this.a.get(i).b.setColor(i2);
            this.a.get(i).b.setTag(obj);
            return;
        }
        int i5 = i4 / 4;
        z92 z92Var = new z92(getContext(), null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i4, i4);
        z92Var.setPadding(i5, i5, i5, i5);
        layoutParams.topMargin = i3 - (i4 / 2);
        z92Var.setBackgroundColor(this.s.k(getContext()));
        float dimension = getContext().getResources().getDimension(R.dimen.note_pointer_width);
        float dimension2 = getContext().getResources().getDimension(R.dimen.note_pointer_height);
        z92Var.i = dimension;
        z92Var.h = dimension2;
        z92Var.c = null;
        z92Var.invalidate();
        z92Var.setStrokeColor(i(i2));
        z92Var.setColor(i2);
        z92Var.setRadius(getContext().getResources().getDimension(R.dimen.note_radius));
        z92Var.setBorderWidth(getContext().getResources().getDimension(R.dimen.note_border));
        if (!z92Var.j) {
            z92Var.j = true;
            z92Var.invalidate();
        }
        z92Var.setLayoutParams(layoutParams);
        z92Var.setTag(obj);
        z92Var.setOnClickListener(new e(i));
        this.j.addView(z92Var);
        this.a.append(i, new f(i2, z92Var));
    }

    public final void b(mm3 mm3Var) {
        this.i.add(mm3Var);
    }

    public final int c(int i) {
        return Color.argb(75, Math.min(Color.red(i), 255), Math.min(Color.green(i), 255), Math.min(Color.blue(i), 255));
    }

    public final void d(ea0 ea0Var) {
        this.n.setTextSize(ea0Var.d);
        this.n.setTextColor(ea0Var.n);
        this.n.setBackgroundColor(ea0Var.o);
        this.n.setLineSpacing(ea0Var.e, 1.0f);
        this.n.setPadding(ea0Var.j, ea0Var.k, ea0Var.l, ea0Var.m);
        if (ea0Var.b) {
            this.n.setTypeface(a21.a(getContext(), ea0Var.c));
        }
    }

    public final void e(float f2, float f3) {
        Iterator<ls0> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(f2);
        }
    }

    public final void f(float f2, float f3) {
        Iterator<ls0> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().e(f2);
        }
    }

    public final void g(String str) {
        this.l.setTypeface(a21.a(getContext(), str));
        this.m.setTypeface(a21.a(getContext(), str));
    }

    public de2 getEpubReaderView() {
        return this.n;
    }

    public String getFooter() {
        return this.m.getText().toString();
    }

    public int getFooterHeight() {
        return this.m.getHeight();
    }

    public String getHeader() {
        return this.l.getText().toString();
    }

    public int getHeaderHeight() {
        return this.l.getHeight();
    }

    public float getPageSeparatorWidth() {
        return this.r;
    }

    public View getReaderView() {
        return this.j;
    }

    public View getShadowView() {
        return this.o;
    }

    public final void h(ij3 ij3Var) {
        this.s = ij3Var;
        this.o.setBackgroundDrawable(ij3Var.E(getContext()));
        this.l.setBackgroundColor(ij3Var.k(getContext()));
        this.l.setTextColor(ij3Var.Q(getContext()));
        this.m.setBackgroundColor(ij3Var.k(getContext()));
        this.m.setTextColor(ij3Var.b(getContext()));
        this.r = ij3Var.d(getContext());
        this.k.setBackgroundColor(ij3Var.k(getContext()));
        this.q.setBackgroundColor(ij3Var.Q(getContext()));
        this.p.setBackgroundColor(ij3Var.Q(getContext()));
    }

    public final int i(int i) {
        return Color.argb(Color.alpha(i), Math.min(Math.round(Color.red(i) * 0.9f), 255), Math.min(Math.round(Color.green(i) * 0.9f), 255), Math.min(Math.round(Color.blue(i) * 0.9f), 255));
    }

    public final void j(Context context, AttributeSet attributeSet) {
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        de2 de2Var = new de2(context, null, R.attr.editTextStyle);
        this.n = de2Var;
        de2Var.setGravity(48);
        this.l = new TextView(context);
        this.m = new TextView(context);
        this.o = new View(context);
        this.p = new View(context);
        this.q = new View(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(2, -1);
        layoutParams.gravity = 5;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(2, -1);
        layoutParams.gravity = 3;
        this.p.setVisibility(8);
        this.q.setVisibility(8);
        this.p.setLayoutParams(layoutParams);
        this.q.setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        this.n.setLayoutParams(layoutParams3);
        this.n.setLineSpacing(0.0f, 1.0f);
        this.n.setContainer(this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, by2.c);
            TextView textView = new TextView(new ContextThemeWrapper(context, typedArrayObtainStyledAttributes.getResourceId(1, R.style.defaultHeaderStyle)));
            this.l = textView;
            textView.setMaxLines(1);
            TextView textView2 = new TextView(new ContextThemeWrapper(context, typedArrayObtainStyledAttributes.getResourceId(0, R.style.defaultHeaderStyle)));
            this.m = textView2;
            textView2.setMaxLines(1);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.l.setLayoutParams(new FrameLayout.LayoutParams(-1, 80));
            this.l.setBackgroundColor(0);
            this.l.setEllipsize(TextUtils.TruncateAt.END);
            this.l.setGravity(17);
            this.l.setMaxLines(1);
            this.l.setPadding(30, 0, 30, 0);
            this.m.setLayoutParams(new FrameLayout.LayoutParams(-1, 80));
            this.m.setBackgroundColor(0);
            this.m.setEllipsize(TextUtils.TruncateAt.END);
            this.m.setGravity(17);
            this.m.setMaxLines(1);
            this.m.setPadding(30, 0, 30, 0);
        }
        this.o.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.l.setTypeface(a21.a(context, "NazanintarEpub"));
        this.m.setTypeface(a21.a(context, "NazanintarEpub"));
        GestureDetector gestureDetector = new GestureDetector(context, new a());
        GestureDetector gestureDetector2 = new GestureDetector(context, new b());
        this.l.setOnTouchListener(new c(gestureDetector));
        this.m.setOnTouchListener(new d(gestureDetector2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k = linearLayout;
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.k.setOrientation(1);
        this.k.addView(this.l);
        this.k.addView(this.n);
        this.k.addView(this.m);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.j.addView(this.k);
        addView(this.o);
        addView(this.j);
        addView(this.p);
        addView(this.q);
    }

    public final void k(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        motionEvent.getY();
        if (x <= y) {
            Iterator<ks0> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        } else if (x >= getWidth() - y) {
            Iterator<ks0> it2 = this.h.iterator();
            while (it2.hasNext()) {
                it2.next().b();
            }
        } else {
            Iterator<ks0> it3 = this.h.iterator();
            while (it3.hasNext()) {
                it3.next().e();
            }
        }
    }

    public final void l(int i) {
        if (this.a.get(i) != null) {
            this.j.removeView(this.a.get(i).b);
            this.a.delete(i);
        }
    }

    public final void m(mm3 mm3Var) {
        this.i.remove(mm3Var);
    }

    public void setFontTypeface(Typeface typeface) {
        this.l.setTypeface(typeface);
        this.m.setTypeface(typeface);
        this.n.setTypeface(typeface);
    }

    @Override // defpackage.eg1
    public void setFooter(String str) {
        this.m.setText(str);
    }

    @Override // defpackage.eg1
    public void setHeader(String str) {
        this.l.setText(str);
    }

    public EpubReaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new SparseArray<>();
        this.b = false;
        this.c = false;
        this.d = false;
        this.r = 0.0f;
        j(context, attributeSet);
    }
}
