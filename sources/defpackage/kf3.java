package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import defpackage.bh1;
import defpackage.jn0;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class kf3 implements bx2<InputStream, Bitmap> {
    public final jn0 a;
    public final kd b;

    public static class a implements jn0.b {
        public final RecyclableBufferedInputStream a;
        public final iu0 b;

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, iu0 iu0Var) {
            this.a = recyclableBufferedInputStream;
            this.b = iu0Var;
        }

        @Override // jn0.b
        public final void a() {
            RecyclableBufferedInputStream recyclableBufferedInputStream = this.a;
            synchronized (recyclableBufferedInputStream) {
                recyclableBufferedInputStream.c = recyclableBufferedInputStream.a.length;
            }
        }

        @Override // jn0.b
        public final void b(yl ylVar, Bitmap bitmap) throws IOException {
            IOException iOException = this.b.b;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                ylVar.a(bitmap);
                throw iOException;
            }
        }
    }

    public kf3(jn0 jn0Var, kd kdVar) {
        this.a = jn0Var;
        this.b = kdVar;
    }

    @Override // defpackage.bx2
    public final boolean a(@NonNull InputStream inputStream, @NonNull sc2 sc2Var) {
        this.a.getClass();
        return true;
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.ArrayDeque, java.util.Queue<iu0>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayDeque, java.util.Queue<iu0>] */
    @Override // defpackage.bx2
    public final xw2<Bitmap> b(@NonNull InputStream inputStream, int i, int i2, @NonNull sc2 sc2Var) {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z;
        iu0 iu0Var;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream2;
            z = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream2, this.b);
            z = true;
        }
        ?? r1 = iu0.c;
        synchronized (r1) {
            iu0Var = (iu0) r1.poll();
        }
        if (iu0Var == null) {
            iu0Var = new iu0();
        }
        iu0Var.a = recyclableBufferedInputStream;
        c02 c02Var = new c02(iu0Var);
        a aVar = new a(recyclableBufferedInputStream, iu0Var);
        try {
            jn0 jn0Var = this.a;
            xw2<Bitmap> xw2VarA = jn0Var.a(new bh1.a(c02Var, jn0Var.d, jn0Var.c), i, i2, sc2Var, aVar);
            iu0Var.b = null;
            iu0Var.a = null;
            synchronized (r1) {
                r1.offer(iu0Var);
            }
            if (z) {
                recyclableBufferedInputStream.release();
            }
            return xw2VarA;
        } catch (Throwable th) {
            iu0Var.b = null;
            iu0Var.a = null;
            ?? r14 = iu0.c;
            synchronized (r14) {
                r14.offer(iu0Var);
                if (z) {
                    recyclableBufferedInputStream.release();
                }
                throw th;
            }
        }
    }
}
