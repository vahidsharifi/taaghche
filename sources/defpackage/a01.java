package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a01 {
    public static final y31<Object, Object> a = b.a;
    public static final m41<Object, Object, Boolean> b = a.a;

    public static final class a extends fp1 implements m41<Object, Object, Boolean> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Boolean mo4invoke(Object obj, Object obj2) {
            return Boolean.valueOf(kb.a(obj, obj2));
        }
    }

    public static final class b extends fp1 implements y31<Object, Object> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.y31
        public final Object invoke(Object obj) {
            return obj;
        }
    }
}
