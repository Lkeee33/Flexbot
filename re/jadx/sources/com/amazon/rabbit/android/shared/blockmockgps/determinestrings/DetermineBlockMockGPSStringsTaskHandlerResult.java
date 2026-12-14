package com.amazon.rabbit.android.shared.blockmockgps.determinestrings;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetermineBlockMockGPSStringsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/shared/blockmockgps/determinestrings/DetermineBlockMockGPSStringsTaskHandlerResult;", "", "titleToShow", "", "contentToShow", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitleToShow", "()Ljava/lang/String;", "getContentToShow", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetermineBlockMockGPSStringsTaskHandlerResult {
    public static final int $stable = 0;
    private final String contentToShow;
    private final String titleToShow;

    public DetermineBlockMockGPSStringsTaskHandlerResult(String titleToShow, String contentToShow) {
        Intrinsics.checkNotNullParameter(titleToShow, "titleToShow");
        Intrinsics.checkNotNullParameter(contentToShow, "contentToShow");
        this.titleToShow = titleToShow;
        this.contentToShow = contentToShow;
    }

    public static /* synthetic */ DetermineBlockMockGPSStringsTaskHandlerResult copy$default(DetermineBlockMockGPSStringsTaskHandlerResult determineBlockMockGPSStringsTaskHandlerResult, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = determineBlockMockGPSStringsTaskHandlerResult.titleToShow;
        }
        if ((i2 & 2) != 0) {
            str2 = determineBlockMockGPSStringsTaskHandlerResult.contentToShow;
        }
        return determineBlockMockGPSStringsTaskHandlerResult.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleToShow() {
        return this.titleToShow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentToShow() {
        return this.contentToShow;
    }

    public final DetermineBlockMockGPSStringsTaskHandlerResult copy(String titleToShow, String contentToShow) {
        Intrinsics.checkNotNullParameter(titleToShow, "titleToShow");
        Intrinsics.checkNotNullParameter(contentToShow, "contentToShow");
        return new DetermineBlockMockGPSStringsTaskHandlerResult(titleToShow, contentToShow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetermineBlockMockGPSStringsTaskHandlerResult)) {
            return false;
        }
        DetermineBlockMockGPSStringsTaskHandlerResult determineBlockMockGPSStringsTaskHandlerResult = (DetermineBlockMockGPSStringsTaskHandlerResult) other;
        return Intrinsics.areEqual(this.titleToShow, determineBlockMockGPSStringsTaskHandlerResult.titleToShow) && Intrinsics.areEqual(this.contentToShow, determineBlockMockGPSStringsTaskHandlerResult.contentToShow);
    }

    public final String getContentToShow() {
        return this.contentToShow;
    }

    public final String getTitleToShow() {
        return this.titleToShow;
    }

    public int hashCode() {
        return this.contentToShow.hashCode() + (this.titleToShow.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("DetermineBlockMockGPSStringsTaskHandlerResult(titleToShow=", this.titleToShow, ", contentToShow=", this.contentToShow, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
