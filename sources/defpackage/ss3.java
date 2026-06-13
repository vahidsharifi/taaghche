package defpackage;

import android.os.Parcelable;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.Profile;
import defpackage.us3;

/* JADX INFO: loaded from: classes.dex */
public final class ss3 implements GraphRequest.c {
    public final /* synthetic */ us3.a a;
    public final /* synthetic */ String b;

    public ss3(us3.a aVar, String str) {
        this.a = aVar;
        this.b = str;
    }

    @Override // com.facebook.GraphRequest.c
    public final void a(o71 o71Var) {
        FacebookRequestError facebookRequestError = o71Var.c;
        if (facebookRequestError != null) {
            us3.a aVar = this.a;
            FacebookException facebookException = facebookRequestError.i;
            ((al2) aVar).getClass();
            Parcelable.Creator<Profile> creator = Profile.CREATOR;
            l2.c(facebookException);
            return;
        }
        fl2.a.put(this.b, o71Var.b);
        ((al2) this.a).a(o71Var.b);
    }
}
