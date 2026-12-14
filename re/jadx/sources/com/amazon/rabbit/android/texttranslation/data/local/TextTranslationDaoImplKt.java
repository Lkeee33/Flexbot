package com.amazon.rabbit.android.texttranslation.data.local;

import android.database.Cursor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextTranslationDaoImpl.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"getColumnIndexOrNull", "", "Landroid/database/Cursor;", "key", "", "(Landroid/database/Cursor;Ljava/lang/String;)Ljava/lang/Integer;", "RabbitAndroidTextTranslation_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TextTranslationDaoImplKt {
    public static final Integer getColumnIndexOrNull(Cursor cursor, String key) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        int columnIndex = cursor.getColumnIndex(key);
        if (columnIndex >= 0) {
            return Integer.valueOf(columnIndex);
        }
        return null;
    }
}
