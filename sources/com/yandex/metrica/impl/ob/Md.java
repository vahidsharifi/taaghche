package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Xf;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class Md {
    @NonNull
    public Xf.b a(@NonNull C0701sd c0701sd) {
        Xf.b bVar = new Xf.b();
        Location locationC = c0701sd.c();
        bVar.b = c0701sd.b() == null ? bVar.b : c0701sd.b().longValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bVar.d = timeUnit.toSeconds(locationC.getTime());
        bVar.l = C0317d2.a(c0701sd.a);
        bVar.c = timeUnit.toSeconds(c0701sd.e());
        bVar.m = timeUnit.toSeconds(c0701sd.d());
        bVar.e = locationC.getLatitude();
        bVar.f = locationC.getLongitude();
        bVar.g = Math.round(locationC.getAccuracy());
        bVar.h = Math.round(locationC.getBearing());
        bVar.i = Math.round(locationC.getSpeed());
        bVar.j = (int) Math.round(locationC.getAltitude());
        String provider = locationC.getProvider();
        int i = 0;
        if ("gps".equals(provider)) {
            i = 1;
        } else if ("network".equals(provider)) {
            i = 2;
        } else if ("fused".equals(provider)) {
            i = 3;
        }
        bVar.k = i;
        bVar.n = C0317d2.a(c0701sd.a());
        return bVar;
    }
}
