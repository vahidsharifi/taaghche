package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes.dex */
public class bd0<DataType> implements a70<DataType> {
    public final ViewDataBinding a;
    public final View b;
    public DataType c;

    public bd0(ViewGroup viewGroup, int i) {
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false);
        this.a = viewDataBindingInflate;
        this.b = viewDataBindingInflate.getRoot();
    }

    @Override // defpackage.a70
    public void a(DataType datatype) {
        this.c = datatype;
        this.a.setVariable(4, datatype);
        this.a.executePendingBindings();
    }

    @Override // defpackage.a70
    public final View getView() {
        return this.b;
    }
}
