package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.paging.PagingSource;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import defpackage.q6;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z6 implements q6.e, s80, Bundleable.Creator, LibraryVersionComponent.VersionExtractor, i41 {
    public static final /* synthetic */ z6 a = new z6();
    public static final /* synthetic */ z6 b = new z6();
    public static final /* synthetic */ z6 c = new z6();
    public static final /* synthetic */ z6 d = new z6();

    public static String a(String str, Object obj) {
        return str + obj;
    }

    public static void b(SharedPreferences sharedPreferences, String str, boolean z) {
        sharedPreferences.edit().putBoolean(str, z).apply();
    }

    public static /* synthetic */ String c(int i) {
        return i == 1 ? "BEGIN_ARRAY" : i == 2 ? "END_ARRAY" : i == 3 ? "BEGIN_OBJECT" : i == 4 ? "END_OBJECT" : i == 5 ? "NAME" : i == 6 ? "STRING" : i == 7 ? "NUMBER" : i == 8 ? "BOOLEAN" : i == 9 ? "NULL" : i == 10 ? "END_DOCUMENT" : "null";
    }

    @Override // defpackage.i41
    public Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        kb.f(th, "it");
        return new PagingSource.LoadResult.Error(th);
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        return FirebaseCommonRegistrar.lambda$getComponents$1((Context) obj);
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return MediaMetadata.fromBundle(bundle);
    }

    @Override // q6.e
    public Animator getAnimator() {
        return q6.b();
    }
}
