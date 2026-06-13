package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0605og;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface Pa<T> {

    public static class b {
        private final HashMap<Class<?>, Pa<?>> a;
        private final Pa<Ui> b;
        private final Pa<C0605og.e> c;
        private final Pa<List<C0528le>> d;
        private final Pa<C0329de> e;
        private final Pa<Hh> f;

        @Deprecated
        private final Pa<Oe> g;

        @Deprecated
        private final Pa<C0715t2> h;
        private final Pa<Ee> i;
        private final Pa<C0666r3> j;
        private final Pa<P3> k;

        public class a extends Qa<P3> {
            public a(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("clids_info", interfaceC0876z8, new Oa(new C0413gn(context)).c(), new C0400ga());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pa$b$b, reason: collision with other inner class name */
        public class C0118b extends Qa<Ui> {
            public C0118b(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("startup_state", interfaceC0876z8, new Oa(new C0413gn(context)).i(), new Ha());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class c extends Qa<C0605og.e> {
            public c(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("provided_request_state", interfaceC0876z8, new Oa(new C0413gn(context)).g(), new Ba());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class d extends Qa<List<C0528le>> {
            public d(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("permission_list", interfaceC0876z8, new Oa(new C0413gn(context)).d(), new C0878za());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class e extends Qa<C0329de> {
            public e(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("app_permissions_state", interfaceC0876z8, new Oa(new C0413gn(context)).a(), new C0247aa());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class f extends Qa<Hh> {
            public f(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("sdk_fingerprinting", interfaceC0876z8, new Oa(new C0413gn(context)).h(), new Fa());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class g extends Qa<Oe> {
            public g(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("preload_info", interfaceC0876z8, new Oa(new C0413gn(context)).f(), new Pe());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class h extends Qa<C0715t2> {
            public h(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("satellite_clids_info", interfaceC0876z8, new V9(), new Da());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class i extends Qa<Ee> {
            public i(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("preload_info_data", interfaceC0876z8, new Oa(new C0413gn(context)).e(), new Ge());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).n();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).o();
            }
        }

        public class j extends Qa<C0666r3> {
            public j(b bVar) {
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public T9 a(@NonNull Context context, @NonNull InterfaceC0876z8 interfaceC0876z8) {
                return new T9("auto_inapp_collecting_info_data", interfaceC0876z8, new Oa(new C0413gn(context)).b(), new C0691s3());
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 c(@NonNull Context context) {
                return Ta.a(context).a();
            }

            @Override // com.yandex.metrica.impl.ob.Qa
            @NonNull
            public InterfaceC0876z8 d(@NonNull Context context) {
                return Ta.a(context).b();
            }
        }

        public static final class k {
            public static final b a = new b();
        }

        public static <T> Pa<T> a(Class<T> cls) {
            return (Pa) k.a.a.get(cls);
        }

        public static <T> Pa<Collection<T>> b(Class<T> cls) {
            return (Pa) k.a.a.get(cls);
        }

        private b() {
            HashMap<Class<?>, Pa<?>> map = new HashMap<>();
            this.a = map;
            C0118b c0118b = new C0118b(this);
            this.b = c0118b;
            c cVar = new c(this);
            this.c = cVar;
            d dVar = new d(this);
            this.d = dVar;
            e eVar = new e(this);
            this.e = eVar;
            f fVar = new f(this);
            this.f = fVar;
            g gVar = new g(this);
            this.g = gVar;
            h hVar = new h(this);
            this.h = hVar;
            i iVar = new i(this);
            this.i = iVar;
            j jVar = new j(this);
            this.j = jVar;
            a aVar = new a(this);
            this.k = aVar;
            map.put(Ui.class, c0118b);
            map.put(C0605og.e.class, cVar);
            map.put(C0528le.class, dVar);
            map.put(C0329de.class, eVar);
            map.put(Hh.class, fVar);
            map.put(Oe.class, gVar);
            map.put(C0715t2.class, hVar);
            map.put(Ee.class, iVar);
            map.put(C0666r3.class, jVar);
            map.put(P3.class, aVar);
        }
    }

    T9 a(@NonNull Context context);

    T9 b(@NonNull Context context);
}
