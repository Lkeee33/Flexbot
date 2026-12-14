package com.amazon.rabbit.android.onroad.presentation.unabletodeliverreasonselection;

import androidx.annotation.StringRes;
import com.amazon.rabbit.android.onroad.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ReasonCategory.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/unabletodeliverreasonselection/ReasonCategory;", "", "headerRes", "", "<init>", "(Ljava/lang/String;II)V", "getHeaderRes", "()I", "SAFETY", "ACCESS", "CANT_DELIVER", "PACKAGE_PROBLEM", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReasonCategory {
    SAFETY(R.string.utd_reason_category_safety),
    ACCESS(R.string.utd_reason_category_access),
    CANT_DELIVER(R.string.utd_reason_category_cant_deliver),
    PACKAGE_PROBLEM(R.string.utd_reason_category_package_problem);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int headerRes;

    ReasonCategory(int i2) {
        this.headerRes = i2;
    }

    public static EnumEntries<ReasonCategory> getEntries() {
        return $ENTRIES;
    }

    @StringRes
    public final int getHeaderRes() {
        return this.headerRes;
    }
}
