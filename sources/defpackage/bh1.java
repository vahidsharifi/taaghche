package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.c;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface bh1 {

    public static final class a implements bh1 {
        public final c a;
        public final kd b;
        public final List<ImageHeaderParser> c;

        public a(InputStream inputStream, List<ImageHeaderParser> list, kd kdVar) {
            jk2.f(kdVar);
            this.b = kdVar;
            jk2.f(list);
            this.c = list;
            this.a = new c(inputStream, kdVar);
        }

        @Override // defpackage.bh1
        public final int a() {
            return com.bumptech.glide.load.c.a(this.c, this.a.a(), this.b);
        }

        @Override // defpackage.bh1
        @Nullable
        public final Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.a.a(), null, options);
        }

        @Override // defpackage.bh1
        public final void c() {
            RecyclableBufferedInputStream recyclableBufferedInputStream = this.a.a;
            synchronized (recyclableBufferedInputStream) {
                recyclableBufferedInputStream.c = recyclableBufferedInputStream.a.length;
            }
        }

        @Override // defpackage.bh1
        public final ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.c.c(this.c, this.a.a(), this.b);
        }
    }

    @RequiresApi(21)
    public static final class b implements bh1 {
        public final kd a;
        public final List<ImageHeaderParser> b;
        public final ParcelFileDescriptorRewinder c;

        public b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, kd kdVar) {
            jk2.f(kdVar);
            this.a = kdVar;
            jk2.f(list);
            this.b = list;
            this.c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // defpackage.bh1
        public final int a() {
            return com.bumptech.glide.load.c.b(this.b, new com.bumptech.glide.load.b(this.c, this.a));
        }

        @Override // defpackage.bh1
        @Nullable
        public final Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.c.a().getFileDescriptor(), null, options);
        }

        @Override // defpackage.bh1
        public final void c() {
        }

        @Override // defpackage.bh1
        public final ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.c.d(this.b, new com.bumptech.glide.load.a(this.c, this.a));
        }
    }

    int a();

    @Nullable
    Bitmap b(BitmapFactory.Options options);

    void c();

    ImageHeaderParser.ImageType d();
}
