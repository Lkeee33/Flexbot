package com.amazon.rabbit.android.onroad.presentation.selectpackages;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPackagesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0019J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/SelectPackagesFooter;", "", "primaryButtonTitle", "", "primaryButtonType", "Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/ButtonType;", "warningText", "isDisabled", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/ButtonType;Ljava/lang/String;Z)V", "getPrimaryButtonTitle$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getPrimaryButtonType$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/selectpackages/ButtonType;", "getWarningText$RabbitAndroidOnRoad_release", "isDisabled$RabbitAndroidOnRoad_release", "()Z", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "component4", "component4$RabbitAndroidOnRoad_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectPackagesFooter {
    private final boolean isDisabled;
    private final String primaryButtonTitle;
    private final ButtonType primaryButtonType;
    private final String warningText;

    public SelectPackagesFooter(String primaryButtonTitle, ButtonType primaryButtonType, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(primaryButtonType, "primaryButtonType");
        this.primaryButtonTitle = primaryButtonTitle;
        this.primaryButtonType = primaryButtonType;
        this.warningText = str;
        this.isDisabled = z2;
    }

    public /* synthetic */ SelectPackagesFooter(String str, ButtonType buttonType, String str2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, buttonType, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? false : z2);
    }

    public static /* synthetic */ SelectPackagesFooter copy$default(SelectPackagesFooter selectPackagesFooter, String str, ButtonType buttonType, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectPackagesFooter.primaryButtonTitle;
        }
        if ((i2 & 2) != 0) {
            buttonType = selectPackagesFooter.primaryButtonType;
        }
        if ((i2 & 4) != 0) {
            str2 = selectPackagesFooter.warningText;
        }
        if ((i2 & 8) != 0) {
            z2 = selectPackagesFooter.isDisabled;
        }
        return selectPackagesFooter.copy(str, buttonType, str2, z2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final ButtonType getPrimaryButtonType() {
        return this.primaryButtonType;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getWarningText() {
        return this.warningText;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoad_release, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    public final SelectPackagesFooter copy(String primaryButtonTitle, ButtonType primaryButtonType, String warningText, boolean isDisabled) {
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(primaryButtonType, "primaryButtonType");
        return new SelectPackagesFooter(primaryButtonTitle, primaryButtonType, warningText, isDisabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPackagesFooter)) {
            return false;
        }
        SelectPackagesFooter selectPackagesFooter = (SelectPackagesFooter) other;
        return Intrinsics.areEqual(this.primaryButtonTitle, selectPackagesFooter.primaryButtonTitle) && this.primaryButtonType == selectPackagesFooter.primaryButtonType && Intrinsics.areEqual(this.warningText, selectPackagesFooter.warningText) && this.isDisabled == selectPackagesFooter.isDisabled;
    }

    public final String getPrimaryButtonTitle$RabbitAndroidOnRoad_release() {
        return this.primaryButtonTitle;
    }

    public final ButtonType getPrimaryButtonType$RabbitAndroidOnRoad_release() {
        return this.primaryButtonType;
    }

    public final String getWarningText$RabbitAndroidOnRoad_release() {
        return this.warningText;
    }

    public int hashCode() {
        int iHashCode = (this.primaryButtonType.hashCode() + (this.primaryButtonTitle.hashCode() * 31)) * 31;
        String str = this.warningText;
        return Boolean.hashCode(this.isDisabled) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean isDisabled$RabbitAndroidOnRoad_release() {
        return this.isDisabled;
    }

    public String toString() {
        String str = this.primaryButtonTitle;
        ButtonType buttonType = this.primaryButtonType;
        String str2 = this.warningText;
        boolean z2 = this.isDisabled;
        StringBuilder sb = new StringBuilder("SelectPackagesFooter(primaryButtonTitle=");
        sb.append(str);
        sb.append(", primaryButtonType=");
        sb.append(buttonType);
        sb.append(", warningText=");
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str2, ", isDisabled=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, z2);
    }
}
