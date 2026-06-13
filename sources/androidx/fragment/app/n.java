package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import androidx.fragment.app.p;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStoreOwner;
import defpackage.b31;
import defpackage.h0;
import defpackage.l2;
import defpackage.p12;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final m a;
    public final o b;

    @NonNull
    public final Fragment c;
    public boolean d = false;
    public int e = -1;

    public class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.a.removeOnAttachStateChangeListener(this);
            ViewCompat.requestApplyInsets(this.a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public n(@NonNull m mVar, @NonNull o oVar, @NonNull Fragment fragment) {
        this.a = mVar;
        this.b = oVar;
        this.c = fragment;
    }

    public final void a() {
        View view;
        View view2;
        o oVar = this.b;
        Fragment fragment = this.c;
        oVar.getClass();
        ViewGroup viewGroup = fragment.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = oVar.a.indexOf(fragment);
            int i = iIndexOf - 1;
            while (true) {
                if (i < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= oVar.a.size()) {
                            break;
                        }
                        Fragment fragment2 = oVar.a.get(iIndexOf);
                        if (fragment2.mContainer == viewGroup && (view = fragment2.mView) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment3 = oVar.a.get(i);
                    if (fragment3.mContainer == viewGroup && (view2 = fragment3.mView) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i--;
                }
            }
        }
        Fragment fragment4 = this.c;
        fragment4.mContainer.addView(fragment4.mView, iIndexOfChild);
    }

    public final void b() {
        if (FragmentManager.isLoggingEnabled(3)) {
            l2.c(this.c);
        }
        Fragment fragment = this.c;
        Fragment fragment2 = fragment.mTarget;
        n nVarG = null;
        if (fragment2 != null) {
            n nVarG2 = this.b.g(fragment2.mWho);
            if (nVarG2 == null) {
                StringBuilder sbA = p12.a("Fragment ");
                sbA.append(this.c);
                sbA.append(" declared target fragment ");
                sbA.append(this.c.mTarget);
                sbA.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sbA.toString());
            }
            Fragment fragment3 = this.c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            nVarG = nVarG2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (nVarG = this.b.g(str)) == null) {
                StringBuilder sbA2 = p12.a("Fragment ");
                sbA2.append(this.c);
                sbA2.append(" declared target fragment ");
                throw new IllegalStateException(h0.a(sbA2, this.c.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (nVarG != null) {
            nVarG.j();
        }
        Fragment fragment4 = this.c;
        fragment4.mHost = fragment4.mFragmentManager.getHost();
        Fragment fragment5 = this.c;
        fragment5.mParentFragment = fragment5.mFragmentManager.getParent();
        this.a.g(this.c, false);
        this.c.performAttach();
        this.a.b(this.c, false);
    }

    public final int c() {
        Fragment fragment = this.c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.e;
        int i = b.a[fragment.mMaxState.ordinal()];
        if (i != 1) {
            iMin = i != 2 ? i != 3 ? i != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment2 = this.c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.e, 2);
                View view = this.c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.c;
        ViewGroup viewGroup = fragment3.mContainer;
        p.d.b bVar = null;
        p.d dVar = null;
        if (viewGroup != null) {
            p pVarF = p.f(viewGroup, fragment3.getParentFragmentManager());
            pVarF.getClass();
            p.d dVarD = pVarF.d(this.c);
            p.d.b bVar2 = dVarD != null ? dVarD.b : null;
            Fragment fragment4 = this.c;
            Iterator<p.d> it = pVarF.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p.d next = it.next();
                if (next.c.equals(fragment4) && !next.f) {
                    dVar = next;
                    break;
                }
            }
            bVar = (dVar == null || !(bVar2 == null || bVar2 == p.d.b.NONE)) ? bVar2 : dVar.b;
        }
        if (bVar == p.d.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVar == p.d.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment5 = this.c;
            if (fragment5.mRemoving) {
                iMin = fragment5.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment6 = this.c;
        if (fragment6.mDeferStart && fragment6.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.c);
        }
        return iMin;
    }

    public final void d() {
        if (FragmentManager.isLoggingEnabled(3)) {
            l2.c(this.c);
        }
        Fragment fragment = this.c;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.c.mState = 1;
            return;
        }
        this.a.h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.c;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        m mVar = this.a;
        Fragment fragment3 = this.c;
        mVar.c(fragment3, fragment3.mSavedFragmentState, false);
    }

    public final void e() {
        String resourceName;
        if (this.c.mFromLayout) {
            return;
        }
        if (FragmentManager.isLoggingEnabled(3)) {
            l2.c(this.c);
        }
        Fragment fragment = this.c;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        ViewGroup viewGroup = null;
        Fragment fragment2 = this.c;
        ViewGroup viewGroup2 = fragment2.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = fragment2.mContainerId;
            if (i != 0) {
                if (i == -1) {
                    StringBuilder sbA = p12.a("Cannot create fragment ");
                    sbA.append(this.c);
                    sbA.append(" for a container view with no id");
                    throw new IllegalArgumentException(sbA.toString());
                }
                viewGroup = (ViewGroup) fragment2.mFragmentManager.getContainer().onFindViewById(this.c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment3 = this.c;
                    if (!fragment3.mRestored) {
                        try {
                            resourceName = fragment3.getResources().getResourceName(this.c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = EnvironmentCompat.MEDIA_UNKNOWN;
                        }
                        StringBuilder sbA2 = p12.a("No view found for id 0x");
                        sbA2.append(Integer.toHexString(this.c.mContainerId));
                        sbA2.append(" (");
                        sbA2.append(resourceName);
                        sbA2.append(") for fragment ");
                        sbA2.append(this.c);
                        throw new IllegalArgumentException(sbA2.toString());
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.onWrongFragmentContainer(this.c, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.c;
        fragment4.mContainer = viewGroup;
        fragment4.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, fragment4.mSavedFragmentState);
        View view = this.c.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.c;
            fragment5.mView.setTag(R.id.fragment_container_view_tag, fragment5);
            if (viewGroup != null) {
                a();
            }
            Fragment fragment6 = this.c;
            if (fragment6.mHidden) {
                fragment6.mView.setVisibility(8);
            }
            if (ViewCompat.isAttachedToWindow(this.c.mView)) {
                ViewCompat.requestApplyInsets(this.c.mView);
            } else {
                View view2 = this.c.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.c.performViewCreated();
            m mVar = this.a;
            Fragment fragment7 = this.c;
            mVar.m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
            int visibility = this.c.mView.getVisibility();
            this.c.setPostOnViewCreatedAlpha(this.c.mView.getAlpha());
            Fragment fragment8 = this.c;
            if (fragment8.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment8.mView.findFocus();
                if (viewFindFocus != null) {
                    this.c.setFocusedView(viewFindFocus);
                    if (FragmentManager.isLoggingEnabled(2)) {
                        viewFindFocus.toString();
                        l2.c(this.c);
                    }
                }
                this.c.mView.setAlpha(0.0f);
            }
        }
        this.c.mState = 2;
    }

    public final void f() {
        Fragment fragmentC;
        if (FragmentManager.isLoggingEnabled(3)) {
            l2.c(this.c);
        }
        Fragment fragment = this.c;
        boolean zIsChangingConfigurations = true;
        boolean z = fragment.mRemoving && !fragment.isInBackStack();
        if (z) {
            Fragment fragment2 = this.c;
            if (!fragment2.mBeingSaved) {
                this.b.k(fragment2.mWho, null);
            }
        }
        if (!(z || this.b.d.f(this.c))) {
            String str = this.c.mTargetWho;
            if (str != null && (fragmentC = this.b.c(str)) != null && fragmentC.mRetainInstance) {
                this.c.mTarget = fragmentC;
            }
            this.c.mState = 0;
            return;
        }
        FragmentHostCallback<?> fragmentHostCallback = this.c.mHost;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = this.b.d.e;
        } else if (fragmentHostCallback.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) fragmentHostCallback.getContext()).isChangingConfigurations();
        }
        if ((z && !this.c.mBeingSaved) || zIsChangingConfigurations) {
            b31 b31Var = this.b.d;
            Fragment fragment3 = this.c;
            b31Var.getClass();
            if (FragmentManager.isLoggingEnabled(3)) {
                l2.c(fragment3);
            }
            b31Var.b(fragment3.mWho);
        }
        this.c.performDestroy();
        this.a.d(this.c, false);
        for (n nVar : (ArrayList) this.b.e()) {
            if (nVar != null) {
                Fragment fragment4 = nVar.c;
                if (this.c.mWho.equals(fragment4.mTargetWho)) {
                    fragment4.mTarget = this.c;
                    fragment4.mTargetWho = null;
                }
            }
        }
        Fragment fragment5 = this.c;
        String str2 = fragment5.mTargetWho;
        if (str2 != null) {
            fragment5.mTarget = this.b.c(str2);
        }
        this.b.j(this);
    }

    public final void g() {
        View view;
        if (FragmentManager.isLoggingEnabled(3)) {
            l2.c(this.c);
        }
        Fragment fragment = this.c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.c.performDestroyView();
        this.a.n(this.c, false);
        Fragment fragment2 = this.c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.setValue(null);
        this.c.mInLayout = false;
    }

    public final void h() {
        if (FragmentManager.isLoggingEnabled(3)) {
            l2.c(this.c);
        }
        this.c.performDetach();
        boolean z = false;
        this.a.e(this.c, false);
        Fragment fragment = this.c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z = true;
        }
        if (z || this.b.d.f(this.c)) {
            if (FragmentManager.isLoggingEnabled(3)) {
                l2.c(this.c);
            }
            this.c.initState();
        }
    }

    public final void i() {
        Fragment fragment = this.c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.isLoggingEnabled(3)) {
                l2.c(this.c);
            }
            Fragment fragment2 = this.c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.c.mSavedFragmentState);
            View view = this.c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.c;
                fragment3.mView.setTag(R.id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.c.performViewCreated();
                m mVar = this.a;
                Fragment fragment5 = this.c;
                mVar.m(fragment5, fragment5.mView, fragment5.mSavedFragmentState, false);
                this.c.mState = 2;
            }
        }
    }

    public final void j() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        p.d.b bVar = p.d.b.NONE;
        if (this.d) {
            if (FragmentManager.isLoggingEnabled(2)) {
                l2.c(this.c);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z = false;
            while (true) {
                int iC = c();
                Fragment fragment = this.c;
                int i = fragment.mState;
                if (iC == i) {
                    if (!z && i == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.c.mBeingSaved) {
                        if (FragmentManager.isLoggingEnabled(3)) {
                            l2.c(this.c);
                        }
                        b31 b31Var = this.b.d;
                        Fragment fragment2 = this.c;
                        b31Var.getClass();
                        if (FragmentManager.isLoggingEnabled(3)) {
                            l2.c(fragment2);
                        }
                        b31Var.b(fragment2.mWho);
                        this.b.j(this);
                        if (FragmentManager.isLoggingEnabled(3)) {
                            l2.c(this.c);
                        }
                        this.c.initState();
                    }
                    Fragment fragment3 = this.c;
                    if (fragment3.mHiddenChanged) {
                        if (fragment3.mView != null && (viewGroup = fragment3.mContainer) != null) {
                            p pVarF = p.f(viewGroup, fragment3.getParentFragmentManager());
                            if (this.c.mHidden) {
                                pVarF.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    l2.c(this.c);
                                }
                                pVarF.a(p.d.c.GONE, bVar, this);
                            } else {
                                pVarF.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    l2.c(this.c);
                                }
                                pVarF.a(p.d.c.VISIBLE, bVar, this);
                            }
                        }
                        Fragment fragment4 = this.c;
                        FragmentManager fragmentManager = fragment4.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.invalidateMenuForFragment(fragment4);
                        }
                        Fragment fragment5 = this.c;
                        fragment5.mHiddenChanged = false;
                        fragment5.onHiddenChanged(fragment5.mHidden);
                        this.c.mChildFragmentManager.dispatchOnHiddenChanged();
                    }
                    return;
                }
                if (iC <= i) {
                    switch (i - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            if (fragment.mBeingSaved) {
                                if (this.b.c.get(fragment.mWho) == null) {
                                    n();
                                }
                            }
                            f();
                            break;
                        case 1:
                            g();
                            this.c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                l2.c(this.c);
                            }
                            Fragment fragment6 = this.c;
                            if (fragment6.mBeingSaved) {
                                n();
                            } else if (fragment6.mView != null && fragment6.mSavedViewState == null) {
                                o();
                            }
                            Fragment fragment7 = this.c;
                            if (fragment7.mView != null && (viewGroup2 = fragment7.mContainer) != null) {
                                p pVarF2 = p.f(viewGroup2, fragment7.getParentFragmentManager());
                                pVarF2.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    l2.c(this.c);
                                }
                                pVarF2.a(p.d.c.REMOVED, p.d.b.REMOVING, this);
                            }
                            this.c.mState = 3;
                            break;
                        case 4:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                l2.c(this.c);
                            }
                            this.c.performStop();
                            this.a.l(this.c, false);
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                l2.c(this.c);
                            }
                            this.c.performPause();
                            this.a.f(this.c, false);
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                l2.c(this.c);
                            }
                            Fragment fragment8 = this.c;
                            fragment8.performActivityCreated(fragment8.mSavedFragmentState);
                            m mVar = this.a;
                            Fragment fragment9 = this.c;
                            mVar.a(fragment9, fragment9.mSavedFragmentState, false);
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                p pVarF3 = p.f(viewGroup3, fragment.getParentFragmentManager());
                                p.d.c cVarB = p.d.c.b(this.c.mView.getVisibility());
                                pVarF3.getClass();
                                if (FragmentManager.isLoggingEnabled(2)) {
                                    l2.c(this.c);
                                }
                                pVarF3.a(cVarB, p.d.b.ADDING, this);
                            }
                            this.c.mState = 4;
                            break;
                        case 5:
                            if (FragmentManager.isLoggingEnabled(3)) {
                                l2.c(this.c);
                            }
                            this.c.performStart();
                            this.a.k(this.c, false);
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            l();
                            break;
                    }
                }
                z = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void k(@NonNull ClassLoader classLoader) {
        Bundle bundle = this.c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment fragment3 = this.c;
        fragment3.mTargetWho = fragment3.mSavedFragmentState.getString("android:target_state");
        Fragment fragment4 = this.c;
        if (fragment4.mTargetWho != null) {
            fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.c;
        Boolean bool = fragment5.mSavedUserVisibleHint;
        if (bool != null) {
            fragment5.mUserVisibleHint = bool.booleanValue();
            this.c.mSavedUserVisibleHint = null;
        } else {
            fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.c;
        if (fragment6.mUserVisibleHint) {
            return;
        }
        fragment6.mDeferStart = true;
    }

    public final void l() {
        if (FragmentManager.isLoggingEnabled(3)) {
            l2.c(this.c);
        }
        View focusedView = this.c.getFocusedView();
        if (focusedView != null) {
            boolean z = true;
            if (focusedView != this.c.mView) {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent == null) {
                        z = false;
                        break;
                    } else if (parent == this.c.mView) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
            }
            if (z) {
                focusedView.requestFocus();
                if (FragmentManager.isLoggingEnabled(2)) {
                    focusedView.toString();
                    l2.c(this.c);
                    l2.c(this.c.mView.findFocus());
                }
            }
        }
        this.c.setFocusedView(null);
        this.c.performResume();
        this.a.i(this.c, false);
        Fragment fragment = this.c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final Bundle m() {
        Bundle bundle = new Bundle();
        this.c.performSaveInstanceState(bundle);
        this.a.j(this.c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.c.mView != null) {
            o();
        }
        if (this.c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.c.mSavedViewState);
        }
        if (this.c.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.c.mSavedViewRegistryState);
        }
        if (!this.c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.c.mUserVisibleHint);
        }
        return bundle;
    }

    public final void n() {
        FragmentState fragmentState = new FragmentState(this.c);
        Fragment fragment = this.c;
        if (fragment.mState <= -1 || fragmentState.m != null) {
            fragmentState.m = fragment.mSavedFragmentState;
        } else {
            Bundle bundleM = m();
            fragmentState.m = bundleM;
            if (this.c.mTargetWho != null) {
                if (bundleM == null) {
                    fragmentState.m = new Bundle();
                }
                fragmentState.m.putString("android:target_state", this.c.mTargetWho);
                int i = this.c.mTargetRequestCode;
                if (i != 0) {
                    fragmentState.m.putInt("android:target_req_state", i);
                }
            }
        }
        this.b.k(this.c.mWho, fragmentState);
    }

    public final void o() {
        if (this.c.mView == null) {
            return;
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.c);
            l2.c(this.c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.c.mViewLifecycleOwner.e.performSave(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.c.mSavedViewRegistryState = bundle;
    }

    public n(@NonNull m mVar, @NonNull o oVar, @NonNull ClassLoader classLoader, @NonNull FragmentFactory fragmentFactory, @NonNull FragmentState fragmentState) {
        this.a = mVar;
        this.b = oVar;
        Fragment fragmentA = fragmentState.a(fragmentFactory, classLoader);
        this.c = fragmentA;
        if (FragmentManager.isLoggingEnabled(2)) {
            fragmentA.toString();
        }
    }

    public n(@NonNull m mVar, @NonNull o oVar, @NonNull Fragment fragment, @NonNull FragmentState fragmentState) {
        this.a = mVar;
        this.b = oVar;
        this.c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.m;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }
}
