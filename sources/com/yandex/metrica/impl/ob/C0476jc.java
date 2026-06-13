package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0476jc {

    @NonNull
    private final C0352ec a;

    @NonNull
    private final C0352ec b;

    @NonNull
    private final C0352ec c;

    public C0476jc() {
        this(new C0352ec(), new C0352ec(), new C0352ec());
    }

    @NonNull
    public C0352ec a() {
        return this.a;
    }

    @NonNull
    public C0352ec b() {
        return this.b;
    }

    @NonNull
    public C0352ec c() {
        return this.c;
    }

    public String toString() {
        StringBuilder sbA = p12.a("AdvertisingIdsHolder{mGoogle=");
        sbA.append(this.a);
        sbA.append(", mHuawei=");
        sbA.append(this.b);
        sbA.append(", yandex=");
        sbA.append(this.c);
        sbA.append('}');
        return sbA.toString();
    }

    public C0476jc(@NonNull C0352ec c0352ec, @NonNull C0352ec c0352ec2, @NonNull C0352ec c0352ec3) {
        this.a = c0352ec;
        this.b = c0352ec2;
        this.c = c0352ec3;
    }
}
