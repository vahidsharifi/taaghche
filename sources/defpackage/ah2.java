package defpackage;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.AnimRes;
import androidx.annotation.AnimatorRes;
import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import ir.mservices.mybook.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ah2 extends Fragment implements gg1 {
    public Map<Integer, View> a = new LinkedHashMap();

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        u2();
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"MissingSuperCall"})
    public final void onSaveInstanceState(Bundle bundle) {
        kb.f(bundle, "outState");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    public void u2() {
        this.a.clear();
    }

    public final void v2(FragmentManager fragmentManager, ah2 ah2Var, String str) {
        kb.f(str, w61.COL_TAG);
        if (fragmentManager.findFragmentById(R.id.fcSlideUpContainer) == null) {
            fragmentManager.beginTransaction().add(R.id.fcSlideUpContainer, ah2Var, str).commitAllowingStateLoss();
        } else {
            fragmentManager.beginTransaction().replace(R.id.fcSlideUpContainer, ah2Var, str).commitAllowingStateLoss();
        }
    }

    public final void w2(Fragment fragment, @IdRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, boolean z) {
        Fragment fragmentFindFragmentByTag = getParentFragmentManager().findFragmentByTag("PlayerControlFragment");
        if (z && getParentFragmentManager().getBackStackEntryCount() > 0) {
            getParentFragmentManager().popBackStack();
        }
        if (fragmentFindFragmentByTag == null) {
            getParentFragmentManager().beginTransaction().setCustomAnimations(i2, i3).addToBackStack("PlayerControlFragment").replace(i, fragment, "PlayerControlFragment").commitAllowingStateLoss();
        } else {
            getParentFragmentManager().beginTransaction().setCustomAnimations(i2, i3).replace(i, fragment, "PlayerControlFragment").addToBackStack("PlayerControlFragment").commitAllowingStateLoss();
        }
    }
}
