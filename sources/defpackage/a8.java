package defpackage;

import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.a;
import ir.mservices.mybook.R;
import java.util.ArrayDeque;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a8 implements ta2, rw2, uo3 {
    public static final di3 a = new di3("REMOVED_TASK");
    public static final di3 b = new di3("CLOSED_EMPTY");
    public static final int[] c = {R.attr.clearOnDoubleClick, R.attr.penColor, R.attr.penMaxWidth, R.attr.penMinWidth, R.attr.velocityFilterWeight};
    public static final a8 d = new a8();

    @Nullable
    public static List a(a aVar, cx1 cx1Var, ct3 ct3Var) {
        return ro1.a(aVar, cx1Var, 1.0f, ct3Var);
    }

    public static k7 b(a aVar, cx1 cx1Var) {
        return new k7(a(aVar, cx1Var, zp3.a));
    }

    public static l7 c(a aVar, cx1 cx1Var, boolean z) {
        return new l7(ro1.a(aVar, cx1Var, z ? ys3.c() : 1.0f, y53.c));
    }

    public static n7 d(a aVar, cx1 cx1Var) {
        return new n7(a(aVar, cx1Var, ky0.c));
    }

    public static q7 f(a aVar, cx1 cx1Var) {
        return new q7(ro1.a(aVar, cx1Var, ys3.c(), vs3.b));
    }

    @Override // defpackage.ta2
    public Object e() {
        return new ArrayDeque();
    }

    @Override // defpackage.uo3
    public void onSchedule(Exception exc) {
    }
}
