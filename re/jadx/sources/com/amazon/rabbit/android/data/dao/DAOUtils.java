package com.amazon.rabbit.android.data.dao;

import android.database.Cursor;
import com.amazon.coral.profiler.ProfilerCategory;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class DAOUtils {
    private DAOUtils() {
    }

    public static String getCommaSeperatedPlaceHolders(int i2) {
        StringBuffer stringBuffer = new StringBuffer(ProfilerCategory.UNKNOWN);
        for (int i3 = 1; i3 < i2; i3++) {
            stringBuffer.append(",?");
        }
        return stringBuffer.toString();
    }

    public static boolean isCursorEmpty(Cursor cursor) {
        return cursor == null || cursor.getCount() == 0;
    }
}
