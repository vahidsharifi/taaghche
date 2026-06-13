package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C0787w;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class Vh implements C0787w.c {
    public final /* synthetic */ String a;
    public final /* synthetic */ File b;
    public final /* synthetic */ C0433hi c;
    public final /* synthetic */ Hi d;
    public final /* synthetic */ Xh e;

    public Vh(Xh xh, String str, File file, C0433hi c0433hi, Hi hi) {
        this.e = xh;
        this.a = str;
        this.b = file;
        this.c = c0433hi;
        this.d = hi;
    }

    @Override // com.yandex.metrica.impl.ob.C0787w.c
    public void a() {
        Td td = this.e.d;
        String str = this.a;
        Xh xh = this.e;
        File file = this.b;
        C0433hi c0433hi = this.c;
        Hi hi = this.d;
        xh.getClass();
        td.a(str, new Wh(xh, hi, file, c0433hi));
    }
}
