package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class ks1 extends xb1 {
    public static final /* synthetic */ int H0 = 0;
    public String B0;
    public View C0;
    public EditText D0;
    public ImageView E0;
    public ImageView F0;
    public oi3 G0;

    public class a implements uq0<jp> {
        public a() {
        }

        @Override // defpackage.uq0
        public final void a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x004f A[Catch: all -> 0x007a, Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:4:0x001e, B:6:0x0024, B:8:0x005c, B:10:0x0062, B:11:0x0068, B:7:0x004f), top: B:28:0x001e, outer: #1 }] */
        @Override // defpackage.uq0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.util.List<defpackage.jp> b() {
            /*
                r9 = this;
                ks1 r0 = defpackage.ks1.this
                oi3 r1 = r0.G0
                dg1 r1 = r1.c
                java.lang.String r2 = r0.B0
                int r0 = r0.T
                int r3 = defpackage.es1.x0
                he0 r1 = (defpackage.he0) r1
                dr2 r1 = r1.a
                io.realm.l r1 = r1.b()
                r4 = 2
                r5 = 0
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.String r6 = "ownershipState"
                if (r2 == 0) goto L4f
                int r7 = r2.length()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                if (r7 == 0) goto L4f
                java.lang.Class<jp> r7 = defpackage.jp.class
                vr2 r7 = r1.m0(r7)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r7.a()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r7.x(r6, r5)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                java.lang.String r8 = "title"
                r7.c(r8, r2, r4)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r7.f()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r7.y()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r7.a()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r7.x(r6, r5)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                java.lang.String r5 = "tagRefs.tag"
                r6 = 1
                r7.c(r5, r2, r6)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r7.f()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                wr2 r2 = r7.m()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                goto L5c
            L4f:
                java.lang.Class<jp> r2 = defpackage.jp.class
                vr2 r2 = r1.m0(r2)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r2.x(r6, r5)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                wr2 r2 = r2.m()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
            L5c:
                int r5 = r2.size()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                if (r0 < r5) goto L68
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                r0.<init>()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                goto L8b
            L68:
                int r5 = r2.size()     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                int r3 = r3 + r0
                int r3 = java.lang.Math.min(r5, r3)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                java.util.List r0 = r2.subList(r0, r3)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                java.util.List r0 = r1.a0(r0)     // Catch: java.lang.Throwable -> L7a java.lang.Exception -> L7c
                goto L8b
            L7a:
                r0 = move-exception
                goto Lc0
            L7c:
                r0 = move-exception
                defpackage.pa.d(r0)     // Catch: java.lang.Throwable -> L7a
                defpackage.pa.i(r0)     // Catch: java.lang.Throwable -> L7a
                r0.printStackTrace()     // Catch: java.lang.Throwable -> L7a
                java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7a
                r0.<init>()     // Catch: java.lang.Throwable -> L7a
            L8b:
                r1.close()
                java.util.Iterator r1 = r0.iterator()
            L92:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto La4
                java.lang.Object r2 = r1.next()
                jp r2 = (defpackage.jp) r2
                ks1 r3 = defpackage.ks1.this
                r3.A3(r2)
                goto L92
            La4:
                ks1 r1 = defpackage.ks1.this
                int r2 = r1.T
                int r3 = r0.size()
                int r3 = r3 + r2
                r1.T = r3
                ks1 r1 = defpackage.ks1.this
                int r2 = r1.T
                if (r2 != 0) goto Lbf
                ir.taaghche.generics.base.MservicesActivity r1 = r1.h
                xy0 r2 = new xy0
                r2.<init>(r9, r4)
                r1.runOnUiThread(r2)
            Lbf:
                return r0
            Lc0:
                r1.close()
                goto Lc5
            Lc4:
                throw r0
            Lc5:
                goto Lc4
            */
            throw new UnsupportedOperationException("Method not decompiled: ks1.a.b():java.util.List");
        }

        @Override // defpackage.uq0
        public final void reset() {
            ks1 ks1Var = ks1.this;
            int i = ks1.H0;
            ks1Var.T = 0;
        }
    }

    public class b extends d72 {
        public b() {
        }

        @Override // defpackage.d72, android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            super.onTextChanged(charSequence, i, i2, i3);
            ks1.this.B0 = charSequence.toString();
            ks1.this.o3();
        }
    }

    @Override // defpackage.es1, defpackage.t42
    public final void N2(mc mcVar) {
        super.N2(mcVar);
        View view = this.C0;
        if (view != null) {
            view.setBackgroundColor(mcVar.r0(this.h));
            this.D0.setTextColor(mcVar.Q1(this.h));
            this.D0.setHintTextColor(mcVar.I1(this.h));
            this.E0.setColorFilter(mcVar.Q1(this.h));
            this.F0.setColorFilter(mcVar.Q1(this.h));
        }
    }

    @Override // defpackage.es1, defpackage.xq0
    public final View U2() {
        return null;
    }

    @Override // defpackage.es1, defpackage.xq0
    public final uq0<jp> Z2() {
        return new a();
    }

    @Override // defpackage.es1, defpackage.xq0, defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.B0 = (String) arguments.getSerializable("COLLECTION_QUERY");
        }
    }

    @Override // defpackage.es1
    public final hq0 w3() {
        return new js1();
    }

    @Override // defpackage.t42
    public final View x2() {
        View viewInflate = this.h.getLayoutInflater().inflate(R.layout.item_library_search_actionbar, (ViewGroup) null, false);
        this.C0 = viewInflate;
        this.D0 = (EditText) viewInflate.findViewById(R.id.librarySearchEdittext);
        this.E0 = (ImageView) this.C0.findViewById(R.id.librarySearchBack);
        this.F0 = (ImageView) this.C0.findViewById(R.id.librarySearchImg);
        int i = 3;
        this.E0.setOnClickListener(new yy(this, i));
        if (!ma0.m(this.B0)) {
            this.D0.setText(this.B0);
            this.D0.setSelection(this.B0.length());
        }
        this.D0.post(new ud2(this, i));
        this.D0.addTextChangedListener(new b());
        N2(qk3.b());
        return this.C0;
    }

    @Override // defpackage.es1
    public final void x3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.B0 = (String) arguments.getSerializable("COLLECTION_QUERY");
        }
    }

    @Override // defpackage.es1, defpackage.t42
    public final CharSequence z2() {
        return "";
    }
}
