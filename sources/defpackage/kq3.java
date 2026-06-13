package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class kq3 implements bx2<Bitmap, Bitmap> {

    public static final class a implements xw2<Bitmap> {
        public final Bitmap a;

        public a(@NonNull Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // defpackage.xw2
        @NonNull
        public final Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // defpackage.xw2
        @NonNull
        public final Bitmap get() {
            return this.a;
        }

        @Override // defpackage.xw2
        public final int getSize() {
            return ns3.d(this.a);
        }

        @Override // defpackage.xw2
        public final void recycle() {
        }
    }

    @Override // defpackage.bx2
    public final /* bridge */ /* synthetic */ boolean a(@NonNull Bitmap bitmap, @NonNull sc2 sc2Var) {
        return true;
    }

    @Override // defpackage.bx2
    public final xw2<Bitmap> b(@NonNull Bitmap bitmap, int i, int i2, @NonNull sc2 sc2Var) {
        return new a(bitmap);
    }
}
