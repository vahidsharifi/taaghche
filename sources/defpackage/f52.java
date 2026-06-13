package defpackage;

import androidx.exifinterface.media.ExifInterface;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@DoNotMock("Use ImmutableMultimap, HashMultimap, or another implementation")
public interface f52<K, V> {
    Collection<Map.Entry<K, V>> a();

    Map<K, Collection<V>> b();

    Collection<V> get(K k);

    @CanIgnoreReturnValue
    boolean put(K k, V v);

    @CanIgnoreReturnValue
    boolean remove(@CompatibleWith("K") Object obj, @CompatibleWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED) Object obj2);
}
