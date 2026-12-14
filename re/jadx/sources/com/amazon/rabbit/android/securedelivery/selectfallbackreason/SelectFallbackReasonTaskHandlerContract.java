package com.amazon.rabbit.android.securedelivery.selectfallbackreason;

import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectFallbackReasonTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0014J\u000e\u0010\u0015\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÀ\u0003¢\u0006\u0002\b\u0018J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonTaskHandlerContract;", "", "title", "", "message", "primaryButtonTitle", "reasons", "", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/FallbackReason;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getMessage$RabbitAndroidSecureDelivery_release", "getPrimaryButtonTitle$RabbitAndroidSecureDelivery_release", "getReasons$RabbitAndroidSecureDelivery_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "component4", "component4$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectFallbackReasonTaskHandlerContract {
    private final String message;
    private final String primaryButtonTitle;
    private final List<FallbackReason> reasons;
    private final String title;

    public SelectFallbackReasonTaskHandlerContract(String title, String message, String primaryButtonTitle, List<FallbackReason> reasons) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        this.title = title;
        this.message = message;
        this.primaryButtonTitle = primaryButtonTitle;
        this.reasons = reasons;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectFallbackReasonTaskHandlerContract copy$default(SelectFallbackReasonTaskHandlerContract selectFallbackReasonTaskHandlerContract, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectFallbackReasonTaskHandlerContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = selectFallbackReasonTaskHandlerContract.message;
        }
        if ((i2 & 4) != 0) {
            str3 = selectFallbackReasonTaskHandlerContract.primaryButtonTitle;
        }
        if ((i2 & 8) != 0) {
            list = selectFallbackReasonTaskHandlerContract.reasons;
        }
        return selectFallbackReasonTaskHandlerContract.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final List<FallbackReason> component4$RabbitAndroidSecureDelivery_release() {
        return this.reasons;
    }

    public final SelectFallbackReasonTaskHandlerContract copy(String title, String message, String primaryButtonTitle, List<FallbackReason> reasons) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        return new SelectFallbackReasonTaskHandlerContract(title, message, primaryButtonTitle, reasons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectFallbackReasonTaskHandlerContract)) {
            return false;
        }
        SelectFallbackReasonTaskHandlerContract selectFallbackReasonTaskHandlerContract = (SelectFallbackReasonTaskHandlerContract) other;
        return Intrinsics.areEqual(this.title, selectFallbackReasonTaskHandlerContract.title) && Intrinsics.areEqual(this.message, selectFallbackReasonTaskHandlerContract.message) && Intrinsics.areEqual(this.primaryButtonTitle, selectFallbackReasonTaskHandlerContract.primaryButtonTitle) && Intrinsics.areEqual(this.reasons, selectFallbackReasonTaskHandlerContract.reasons);
    }

    public final String getMessage$RabbitAndroidSecureDelivery_release() {
        return this.message;
    }

    public final String getPrimaryButtonTitle$RabbitAndroidSecureDelivery_release() {
        return this.primaryButtonTitle;
    }

    public final List<FallbackReason> getReasons$RabbitAndroidSecureDelivery_release() {
        return this.reasons;
    }

    public final String getTitle$RabbitAndroidSecureDelivery_release() {
        return this.title;
    }

    public int hashCode() {
        return this.reasons.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.message), 31, this.primaryButtonTitle);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.message;
        return Z$$ExternalSyntheticOutline0.m(this.primaryButtonTitle, ", reasons=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("SelectFallbackReasonTaskHandlerContract(title=", str, ", message=", str2, ", primaryButtonTitle="), this.reasons);
    }
}
