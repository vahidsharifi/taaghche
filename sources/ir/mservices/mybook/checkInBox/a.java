package ir.mservices.mybook.checkInBox;

import com.google.android.gms.maps.model.LatLng;
import defpackage.zc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static a a;
    public static List<InterfaceC0145a> b;

    /* JADX INFO: renamed from: ir.mservices.mybook.checkInBox.a$a, reason: collision with other inner class name */
    public interface InterfaceC0145a {
        void V(zc zcVar);

        void Y0(int i);

        void k2(LatLng latLng);

        void m2(LatLng latLng);

        void x(LatLng latLng, int i);
    }

    public a() {
        b = new ArrayList();
    }

    public static a a() {
        if (a == null) {
            a = new a();
        }
        return a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
    public final void b(LatLng latLng) {
        Iterator it = b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0145a) it.next()).m2(latLng);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
    public final void c(InterfaceC0145a interfaceC0145a) {
        if (b.contains(interfaceC0145a)) {
            return;
        }
        b.add(interfaceC0145a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
    public final void d(InterfaceC0145a interfaceC0145a) {
        b.remove(interfaceC0145a);
    }
}
