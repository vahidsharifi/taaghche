package defpackage;

import android.os.Build;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.HttpException;
import defpackage.bu;
import defpackage.ed0;
import defpackage.yv2;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class rb2 implements ed0<InputStream>, iu {
    public final bu.a a;
    public final t61 b;
    public l90 c;
    public qx2 d;
    public volatile bu e;
    public ed0.a<? super InputStream> f;

    public rb2(bu.a aVar, t61 t61Var) {
        this.a = aVar;
        this.b = t61Var;
    }

    @Override // defpackage.ed0
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // defpackage.ed0
    public final void b() {
        try {
            l90 l90Var = this.c;
            if (l90Var != null) {
                l90Var.close();
            }
        } catch (IOException unused) {
        }
        qx2 qx2Var = this.d;
        if (qx2Var != null) {
            qx2Var.close();
        }
        this.f = null;
    }

    @Override // defpackage.ed0
    public final void c(vk2 vk2Var, ed0.a<? super InputStream> aVar) {
        yv2.a aVar2 = new yv2.a();
        String strD = this.b.d();
        if (strD == null) {
            throw new NullPointerException("url == null");
        }
        if (strD.regionMatches(true, 0, "ws:", 0, 3)) {
            StringBuilder sbA = p12.a("http:");
            sbA.append(strD.substring(3));
            strD = sbA.toString();
        } else if (strD.regionMatches(true, 0, "wss:", 0, 4)) {
            StringBuilder sbA2 = p12.a("https:");
            sbA2.append(strD.substring(4));
            strD = sbA2.toString();
        }
        aVar2.g(tf1.j(strD));
        for (Map.Entry<String, String> entry : this.b.b.a().entrySet()) {
            aVar2.a(entry.getKey(), entry.getValue());
        }
        yv2 yv2VarB = aVar2.b();
        this.f = aVar;
        this.e = this.a.b(yv2VarB);
        if (Build.VERSION.SDK_INT != 26) {
            ((uq2) this.e).b(this);
            return;
        }
        try {
            onResponse(this.e, ((uq2) this.e).c());
        } catch (IOException e) {
            onFailure(this.e, e);
        } catch (ClassCastException e2) {
            onFailure(this.e, new IOException("Workaround for framework bug on O", e2));
        }
    }

    @Override // defpackage.ed0
    public final void cancel() {
        bu buVar = this.e;
        if (buVar != null) {
            ((uq2) buVar).cancel();
        }
    }

    @Override // defpackage.ed0
    @NonNull
    public final gd0 e() {
        return gd0.REMOTE;
    }

    @Override // defpackage.iu
    public final void onFailure(@NonNull bu buVar, @NonNull IOException iOException) {
        this.f.d(iOException);
    }

    @Override // defpackage.iu
    public final void onResponse(@NonNull bu buVar, @NonNull nx2 nx2Var) {
        this.d = nx2Var.g;
        if (!nx2Var.g()) {
            this.f.d(new HttpException(nx2Var.d, nx2Var.c));
            return;
        }
        qx2 qx2Var = this.d;
        jk2.f(qx2Var);
        l90 l90Var = new l90(this.d.g().Y(), qx2Var.a());
        this.c = l90Var;
        this.f.f(l90Var);
    }
}
