package com.amazon.rabbit.android.shared.blockmockgps.determinestrings;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetermineBlockMockGPSStringsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/shared/blockmockgps/determinestrings/DetermineBlockMockGPSStringsTaskHandlerContract;", "", "blockMockGpsTitle", "", "blockMockGpsContent", "blockMockGpsTitleWW", "blockMockGpsContentWWVariation1", "blockMockGpsContentWWVariation2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBlockMockGpsTitle", "()Ljava/lang/String;", "getBlockMockGpsContent", "getBlockMockGpsTitleWW", "getBlockMockGpsContentWWVariation1", "getBlockMockGpsContentWWVariation2", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetermineBlockMockGPSStringsTaskHandlerContract {
    public static final int $stable = 0;
    private final String blockMockGpsContent;
    private final String blockMockGpsContentWWVariation1;
    private final String blockMockGpsContentWWVariation2;
    private final String blockMockGpsTitle;
    private final String blockMockGpsTitleWW;

    public DetermineBlockMockGPSStringsTaskHandlerContract(String blockMockGpsTitle, String blockMockGpsContent, String blockMockGpsTitleWW, String blockMockGpsContentWWVariation1, String blockMockGpsContentWWVariation2) {
        Intrinsics.checkNotNullParameter(blockMockGpsTitle, "blockMockGpsTitle");
        Intrinsics.checkNotNullParameter(blockMockGpsContent, "blockMockGpsContent");
        Intrinsics.checkNotNullParameter(blockMockGpsTitleWW, "blockMockGpsTitleWW");
        Intrinsics.checkNotNullParameter(blockMockGpsContentWWVariation1, "blockMockGpsContentWWVariation1");
        Intrinsics.checkNotNullParameter(blockMockGpsContentWWVariation2, "blockMockGpsContentWWVariation2");
        this.blockMockGpsTitle = blockMockGpsTitle;
        this.blockMockGpsContent = blockMockGpsContent;
        this.blockMockGpsTitleWW = blockMockGpsTitleWW;
        this.blockMockGpsContentWWVariation1 = blockMockGpsContentWWVariation1;
        this.blockMockGpsContentWWVariation2 = blockMockGpsContentWWVariation2;
    }

    public static /* synthetic */ DetermineBlockMockGPSStringsTaskHandlerContract copy$default(DetermineBlockMockGPSStringsTaskHandlerContract determineBlockMockGPSStringsTaskHandlerContract, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsContent;
        }
        if ((i2 & 4) != 0) {
            str3 = determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsTitleWW;
        }
        if ((i2 & 8) != 0) {
            str4 = determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsContentWWVariation1;
        }
        if ((i2 & 16) != 0) {
            str5 = determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsContentWWVariation2;
        }
        String str6 = str5;
        String str7 = str3;
        return determineBlockMockGPSStringsTaskHandlerContract.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBlockMockGpsTitle() {
        return this.blockMockGpsTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBlockMockGpsContent() {
        return this.blockMockGpsContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBlockMockGpsTitleWW() {
        return this.blockMockGpsTitleWW;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBlockMockGpsContentWWVariation1() {
        return this.blockMockGpsContentWWVariation1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBlockMockGpsContentWWVariation2() {
        return this.blockMockGpsContentWWVariation2;
    }

    public final DetermineBlockMockGPSStringsTaskHandlerContract copy(String blockMockGpsTitle, String blockMockGpsContent, String blockMockGpsTitleWW, String blockMockGpsContentWWVariation1, String blockMockGpsContentWWVariation2) {
        Intrinsics.checkNotNullParameter(blockMockGpsTitle, "blockMockGpsTitle");
        Intrinsics.checkNotNullParameter(blockMockGpsContent, "blockMockGpsContent");
        Intrinsics.checkNotNullParameter(blockMockGpsTitleWW, "blockMockGpsTitleWW");
        Intrinsics.checkNotNullParameter(blockMockGpsContentWWVariation1, "blockMockGpsContentWWVariation1");
        Intrinsics.checkNotNullParameter(blockMockGpsContentWWVariation2, "blockMockGpsContentWWVariation2");
        return new DetermineBlockMockGPSStringsTaskHandlerContract(blockMockGpsTitle, blockMockGpsContent, blockMockGpsTitleWW, blockMockGpsContentWWVariation1, blockMockGpsContentWWVariation2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetermineBlockMockGPSStringsTaskHandlerContract)) {
            return false;
        }
        DetermineBlockMockGPSStringsTaskHandlerContract determineBlockMockGPSStringsTaskHandlerContract = (DetermineBlockMockGPSStringsTaskHandlerContract) other;
        return Intrinsics.areEqual(this.blockMockGpsTitle, determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsTitle) && Intrinsics.areEqual(this.blockMockGpsContent, determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsContent) && Intrinsics.areEqual(this.blockMockGpsTitleWW, determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsTitleWW) && Intrinsics.areEqual(this.blockMockGpsContentWWVariation1, determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsContentWWVariation1) && Intrinsics.areEqual(this.blockMockGpsContentWWVariation2, determineBlockMockGPSStringsTaskHandlerContract.blockMockGpsContentWWVariation2);
    }

    public final String getBlockMockGpsContent() {
        return this.blockMockGpsContent;
    }

    public final String getBlockMockGpsContentWWVariation1() {
        return this.blockMockGpsContentWWVariation1;
    }

    public final String getBlockMockGpsContentWWVariation2() {
        return this.blockMockGpsContentWWVariation2;
    }

    public final String getBlockMockGpsTitle() {
        return this.blockMockGpsTitle;
    }

    public final String getBlockMockGpsTitleWW() {
        return this.blockMockGpsTitleWW;
    }

    public int hashCode() {
        return this.blockMockGpsContentWWVariation2.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.blockMockGpsTitle.hashCode() * 31, 31, this.blockMockGpsContent), 31, this.blockMockGpsTitleWW), 31, this.blockMockGpsContentWWVariation1);
    }

    public String toString() {
        String str = this.blockMockGpsTitle;
        String str2 = this.blockMockGpsContent;
        String str3 = this.blockMockGpsTitleWW;
        String str4 = this.blockMockGpsContentWWVariation1;
        String str5 = this.blockMockGpsContentWWVariation2;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DetermineBlockMockGPSStringsTaskHandlerContract(blockMockGpsTitle=", str, ", blockMockGpsContent=", str2, ", blockMockGpsTitleWW=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", blockMockGpsContentWWVariation1=", str4, ", blockMockGpsContentWWVariation2=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
