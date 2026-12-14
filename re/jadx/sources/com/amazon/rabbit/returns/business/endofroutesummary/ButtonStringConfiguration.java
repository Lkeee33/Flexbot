package com.amazon.rabbit.returns.business.endofroutesummary;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ButtonStringConfiguration.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J0\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/ButtonStringConfiguration;", "", "primaryButtonStringRes", "", "secondaryButtonStringRes", "secondaryButtonFormatArg", "", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;)V", "getPrimaryButtonStringRes", "()I", "getSecondaryButtonStringRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSecondaryButtonFormatArg", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(ILjava/lang/Integer;Ljava/lang/String;)Lcom/amazon/rabbit/returns/business/endofroutesummary/ButtonStringConfiguration;", "equals", "", "other", "hashCode", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ButtonStringConfiguration {
    private final int primaryButtonStringRes;
    private final String secondaryButtonFormatArg;
    private final Integer secondaryButtonStringRes;

    public ButtonStringConfiguration(int i2, Integer num, String str) {
        this.primaryButtonStringRes = i2;
        this.secondaryButtonStringRes = num;
        this.secondaryButtonFormatArg = str;
    }

    public /* synthetic */ ButtonStringConfiguration(int i2, Integer num, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, num, (i3 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ ButtonStringConfiguration copy$default(ButtonStringConfiguration buttonStringConfiguration, int i2, Integer num, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = buttonStringConfiguration.primaryButtonStringRes;
        }
        if ((i3 & 2) != 0) {
            num = buttonStringConfiguration.secondaryButtonStringRes;
        }
        if ((i3 & 4) != 0) {
            str = buttonStringConfiguration.secondaryButtonFormatArg;
        }
        return buttonStringConfiguration.copy(i2, num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPrimaryButtonStringRes() {
        return this.primaryButtonStringRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSecondaryButtonStringRes() {
        return this.secondaryButtonStringRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSecondaryButtonFormatArg() {
        return this.secondaryButtonFormatArg;
    }

    public final ButtonStringConfiguration copy(int primaryButtonStringRes, Integer secondaryButtonStringRes, String secondaryButtonFormatArg) {
        return new ButtonStringConfiguration(primaryButtonStringRes, secondaryButtonStringRes, secondaryButtonFormatArg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonStringConfiguration)) {
            return false;
        }
        ButtonStringConfiguration buttonStringConfiguration = (ButtonStringConfiguration) other;
        return this.primaryButtonStringRes == buttonStringConfiguration.primaryButtonStringRes && Intrinsics.areEqual(this.secondaryButtonStringRes, buttonStringConfiguration.secondaryButtonStringRes) && Intrinsics.areEqual(this.secondaryButtonFormatArg, buttonStringConfiguration.secondaryButtonFormatArg);
    }

    public final int getPrimaryButtonStringRes() {
        return this.primaryButtonStringRes;
    }

    public final String getSecondaryButtonFormatArg() {
        return this.secondaryButtonFormatArg;
    }

    public final Integer getSecondaryButtonStringRes() {
        return this.secondaryButtonStringRes;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.primaryButtonStringRes) * 31;
        Integer num = this.secondaryButtonStringRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.secondaryButtonFormatArg;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        int i2 = this.primaryButtonStringRes;
        Integer num = this.secondaryButtonStringRes;
        String str = this.secondaryButtonFormatArg;
        StringBuilder sb = new StringBuilder("ButtonStringConfiguration(primaryButtonStringRes=");
        sb.append(i2);
        sb.append(", secondaryButtonStringRes=");
        sb.append(num);
        sb.append(", secondaryButtonFormatArg=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
