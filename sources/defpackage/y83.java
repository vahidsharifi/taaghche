package defpackage;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.c;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class y83 {
    public Long a;
    public Long b;
    public int c;
    public Long d;
    public id3 e;
    public UUID f;

    public y83(Long l, Long l2) {
        UUID uuidRandomUUID = UUID.randomUUID();
        this.a = l;
        this.b = l2;
        this.f = uuidRandomUUID;
    }

    public final void a() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(c.i).edit();
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", this.a.longValue());
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", this.b.longValue());
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.c);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f.toString());
        editorEdit.apply();
        id3 id3Var = this.e;
        if (id3Var != null) {
            id3Var.getClass();
            at3.d();
            SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(c.i).edit();
            editorEdit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", id3Var.a);
            editorEdit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", id3Var.b);
            editorEdit2.apply();
        }
    }
}
