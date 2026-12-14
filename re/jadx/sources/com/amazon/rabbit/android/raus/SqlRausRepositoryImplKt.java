package com.amazon.rabbit.android.raus;

import android.database.Cursor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SqlRausRepositoryImpl.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toRabbitAsset", "Lcom/amazon/rabbit/android/raus/RabbitAsset;", "Landroid/database/Cursor;", "RabbitAssetsUpdateService-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SqlRausRepositoryImplKt {
    public static final RabbitAsset toRabbitAsset(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "<this>");
        String string = cursor.getString(0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i2 = cursor.getInt(1);
        String string2 = cursor.getString(2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = cursor.getString(3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new RabbitAsset(string, i2, string2, string3);
    }
}
