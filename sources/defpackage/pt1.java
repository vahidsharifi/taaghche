package defpackage;

import androidx.core.text.util.LinkifyCompat;
import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pt1 implements Comparator {
    public static final /* synthetic */ pt1 b = new pt1(0);
    public static final /* synthetic */ pt1 c = new pt1(1);
    public final /* synthetic */ int a;

    public /* synthetic */ pt1(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return LinkifyCompat.lambda$static$0((LinkifyCompat.b) obj, (LinkifyCompat.b) obj2);
            default:
                return LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
        }
    }
}
