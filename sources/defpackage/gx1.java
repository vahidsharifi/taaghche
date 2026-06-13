package defpackage;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class gx1 implements Callable<qx1<cx1>> {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public gx1(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final qx1<cx1> call() {
        Context context = this.a;
        String str = this.b;
        String str2 = this.c;
        try {
            return str.endsWith(".zip") ? ex1.d(new ZipInputStream(context.getAssets().open(str)), str2) : ex1.b(context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new qx1<>((Throwable) e);
        }
    }
}
