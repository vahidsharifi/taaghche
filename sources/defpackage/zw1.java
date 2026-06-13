package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zw1 {
    public static final a a;
    public static final b b;
    public static final /* synthetic */ zw1[] c;

    public enum a extends zw1 {
        public a() {
            super("DEFAULT", 0, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [zw1$b] */
    static {
        a aVar = new a();
        a = aVar;
        ?? r1 = new zw1() { // from class: zw1.b
        };
        b = r1;
        c = new zw1[]{aVar, r1};
    }

    public zw1(String str, int i, a aVar) {
    }

    public static zw1 valueOf(String str) {
        return (zw1) Enum.valueOf(zw1.class, str);
    }

    public static zw1[] values() {
        return (zw1[]) c.clone();
    }
}
