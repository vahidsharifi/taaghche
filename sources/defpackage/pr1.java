package defpackage;

import com.google.firebase.perf.FirebasePerformance;

/* JADX INFO: loaded from: classes3.dex */
public interface pr1 {
    @td2("mybook/v3/library/shelves/{id}")
    xa2<ox2<p51>> a(@lf2("id") int i, @hm kr3 kr3Var);

    @d51("mybook/v3/library/shelves/get-book-shelves/{id}")
    xa2<ox2<a61>> b(@lf2("id") int i);

    @sd2("mybook/v3/library/libdiff")
    xa2<ox2<vr1>> c(@hm nq1 nq1Var);

    @f81(hasBody = true, method = FirebasePerformance.HttpMethod.DELETE, path = "mybook/v3/library/shelves/remove-book-shelf")
    xa2<ox2<p51>> d(@hm iv2 iv2Var);

    @tc0("mybook/v3/library/shelves/{id}")
    xa2<ox2<p51>> e(@lf2("id") int i);

    @sd2("mybook/v3/library/shelves")
    xa2<ox2<ob0>> f(@hm nb0 nb0Var);

    @td2("mybook/v3/library/shelves/update-book-shelves")
    xa2<ox2<p51>> g(@hm er3 er3Var);
}
