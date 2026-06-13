package defpackage;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public enum tc3 {
    /* JADX INFO: Fake field, exist only in values array */
    None(0),
    /* JADX INFO: Fake field, exist only in values array */
    Enabled(1),
    /* JADX INFO: Fake field, exist only in values array */
    RequireConfirm(2);

    public static final EnumSet<tc3> b = EnumSet.allOf(tc3.class);
    public final long a;

    tc3(long j) {
        this.a = j;
    }
}
