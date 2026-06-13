package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0589o0 implements Ek {
    public final /* synthetic */ C0639q0 a;

    public C0589o0(C0639q0 c0639q0) {
        this.a = c0639q0;
    }

    @Override // com.yandex.metrica.impl.ob.Ek
    public void a(Dk dk) {
        Yj yjB = dk.b();
        if (yjB != null) {
            this.a.f.put("cellular_connection_type", yjB.m());
        }
        this.a.f.put("call_state", Integer.valueOf(dk.a()));
    }
}
