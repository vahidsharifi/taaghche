package androidx.core.location;

import android.location.Location;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class LocationKt {
    public static final double component1(Location location) {
        kb.f(location, "<this>");
        return location.getLatitude();
    }

    public static final double component2(Location location) {
        kb.f(location, "<this>");
        return location.getLongitude();
    }
}
