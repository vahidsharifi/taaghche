package androidx.fragment.app;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentManagerKt {
    public static final void commit(FragmentManager fragmentManager, boolean z, y31<? super FragmentTransaction, jq3> y31Var) {
        kb.f(fragmentManager, "<this>");
        kb.f(y31Var, TtmlNode.TAG_BODY);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        kb.e(fragmentTransactionBeginTransaction, "beginTransaction()");
        y31Var.invoke(fragmentTransactionBeginTransaction);
        if (z) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static /* synthetic */ void commit$default(FragmentManager fragmentManager, boolean z, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        kb.f(fragmentManager, "<this>");
        kb.f(y31Var, TtmlNode.TAG_BODY);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        kb.e(fragmentTransactionBeginTransaction, "beginTransaction()");
        y31Var.invoke(fragmentTransactionBeginTransaction);
        if (z) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static final void commitNow(FragmentManager fragmentManager, boolean z, y31<? super FragmentTransaction, jq3> y31Var) {
        kb.f(fragmentManager, "<this>");
        kb.f(y31Var, TtmlNode.TAG_BODY);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        kb.e(fragmentTransactionBeginTransaction, "beginTransaction()");
        y31Var.invoke(fragmentTransactionBeginTransaction);
        if (z) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    public static /* synthetic */ void commitNow$default(FragmentManager fragmentManager, boolean z, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        kb.f(fragmentManager, "<this>");
        kb.f(y31Var, TtmlNode.TAG_BODY);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        kb.e(fragmentTransactionBeginTransaction, "beginTransaction()");
        y31Var.invoke(fragmentTransactionBeginTransaction);
        if (z) {
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    public static final void transaction(FragmentManager fragmentManager, boolean z, boolean z2, y31<? super FragmentTransaction, jq3> y31Var) {
        kb.f(fragmentManager, "<this>");
        kb.f(y31Var, TtmlNode.TAG_BODY);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        kb.e(fragmentTransactionBeginTransaction, "beginTransaction()");
        y31Var.invoke(fragmentTransactionBeginTransaction);
        if (z) {
            if (z2) {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransactionBeginTransaction.commitNow();
                return;
            }
        }
        if (z2) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    public static /* synthetic */ void transaction$default(FragmentManager fragmentManager, boolean z, boolean z2, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        kb.f(fragmentManager, "<this>");
        kb.f(y31Var, TtmlNode.TAG_BODY);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        kb.e(fragmentTransactionBeginTransaction, "beginTransaction()");
        y31Var.invoke(fragmentTransactionBeginTransaction);
        if (z) {
            if (z2) {
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransactionBeginTransaction.commitNow();
                return;
            }
        }
        if (z2) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
