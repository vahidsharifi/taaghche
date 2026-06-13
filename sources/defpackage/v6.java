package defpackage;

import android.animation.Animator;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.PercentageRating;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.webengage.sdk.android.WebEngage;
import defpackage.q6;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v6 implements q6.e, Bundleable.Creator, OnCompleteListener {
    public static final /* synthetic */ v6 a = new v6();
    public static final /* synthetic */ v6 b = new v6();
    public static final /* synthetic */ v6 c = new v6();

    public static String a(int i, String str, int i2, String str2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        return sb.toString();
    }

    public static /* synthetic */ int b(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("NORMAL")) {
            return 1;
        }
        if (str.equals("ITALIC")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant ir.taaghche.partial_reader.style.Style.FontStyle.".concat(str));
    }

    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return PercentageRating.fromBundle(bundle);
    }

    @Override // q6.e
    public Animator getAnimator() {
        return q6.c();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        try {
            WebEngage.get().setRegistrationID((String) task.getResult());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
