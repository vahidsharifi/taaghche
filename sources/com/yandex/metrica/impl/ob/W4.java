package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Yf;
import com.yandex.metrica.impl.ob.Z4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class W4 {
    public static final Map<Integer, Integer> h = Collections.unmodifiableMap(new a());

    @NonNull
    private final C0489k0 a;

    @NonNull
    private final X4 b;

    @NonNull
    private final Z4 c;

    @NonNull
    private final Pn d;

    @NonNull
    private final Pn e;

    @NonNull
    private final Rm f;

    @NonNull
    private final C0444i4 g;

    public class a extends HashMap<Integer, Integer> {
        public a() {
            put(Integer.valueOf(EnumC0490k1.EVENT_TYPE_DIAGNOSTIC.b()), 22);
            put(Integer.valueOf(EnumC0490k1.EVENT_TYPE_DIAGNOSTIC_STATBOX.b()), 23);
            put(Integer.valueOf(EnumC0490k1.EVENT_TYPE_DIAGNOSTIC_DISABLE_STAT_SENDING.b()), 24);
            put(Integer.valueOf(EnumC0490k1.EVENT_TYPE_APPMETRICA_DIAGNOSTICS.b()), 24);
        }
    }

    public static class b {
    }

    public W4(@NonNull C0489k0 c0489k0, @NonNull X4 x4, @NonNull Z4 z4, @NonNull C0444i4 c0444i4, @NonNull Pn pn, @NonNull Pn pn2, @NonNull Rm rm) {
        this.a = c0489k0;
        this.b = x4;
        this.c = z4;
        this.g = c0444i4;
        this.e = pn;
        this.d = pn2;
        this.f = rm;
    }

    public byte[] a() {
        Yf yf = new Yf();
        Yf.d dVar = new Yf.d();
        yf.b = new Yf.d[]{dVar};
        Z4.a aVarA = this.c.a();
        dVar.b = aVarA.a;
        Yf.d.b bVar = new Yf.d.b();
        dVar.c = bVar;
        bVar.d = 2;
        bVar.b = new Yf.f();
        Yf.f fVar = dVar.c.b;
        long j = aVarA.b;
        fVar.b = j;
        fVar.c = C0439i.a(j);
        dVar.c.c = this.b.l();
        Yf.d.a aVar = new Yf.d.a();
        dVar.d = new Yf.d.a[]{aVar};
        aVar.b = aVarA.c;
        aVar.q = this.g.a(this.a.n());
        aVar.c = this.f.b() - aVarA.b;
        aVar.d = h.get(Integer.valueOf(this.a.n())).intValue();
        if (!TextUtils.isEmpty(this.a.g())) {
            aVar.e = this.e.a(this.a.g());
        }
        if (!TextUtils.isEmpty(this.a.p())) {
            String strP = this.a.p();
            String strA = this.d.a(strP);
            if (!TextUtils.isEmpty(strA)) {
                aVar.f = strA.getBytes();
            }
            int length = strP.getBytes().length;
            byte[] bArr = aVar.f;
            aVar.k = length - (bArr != null ? bArr.length : 0);
        }
        return AbstractC0339e.a(yf);
    }
}
