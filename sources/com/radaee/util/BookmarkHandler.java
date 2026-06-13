package com.radaee.util;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.radaee.pdf.BMDatabase;
import com.radaee.pdf.Global;
import com.radaee.viewlib.R;
import defpackage.h0;
import defpackage.n43;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BookmarkHandler {
    private static String mDbPath;

    public static class Bookmark {
        public String bmLabel;
        public int page;

        public Bookmark(int i, String str) {
            this.page = i;
            this.bmLabel = str;
        }
    }

    public static class BookmarkAdapter extends BaseAdapter {
        public List<Bookmark> mBookmarks;
        public Context mContext;

        public class a {
            public TextView a;
        }

        public BookmarkAdapter(Context context, List<Bookmark> list) {
            this.mContext = context;
            this.mBookmarks = list;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<Bookmark> list = this.mBookmarks;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            List<Bookmark> list = this.mBookmarks;
            if (list != null) {
                return list.get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            if (this.mBookmarks == null || getItem(i) == null) {
                return 0L;
            }
            return this.mBookmarks.indexOf(getItem(i));
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            a aVar;
            if (view == null) {
                view = ((LayoutInflater) this.mContext.getSystemService("layout_inflater")).inflate(R.layout.bookmark_row, viewGroup, false);
                aVar = new a();
                aVar.a = (TextView) view.findViewById(R.id.label);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            aVar.a.setText(((Bookmark) getItem(i)).bmLabel);
            return view;
        }

        public void removeItem(int i) {
            this.mBookmarks.remove(i);
        }
    }

    public interface BookmarkListener {
        void onBookmarkClickedListener(int i);
    }

    public enum BookmarkStatus {
        SUCCESS,
        ALREADY_ADDED,
        ERROR_UNKNOWN
    }

    public class a implements AdapterView.OnItemClickListener {
        public final /* synthetic */ BookmarkListener a;
        public final /* synthetic */ AlertDialog b;

        public a(BookmarkListener bookmarkListener, AlertDialog alertDialog) {
            this.a = bookmarkListener;
            this.b = alertDialog;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            BookmarkListener bookmarkListener;
            Bookmark bookmark = (Bookmark) adapterView.getItemAtPosition(i);
            if (bookmark != null && (bookmarkListener = this.a) != null) {
                bookmarkListener.onBookmarkClickedListener(bookmark.page);
            }
            this.b.dismiss();
        }
    }

    public class b implements AdapterView.OnItemLongClickListener {
        public final /* synthetic */ Context a;
        public final /* synthetic */ AlertDialog b;
        public final /* synthetic */ BookmarkAdapter c;
        public final /* synthetic */ String d;

        public b(Context context, AlertDialog alertDialog, BookmarkAdapter bookmarkAdapter, String str) {
            this.a = context;
            this.b = alertDialog;
            this.c = bookmarkAdapter;
            this.d = str;
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public final boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            BookmarkHandler.showPopupMenu(this.a, this.b, this.c, view, i, this.d);
            return true;
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ BookmarkAdapter a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;
        public final /* synthetic */ AlertDialog d;
        public final /* synthetic */ Context e;
        public final /* synthetic */ PopupWindow f;

        public c(BookmarkAdapter bookmarkAdapter, int i, String str, AlertDialog alertDialog, Context context, PopupWindow popupWindow) {
            this.a = bookmarkAdapter;
            this.b = i;
            this.c = str;
            this.d = alertDialog;
            this.e = context;
            this.f = popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AlertDialog alertDialog;
            if (BookmarkHandler.removeBookmark((Bookmark) this.a.getItem(this.b), this.c)) {
                this.a.removeItem(this.b);
                this.a.notifyDataSetChanged();
                if (this.a.getCount() == 0 && (alertDialog = this.d) != null) {
                    alertDialog.dismiss();
                }
            } else {
                Toast.makeText(this.e, R.string.bookmark_remove_error, 0).show();
            }
            this.f.dismiss();
        }
    }

    public static BookmarkStatus addToBookmarks(String str, int i, String str2) {
        return addToBookmarks(str, new Bookmark(i, str2));
    }

    public static List<Bookmark> getBookmarks(String str) {
        BMDatabase bMDatabaseOpenOrCreateDB = openOrCreateDB();
        ArrayList arrayList = null;
        if (bMDatabaseOpenOrCreateDB != null) {
            long jRecOpen = bMDatabaseOpenOrCreateDB.RecOpen(str);
            int iRecGetCount = bMDatabaseOpenOrCreateDB.RecGetCount(jRecOpen);
            if (iRecGetCount > 0) {
                arrayList = new ArrayList();
                for (int i = 0; i < iRecGetCount; i++) {
                    arrayList.add(new Bookmark(bMDatabaseOpenOrCreateDB.RecItemGetPage(jRecOpen, i), bMDatabaseOpenOrCreateDB.RecItemGetName(jRecOpen, i)));
                }
            }
            bMDatabaseOpenOrCreateDB.RecClose(jRecOpen);
            bMDatabaseOpenOrCreateDB.Close();
        }
        return arrayList;
    }

    public static String getBookmarksAsJson(String str) {
        List<Bookmark> bookmarks = getBookmarks(str);
        if (bookmarks == null) {
            return null;
        }
        try {
            if (bookmarks.size() <= 0) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (Bookmark bookmark : bookmarks) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Page", bookmark.page);
                jSONObject.put(n43.LABEL_TYPE, bookmark.bmLabel);
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getDbPath() {
        return mDbPath;
    }

    private static boolean isBookmarkAlreadyAdded(BMDatabase bMDatabase, long j, int i) {
        int iRecGetCount = bMDatabase.RecGetCount(j);
        for (int i2 = 0; i2 < iRecGetCount; i2++) {
            if (bMDatabase.RecItemGetPage(j, i2) == i) {
                return true;
            }
        }
        return false;
    }

    private static BMDatabase openOrCreateDB() {
        BMDatabase bMDatabase = new BMDatabase();
        if (bMDatabase.OpenOrCreate(TextUtils.isEmpty(mDbPath) ? h0.a(new StringBuilder(), Global.tmp_path, "/Bookmarks.db") : mDbPath)) {
            return bMDatabase;
        }
        return null;
    }

    public static boolean removeBookmark(int i, String str) {
        return removeBookmark(new Bookmark(i, ""), str);
    }

    public static void setDbPath(String str) {
        mDbPath = str;
    }

    public static void showBookmarks(Context context, String str, BookmarkListener bookmarkListener) {
        int i = R.string.bookmarks;
        ProgressDialog progressDialogShow = ProgressDialog.show(context, context.getString(i), context.getString(R.string.loading), true, false);
        List<Bookmark> bookmarks = getBookmarks(str);
        if (bookmarks == null || bookmarks.size() <= 0) {
            Toast.makeText(context, R.string.no_bookmarks, 0).show();
        } else {
            ListView listView = new ListView(context);
            BookmarkAdapter bookmarkAdapter = new BookmarkAdapter(context, bookmarks);
            listView.setAdapter((ListAdapter) bookmarkAdapter);
            AlertDialog alertDialogShow = new AlertDialog.Builder(context).setTitle(i).setView(listView).show();
            listView.setOnItemClickListener(new a(bookmarkListener, alertDialogShow));
            listView.setOnItemLongClickListener(new b(context, alertDialogShow, bookmarkAdapter, str));
        }
        progressDialogShow.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showPopupMenu(Context context, AlertDialog alertDialog, BookmarkAdapter bookmarkAdapter, View view, int i, String str) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bookmark_popup_menu, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate);
        popupWindow.setOutsideTouchable(true);
        float f = context.getResources().getDisplayMetrics().density;
        popupWindow.setWidth((int) (100.0f * f));
        popupWindow.setHeight((int) (f * 50.0f));
        popupWindow.showAsDropDown(view, (view.getWidth() - popupWindow.getWidth()) / 2, (-popupWindow.getHeight()) / 2);
        viewInflate.findViewById(R.id.delete).setOnClickListener(new c(bookmarkAdapter, i, str, alertDialog, context, popupWindow));
    }

    public static BookmarkStatus addToBookmarks(String str, Bookmark bookmark) {
        try {
            BMDatabase bMDatabaseOpenOrCreateDB = openOrCreateDB();
            if (bMDatabaseOpenOrCreateDB != null) {
                long jRecOpen = bMDatabaseOpenOrCreateDB.RecOpen(str);
                if (isBookmarkAlreadyAdded(bMDatabaseOpenOrCreateDB, jRecOpen, bookmark.page)) {
                    return BookmarkStatus.ALREADY_ADDED;
                }
                boolean zRecItemInsert = bMDatabaseOpenOrCreateDB.RecItemInsert(jRecOpen, bookmark.bmLabel, bookmark.page);
                bMDatabaseOpenOrCreateDB.RecClose(jRecOpen);
                bMDatabaseOpenOrCreateDB.Close();
                return zRecItemInsert ? BookmarkStatus.SUCCESS : BookmarkStatus.ERROR_UNKNOWN;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BookmarkStatus.ERROR_UNKNOWN;
    }

    public static boolean removeBookmark(Bookmark bookmark, String str) {
        boolean zRecItemRemove;
        try {
            BMDatabase bMDatabaseOpenOrCreateDB = openOrCreateDB();
            if (bMDatabaseOpenOrCreateDB != null) {
                long jRecOpen = bMDatabaseOpenOrCreateDB.RecOpen(str);
                int iRecGetCount = bMDatabaseOpenOrCreateDB.RecGetCount(jRecOpen);
                int i = 0;
                while (true) {
                    if (i >= iRecGetCount) {
                        zRecItemRemove = false;
                        break;
                    }
                    if (bMDatabaseOpenOrCreateDB.RecItemGetPage(jRecOpen, i) == bookmark.page) {
                        zRecItemRemove = bMDatabaseOpenOrCreateDB.RecItemRemove(jRecOpen, i);
                        break;
                    }
                    i++;
                }
                bMDatabaseOpenOrCreateDB.RecClose(jRecOpen);
                bMDatabaseOpenOrCreateDB.Close();
                return zRecItemRemove;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
