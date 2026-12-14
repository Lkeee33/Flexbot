package com.amazon.rabbit.unifiedpickups.presentation.reviewsummary;

import androidx.annotation.DrawableRes;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerPickupInfoRow.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/CustomerPickupInfoRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "label", "", "drawableRes", "", "<init>", "(Ljava/lang/String;I)V", "getLabel", "()Ljava/lang/String;", "getDrawableRes", "()I", "isSameItemAs", "", "other", "", "component1", "component2", "copy", "equals", "hashCode", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomerPickupInfoRow implements TreeNodeValue {
    private final int drawableRes;
    private final String label;

    public CustomerPickupInfoRow(String label, @DrawableRes int i2) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.drawableRes = i2;
    }

    public /* synthetic */ CustomerPickupInfoRow(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 0 : i2);
    }

    public static /* synthetic */ CustomerPickupInfoRow copy$default(CustomerPickupInfoRow customerPickupInfoRow, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = customerPickupInfoRow.label;
        }
        if ((i3 & 2) != 0) {
            i2 = customerPickupInfoRow.drawableRes;
        }
        return customerPickupInfoRow.copy(str, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final CustomerPickupInfoRow copy(String label, @DrawableRes int drawableRes) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new CustomerPickupInfoRow(label, drawableRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerPickupInfoRow)) {
            return false;
        }
        CustomerPickupInfoRow customerPickupInfoRow = (CustomerPickupInfoRow) other;
        return Intrinsics.areEqual(this.label, customerPickupInfoRow.label) && this.drawableRes == customerPickupInfoRow.drawableRes;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return Integer.hashCode(this.drawableRes) + (this.label.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof CustomerPickupInfoRow) && Intrinsics.areEqual(this.label, ((CustomerPickupInfoRow) other).label);
    }

    public String toString() {
        return AudioConfigUtil$$ExternalSyntheticOutline0.m(this.drawableRes, "CustomerPickupInfoRow(label=", this.label, ", drawableRes=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
