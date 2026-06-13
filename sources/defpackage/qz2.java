package defpackage;

import io.realm.RealmFieldType;
import io.realm.internal.OsList;
import io.realm.internal.Table;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public interface qz2 {
    long E0(long j);

    float G0(long j);

    String H0(long j);

    boolean I();

    OsList J0(long j, RealmFieldType realmFieldType);

    void L0(long j, Date date);

    Date R(long j);

    RealmFieldType R0(long j);

    void S0(long j, double d);

    boolean V(long j);

    String X(long j);

    long a();

    void a0(long j);

    void b(long j, String str);

    void c(long j, float f);

    Table d();

    long getColumnCount();

    long getColumnIndex(String str);

    void h(long j, boolean z);

    boolean i(long j);

    long j(long j);

    void l(long j, long j2);

    boolean n0(long j);

    void o0(long j);

    byte[] p0(long j);

    void q0();

    double w0(long j);

    OsList x(long j);

    void y(long j, long j2);
}
