package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class gt3 extends r51 {
    public List<Integer> genreIds;
    public long lastFetchedNotificationId;
    public boolean setPoints;
    public String smsCode;
    public hb3 userData;

    public gt3(String str, hb3 hb3Var, String str2, long j) {
        super(str);
        this.smsCode = str2;
        this.userData = hb3Var;
        this.lastFetchedNotificationId = j;
    }

    public gt3(String str, hb3 hb3Var, String str2, long j, boolean z) {
        super(str);
        this.smsCode = str2;
        this.userData = hb3Var;
        this.lastFetchedNotificationId = j;
        this.setPoints = z;
    }

    public gt3(String str, hb3 hb3Var, String str2, long j, boolean z, List<Integer> list) {
        super(str);
        this.smsCode = str2;
        this.userData = hb3Var;
        this.lastFetchedNotificationId = j;
        this.genreIds = list;
        this.setPoints = z;
    }
}
