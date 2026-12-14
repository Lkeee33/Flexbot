package com.amazon.rabbit.android.presentation.qrcode;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayQRCodeContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/qrcode/QRCodeAttributes;", "", "data", "", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/rabbit/android/presentation/qrcode/DisplayQRCodeSize;", ViewProps.PADDING, "", "Lcom/amazon/rabbit/android/presentation/qrcode/DisplayQRCodePadding;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/qrcode/DisplayQRCodeSize;Ljava/util/Set;)V", "getData", "()Ljava/lang/String;", "getSize", "()Lcom/amazon/rabbit/android/presentation/qrcode/DisplayQRCodeSize;", "getPadding", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QRCodeAttributes {
    public static final int $stable = 8;
    private final String data;
    private final Set<DisplayQRCodePadding> padding;
    private final DisplayQRCodeSize size;

    /* JADX WARN: Multi-variable type inference failed */
    public QRCodeAttributes(String data, DisplayQRCodeSize size, Set<? extends DisplayQRCodePadding> padding) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.data = data;
        this.size = size;
        this.padding = padding;
    }

    public /* synthetic */ QRCodeAttributes(String str, DisplayQRCodeSize displayQRCodeSize, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? DisplayQRCodeSize.NATIVE : displayQRCodeSize, (i2 & 4) != 0 ? SetsKt__SetsKt.emptySet() : set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QRCodeAttributes copy$default(QRCodeAttributes qRCodeAttributes, String str, DisplayQRCodeSize displayQRCodeSize, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = qRCodeAttributes.data;
        }
        if ((i2 & 2) != 0) {
            displayQRCodeSize = qRCodeAttributes.size;
        }
        if ((i2 & 4) != 0) {
            set = qRCodeAttributes.padding;
        }
        return qRCodeAttributes.copy(str, displayQRCodeSize, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DisplayQRCodeSize getSize() {
        return this.size;
    }

    public final Set<DisplayQRCodePadding> component3() {
        return this.padding;
    }

    public final QRCodeAttributes copy(String data, DisplayQRCodeSize size, Set<? extends DisplayQRCodePadding> padding) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(padding, "padding");
        return new QRCodeAttributes(data, size, padding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QRCodeAttributes)) {
            return false;
        }
        QRCodeAttributes qRCodeAttributes = (QRCodeAttributes) other;
        return Intrinsics.areEqual(this.data, qRCodeAttributes.data) && this.size == qRCodeAttributes.size && Intrinsics.areEqual(this.padding, qRCodeAttributes.padding);
    }

    public final String getData() {
        return this.data;
    }

    public final Set<DisplayQRCodePadding> getPadding() {
        return this.padding;
    }

    public final DisplayQRCodeSize getSize() {
        return this.size;
    }

    public int hashCode() {
        return this.padding.hashCode() + ((this.size.hashCode() + (this.data.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.data;
        DisplayQRCodeSize displayQRCodeSize = this.size;
        Set<DisplayQRCodePadding> set = this.padding;
        StringBuilder sb = new StringBuilder("QRCodeAttributes(data=");
        sb.append(str);
        sb.append(", size=");
        sb.append(displayQRCodeSize);
        sb.append(", padding=");
        return FtsTableInfo$$ExternalSyntheticOutline1.m(sb, set, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
