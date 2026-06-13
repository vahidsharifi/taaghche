package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class l20 extends qa1 {
    public c g;
    public ArrayList<pq2> h;

    public class a implements c {
        public a() {
        }

        @Override // l20.c
        public final void a(int i) {
            c cVar = l20.this.g;
            if (cVar != null) {
                cVar.a(i);
            }
        }
    }

    public static class b extends BaseAdapter {
        public Context a;
        public ArrayList<pq2> b;
        public c c;

        public class a implements View.OnClickListener {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c cVar = b.this.c;
                if (cVar != null) {
                    cVar.a(this.a);
                }
            }
        }

        /* JADX INFO: renamed from: l20$b$b, reason: collision with other inner class name */
        public static class C0158b {
            public TextView a;

            public C0158b(View view) {
                this.a = (TextView) view.findViewById(R.id.txtDeviceTitle);
            }
        }

        public b(Context context, ArrayList<pq2> arrayList, c cVar) {
            this.a = context;
            this.b = arrayList;
            this.c = cVar;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            return this.b.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            C0158b c0158b;
            if (view == null) {
                view = LayoutInflater.from(this.a).inflate(R.layout.item_device, viewGroup, false);
                c0158b = new C0158b(view);
                view.setTag(c0158b);
            } else {
                c0158b = (C0158b) view.getTag();
            }
            c0158b.a.setText(((pq2) getItem(i)).device);
            c0158b.a.setOnClickListener(new a(i));
            return view;
        }
    }

    public interface c {
        void a(int i);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h = (ArrayList) getArguments().getSerializable("KEY_LIST");
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        return new Dialog(getContext(), android.R.style.Theme.Translucent.NoTitleBar);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_choose_device, viewGroup, true);
        ((ListView) viewInflate.findViewById(R.id.list)).setAdapter((ListAdapter) new b(this.a, this.h, new a()));
        return viewInflate;
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return getString(R.string.get_last_reading_state);
    }
}
