package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0402gc implements InterfaceC0377fc {
    private final InterfaceC0377fc a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gc$a */
    public class a implements InterfaceC0286bn<C0352ec> {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0286bn
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0352ec a() {
            return C0402gc.this.a.a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gc$b */
    public class b implements InterfaceC0286bn<C0352ec> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ InterfaceC0651qc b;

        public b(Context context, InterfaceC0651qc interfaceC0651qc) {
            this.a = context;
            this.b = interfaceC0651qc;
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0286bn
        public C0352ec a() {
            return C0402gc.this.a.a(this.a, this.b);
        }
    }

    public C0402gc(@NonNull InterfaceC0377fc interfaceC0377fc) {
        this.a = interfaceC0377fc;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0377fc
    @NonNull
    public C0352ec a(@NonNull Context context) {
        return a(new a(context));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0377fc
    @NonNull
    public C0352ec a(@NonNull Context context, @NonNull InterfaceC0651qc interfaceC0651qc) {
        return a(new b(context, interfaceC0651qc));
    }

    @NonNull
    private C0352ec a(@NonNull InterfaceC0286bn<C0352ec> interfaceC0286bn) {
        C0352ec c0352ecA = interfaceC0286bn.a();
        C0327dc c0327dc = c0352ecA.a;
        return (c0327dc == null || !"00000000-0000-0000-0000-000000000000".equals(c0327dc.b)) ? c0352ecA : new C0352ec(null, EnumC0341e1.INVALID_ADV_ID, "AdvId is invalid: 00000000-0000-0000-0000-000000000000");
    }
}
