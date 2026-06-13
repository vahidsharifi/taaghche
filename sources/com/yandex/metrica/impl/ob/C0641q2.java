package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.yandex.metrica.Revenue;
import com.yandex.metrica.impl.ob.C0305cg;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0641q2 {

    @NonNull
    private final Revenue a;
    private final Sn<String> b;
    private final Sn<String> c;
    private final Sn<String> d;

    @NonNull
    private final Lm e;

    public C0641q2(@NonNull Revenue revenue, @NonNull Lm lm) {
        this.e = lm;
        this.a = revenue;
        this.b = new Pn(30720, "revenue payload", lm);
        this.c = new Rn(new Pn(184320, "receipt data", lm), "<truncated data was not sent, see METRIKALIB-4568>");
        this.d = new Rn(new Qn(1000, "receipt signature", lm), "<truncated data was not sent, see METRIKALIB-4568>");
    }

    @NonNull
    public Pair<byte[], Integer> a() {
        C0305cg c0305cg = new C0305cg();
        c0305cg.d = this.a.currency.getCurrencyCode().getBytes();
        if (U2.a(this.a.price)) {
            c0305cg.c = this.a.price.doubleValue();
        }
        if (U2.a(this.a.priceMicros)) {
            c0305cg.h = this.a.priceMicros.longValue();
        }
        c0305cg.e = O2.d(new Qn(200, "revenue productID", this.e).a(this.a.productID));
        Integer num = this.a.quantity;
        if (num == null) {
            num = 1;
        }
        c0305cg.b = num.intValue();
        c0305cg.f = O2.d(this.b.a(this.a.payload));
        if (U2.a(this.a.receipt)) {
            C0305cg.a aVar = new C0305cg.a();
            String strA = this.c.a(this.a.receipt.data);
            length = C0439i.a(this.a.receipt.data, strA) ? this.a.receipt.data.length() + 0 : 0;
            String strA2 = this.d.a(this.a.receipt.signature);
            aVar.b = O2.d(strA);
            aVar.c = O2.d(strA2);
            c0305cg.g = aVar;
        }
        return new Pair<>(AbstractC0339e.a(c0305cg), Integer.valueOf(length));
    }
}
