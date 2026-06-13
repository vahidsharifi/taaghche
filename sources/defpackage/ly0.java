package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ly0 implements xw2<File> {
    public final File a;

    public ly0(File file) {
        jk2.f(file);
        this.a = file;
    }

    @Override // defpackage.xw2
    public final Class<File> c() {
        return this.a.getClass();
    }

    @Override // defpackage.xw2
    public final File get() {
        return this.a;
    }

    @Override // defpackage.xw2
    public final /* bridge */ /* synthetic */ int getSize() {
        return 1;
    }

    @Override // defpackage.xw2
    public final /* bridge */ /* synthetic */ void recycle() {
    }
}
