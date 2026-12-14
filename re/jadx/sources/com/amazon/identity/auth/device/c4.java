package com.amazon.identity.auth.device;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.amazon.identity.auth.device.framework.RemoteMAPException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class c4 {
    public static MatrixCursor a(String[] strArr, Collection collection) {
        MatrixCursor matrixCursor = null;
        if (strArr != null && collection != null) {
            if (strArr.length >= 10000) {
                Locale locale = Locale.ENGLISH;
                o7.a("DBHelpers", "The number of columns " + strArr.length + " is too large to be handled. Issue tracked in SSO-160.");
                return null;
            }
            matrixCursor = new MatrixCursor(strArr);
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                String[] strArr2 = new String[strArr.length];
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    String str = strArr[i2];
                    if (map.containsKey(str)) {
                        strArr2[i2] = (String) map.get(str);
                    } else {
                        o7.b("DBHelpers");
                    }
                }
                matrixCursor.addRow(strArr2);
            }
        }
        return matrixCursor;
    }

    public static String a(rb rbVar, Uri uri) throws RemoteMAPException {
        return (String) rbVar.a(uri, new b4(uri));
    }

    public static void a(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        cursor.close();
    }

    public static boolean a(Cursor cursor, String str) {
        return cursor.getLong(cursor.getColumnIndex(str)) == 1;
    }

    public static boolean a(SQLiteDatabase sQLiteDatabase, String str, ContentValues contentValues, String str2, String[] strArr) {
        try {
            return sQLiteDatabase.update(str, contentValues, str2, strArr) > 0 || sQLiteDatabase.insertOrThrow(str, null, contentValues) >= 0;
        } catch (SQLException unused) {
            o7.d("DBHelpers", "Error inserting into database in ifCannotUpdateThenInsert");
            o7.c("DBHelpers");
            return false;
        }
    }
}
