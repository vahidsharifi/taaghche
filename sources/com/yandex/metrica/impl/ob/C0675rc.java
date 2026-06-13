package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0675rc implements InterfaceC0651qc {
    private final int a;
    private final int b;
    private int c = 0;

    public C0675rc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0651qc
    public int a() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0651qc
    public boolean b() {
        int i = this.c;
        this.c = i + 1;
        return i < this.a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0651qc
    public void c() {
        this.c = 0;
    }
}
