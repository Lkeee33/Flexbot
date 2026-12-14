package com.amazon.rabbit.android.data.feedback.dao;

import android.database.Cursor;
import android.database.CursorWrapper;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbbreviatedCursor.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/data/feedback/dao/AbbreviatedCursor;", "Landroid/database/CursorWrapper;", "cursor", "Landroid/database/Cursor;", "<init>", "(Landroid/database/Cursor;)V", "getString", "", "columnName", "getShort", "", "getLong", "", "getDouble", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AbbreviatedCursor extends CursorWrapper {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbbreviatedCursor(Cursor cursor) {
        super(cursor);
        Intrinsics.checkNotNullParameter(cursor, "cursor");
    }

    public final double getDouble(String columnName) {
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return getDouble(getColumnIndex(columnName));
    }

    public final long getLong(String columnName) {
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return getLong(getColumnIndex(columnName));
    }

    public final short getShort(String columnName) {
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        return getShort(getColumnIndex(columnName));
    }

    public final String getString(String columnName) {
        Intrinsics.checkNotNullParameter(columnName, "columnName");
        String string = getString(getColumnIndex(columnName));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
