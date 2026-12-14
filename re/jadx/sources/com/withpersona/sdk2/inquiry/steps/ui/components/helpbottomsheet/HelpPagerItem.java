package com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet;

import androidx.annotation.RawRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelpBottomSheetViewModel.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HelpPagerItem {
    public final String description;
    public final Integer localAsset;

    public HelpPagerItem(@RawRes Integer num, String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.localAsset = num;
        this.description = description;
    }

    public static HelpPagerItem copy$default(HelpPagerItem helpPagerItem, Integer num, String description, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = helpPagerItem.localAsset;
        }
        if ((i2 & 2) != 0) {
            description = helpPagerItem.description;
        }
        helpPagerItem.getClass();
        Intrinsics.checkNotNullParameter(description, "description");
        return new HelpPagerItem(num, description);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HelpPagerItem)) {
            return false;
        }
        HelpPagerItem helpPagerItem = (HelpPagerItem) obj;
        return Intrinsics.areEqual(this.localAsset, helpPagerItem.localAsset) && Intrinsics.areEqual(this.description, helpPagerItem.description);
    }

    public final int hashCode() {
        Integer num = this.localAsset;
        return this.description.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "HelpPagerItem(localAsset=" + this.localAsset + ", description=" + this.description + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
