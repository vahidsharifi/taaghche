package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.realm.l;
import ir.taaghche.repository.model.api.IApiRepository;
import java.io.File;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class om {
    public static int f;
    public static int g;
    public SparseArray<Uri> a;
    public SparseArray<b> b;
    public Application c;
    public IApiRepository d;
    public dg1 e;

    public class a implements Callback<fo> {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            om.this.b.remove(this.a);
        }

        @Override // retrofit.Callback
        public final void success(fo foVar, Response response) {
            try {
                om.this.a(foVar.book, false);
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
            }
        }
    }

    public class b extends pc0<Bitmap> {
        public int d;
        public int e = 0;
        public int f = 800;
        public String g;
        public String h;

        public b(int i, String str) {
            this.d = i;
            this.g = str;
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            new Thread(new pm(this, (Bitmap) obj)).start();
            om.this.b.remove(this.d);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof b) && this.d == ((b) obj).d;
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void g(@Nullable Drawable drawable) {
            om.this.b.remove(this.d);
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public om(Application application, IApiRepository iApiRepository, dg1 dg1Var) {
        this.d = iApiRepository;
        this.e = dg1Var;
        this.c = application;
        this.a = new SparseArray<>();
        this.b = new SparseArray<>();
        new Thread(new py1(this, 9)).start();
    }

    public final void a(jp jpVar, boolean z) {
        int i;
        if (!z || this.b.get(jpVar.getId()) == null) {
            jpVar.getId();
            int id = jpVar.getId();
            SparseArray<Uri> sparseArray = this.a;
            Uri uri = sparseArray != null ? sparseArray.get(id) : null;
            l2.c(this.a.get(jpVar.getId()));
            if (uri == null) {
                b bVar = new b(jpVar.getId(), jpVar.getCoverUri());
                this.b.put(jpVar.getId(), bVar);
                int i2 = bVar.e;
                String strC = (i2 == -1 || (i = bVar.f) == -1) ? bVar.g : wv2.c(bVar.g, i2, i);
                bVar.h = strC;
                if (strC == null || strC.trim().equals("")) {
                    this.b.remove(bVar.d);
                    return;
                }
                ew2<Bitmap> ew2VarB = qk2.f(this.c).b();
                ew2VarB.K = bVar.h;
                ew2VarB.M = true;
                ew2VarB.z(bVar);
            }
        }
    }

    public final Uri b(boolean z, int i, String str) {
        SparseArray<Uri> sparseArray = this.a;
        Uri uri = sparseArray != null ? sparseArray.get(i) : null;
        if (uri != null) {
            if (new File(uri.getPath()).exists()) {
                return uri;
            }
            he0 he0Var = (he0) this.e;
            synchronized (he0Var) {
                l lVarB = he0Var.a.b();
                try {
                    try {
                        lVarB.beginTransaction();
                        vr2 vr2VarM0 = lVarB.m0(jp.class);
                        vr2VarM0.h("id", Integer.valueOf(i));
                        jp jpVar = (jp) vr2VarM0.p();
                        if (jpVar != null) {
                            jpVar.deleteFrontCover();
                            c(i);
                        }
                        lVarB.g();
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                        e.printStackTrace();
                        lVarB.a();
                    }
                } finally {
                    lVarB.close();
                }
            }
        }
        if (!ma0.m(str)) {
            int i2 = f;
            return Uri.parse(wv2.c(str, i2, z ? i2 : g));
        }
        b bVar = this.b.get(i);
        if (bVar != null) {
            return Uri.parse(bVar.h);
        }
        this.d.f(null, i, new a(i));
        return null;
    }

    public final void c(int i) {
        this.a.remove(i);
    }

    public om() {
    }
}
