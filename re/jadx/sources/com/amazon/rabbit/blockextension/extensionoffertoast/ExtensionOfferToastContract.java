package com.amazon.rabbit.blockextension.extensionoffertoast;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionOfferToastContract.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferToastContract;", "", "message", "", "title", "toastType", "Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferToastType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferToastType;)V", "getMessage", "()Ljava/lang/String;", "getTitle", "getToastType", "()Lcom/amazon/rabbit/blockextension/extensionoffertoast/ExtensionOfferToastType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtensionOfferToastContract {
    public static final int $stable = 0;
    private final String message;
    private final String title;
    private final ExtensionOfferToastType toastType;

    public ExtensionOfferToastContract(String message, String title, ExtensionOfferToastType toastType) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        this.message = message;
        this.title = title;
        this.toastType = toastType;
    }

    public static /* synthetic */ ExtensionOfferToastContract copy$default(ExtensionOfferToastContract extensionOfferToastContract, String str, String str2, ExtensionOfferToastType extensionOfferToastType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = extensionOfferToastContract.message;
        }
        if ((i2 & 2) != 0) {
            str2 = extensionOfferToastContract.title;
        }
        if ((i2 & 4) != 0) {
            extensionOfferToastType = extensionOfferToastContract.toastType;
        }
        return extensionOfferToastContract.copy(str, str2, extensionOfferToastType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExtensionOfferToastType getToastType() {
        return this.toastType;
    }

    public final ExtensionOfferToastContract copy(String message, String title, ExtensionOfferToastType toastType) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        return new ExtensionOfferToastContract(message, title, toastType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionOfferToastContract)) {
            return false;
        }
        ExtensionOfferToastContract extensionOfferToastContract = (ExtensionOfferToastContract) other;
        return Intrinsics.areEqual(this.message, extensionOfferToastContract.message) && Intrinsics.areEqual(this.title, extensionOfferToastContract.title) && this.toastType == extensionOfferToastContract.toastType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ExtensionOfferToastType getToastType() {
        return this.toastType;
    }

    public int hashCode() {
        return this.toastType.hashCode() + c$$ExternalSyntheticOutline0.m(this.message.hashCode() * 31, 31, this.title);
    }

    public String toString() {
        String str = this.message;
        String str2 = this.title;
        ExtensionOfferToastType extensionOfferToastType = this.toastType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ExtensionOfferToastContract(message=", str, ", title=", str2, ", toastType=");
        sbM.append(extensionOfferToastType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
