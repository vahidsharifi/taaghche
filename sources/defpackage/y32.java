package defpackage;

import com.facebook.c;
import defpackage.mx0;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class y32 implements mx0.a {

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            b50.a = true;
            HashSet<uv1> hashSet = c.a;
            at3.d();
            b50.b = tx0.b("FBSDKFeatureAddressDetectionSample", c.c, false);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<java.lang.String, o32>] */
    @Override // mx0.a
    public final void a(boolean z) {
        if (z) {
            ((o32) z32.a.get("DATA_DETECTION_ADDRESS")).a(new a());
        }
    }
}
