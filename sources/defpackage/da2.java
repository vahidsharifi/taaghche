package defpackage;

import java.io.Serializable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class da2 {
    public static final da2 a;
    public static final /* synthetic */ da2[] b;

    public static final class a implements Serializable {
        public final String toString() {
            return "NotificationLite.Disposable[null]";
        }
    }

    public static final class b implements Serializable {
        public final Throwable a;

        public b(Throwable th) {
            this.a = th;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            Throwable th = this.a;
            Throwable th2 = ((b) obj).a;
            return th == th2 || (th != null && th.equals(th2));
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            StringBuilder sbA = p12.a("NotificationLite.Error[");
            sbA.append(this.a);
            sbA.append("]");
            return sbA.toString();
        }
    }

    public static final class c implements Serializable {
        public final yg3 a;

        public c(yg3 yg3Var) {
            this.a = yg3Var;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("NotificationLite.Subscription[");
            sbA.append(this.a);
            sbA.append("]");
            return sbA.toString();
        }
    }

    static {
        da2 da2Var = new da2();
        a = da2Var;
        b = new da2[]{da2Var};
    }

    public static da2 valueOf(String str) {
        return (da2) Enum.valueOf(da2.class, str);
    }

    public static da2[] values() {
        return (da2[]) b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
