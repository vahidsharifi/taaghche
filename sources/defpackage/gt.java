package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class gt implements bx2<ByteBuffer, f61> {
    public static final a f = new a();
    public static final b g = new b();
    public final Context a;
    public final List<ImageHeaderParser> b;
    public final b c;
    public final a d;
    public final d61 e;

    @VisibleForTesting
    public static class a {
    }

    @VisibleForTesting
    public static class b {
        public final Queue<o61> a;

        public b() {
            char[] cArr = ns3.a;
            this.a = new ArrayDeque(0);
        }
    }

    public gt(Context context, List<ImageHeaderParser> list, yl ylVar, kd kdVar) {
        b bVar = g;
        a aVar = f;
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = aVar;
        this.e = new d61(ylVar, kdVar);
        this.c = bVar;
    }

    @Override // defpackage.bx2
    public final boolean a(@NonNull ByteBuffer byteBuffer, @NonNull sc2 sc2Var) {
        ImageHeaderParser.ImageType imageType;
        ByteBuffer byteBuffer2 = byteBuffer;
        if (((Boolean) sc2Var.c(p61.b)).booleanValue()) {
            return false;
        }
        List<ImageHeaderParser> list = this.b;
        if (byteBuffer2 == null) {
            imageType = ImageHeaderParser.ImageType.UNKNOWN;
        } else {
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    imageType = ImageHeaderParser.ImageType.UNKNOWN;
                    break;
                }
                ImageHeaderParser.ImageType imageTypeA = list.get(i).a(byteBuffer2);
                if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                    imageType = imageTypeA;
                    break;
                }
                i++;
            }
        }
        return imageType == ImageHeaderParser.ImageType.GIF;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayDeque, java.util.Queue<o61>] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.ArrayDeque, java.util.Queue<o61>] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayDeque, java.util.Queue<o61>] */
    @Override // defpackage.bx2
    public final xw2<f61> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull sc2 sc2Var) {
        o61 o61Var;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.c;
        synchronized (bVar) {
            o61 o61Var2 = (o61) bVar.a.poll();
            if (o61Var2 == null) {
                o61Var2 = new o61();
            }
            o61Var = o61Var2;
            o61Var.b = null;
            Arrays.fill(o61Var.a, (byte) 0);
            o61Var.c = new n61();
            o61Var.d = 0;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            o61Var.b = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            o61Var.b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            i61 i61VarC = c(byteBuffer2, i, i2, o61Var, sc2Var);
            b bVar2 = this.c;
            synchronized (bVar2) {
                o61Var.b = null;
                o61Var.c = null;
                bVar2.a.offer(o61Var);
            }
            return i61VarC;
        } catch (Throwable th) {
            b bVar3 = this.c;
            synchronized (bVar3) {
                o61Var.b = null;
                o61Var.c = null;
                bVar3.a.offer(o61Var);
                throw th;
            }
        }
    }

    @Nullable
    public final i61 c(ByteBuffer byteBuffer, int i, int i2, o61 o61Var, sc2 sc2Var) {
        long jB = mv1.b();
        try {
            n61 n61VarB = o61Var.b();
            if (n61VarB.c > 0 && n61VarB.b == 0) {
                Bitmap.Config config = sc2Var.c(p61.a) == ke0.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iMin = Math.min(n61VarB.g / i2, n61VarB.f / i);
                int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
                a aVar = this.d;
                d61 d61Var = this.e;
                aVar.getClass();
                me3 me3Var = new me3(d61Var, n61VarB, byteBuffer, iMax);
                me3Var.h(config);
                me3Var.k = (me3Var.k + 1) % me3Var.l.c;
                Bitmap bitmapA = me3Var.a();
                if (bitmapA == null) {
                    return null;
                }
                i61 i61Var = new i61(new f61(this.a, me3Var, nq3.b, i, i2, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    mv1.a(jB);
                }
                return i61Var;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                mv1.a(jB);
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                mv1.a(jB);
            }
        }
    }
}
