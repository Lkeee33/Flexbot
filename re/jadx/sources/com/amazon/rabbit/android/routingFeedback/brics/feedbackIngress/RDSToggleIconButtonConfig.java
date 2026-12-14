package com.amazon.rabbit.android.routingFeedback.brics.feedbackIngress;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.meridian.icon.IconInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackIngressCardContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\r\"\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/brics/feedbackIngress/RDSToggleIconButtonConfig;", "", "toggleOffIcon", "Lcom/amazon/meridian/icon/IconInterface;", "toggleOnIcon", "isEnabled", "", "isToggleOn", "<init>", "(Lcom/amazon/meridian/icon/IconInterface;Lcom/amazon/meridian/icon/IconInterface;ZZ)V", "getToggleOffIcon", "()Lcom/amazon/meridian/icon/IconInterface;", "getToggleOnIcon", "()Z", "setEnabled", "(Z)V", "setToggleOn", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RDSToggleIconButtonConfig {
    private boolean isEnabled;
    private boolean isToggleOn;
    private final IconInterface toggleOffIcon;
    private final IconInterface toggleOnIcon;

    public RDSToggleIconButtonConfig(IconInterface toggleOffIcon, IconInterface toggleOnIcon, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(toggleOffIcon, "toggleOffIcon");
        Intrinsics.checkNotNullParameter(toggleOnIcon, "toggleOnIcon");
        this.toggleOffIcon = toggleOffIcon;
        this.toggleOnIcon = toggleOnIcon;
        this.isEnabled = z2;
        this.isToggleOn = z3;
    }

    public /* synthetic */ RDSToggleIconButtonConfig(IconInterface iconInterface, IconInterface iconInterface2, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconInterface, iconInterface2, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? false : z3);
    }

    public static /* synthetic */ RDSToggleIconButtonConfig copy$default(RDSToggleIconButtonConfig rDSToggleIconButtonConfig, IconInterface iconInterface, IconInterface iconInterface2, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iconInterface = rDSToggleIconButtonConfig.toggleOffIcon;
        }
        if ((i2 & 2) != 0) {
            iconInterface2 = rDSToggleIconButtonConfig.toggleOnIcon;
        }
        if ((i2 & 4) != 0) {
            z2 = rDSToggleIconButtonConfig.isEnabled;
        }
        if ((i2 & 8) != 0) {
            z3 = rDSToggleIconButtonConfig.isToggleOn;
        }
        return rDSToggleIconButtonConfig.copy(iconInterface, iconInterface2, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IconInterface getToggleOffIcon() {
        return this.toggleOffIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IconInterface getToggleOnIcon() {
        return this.toggleOnIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsToggleOn() {
        return this.isToggleOn;
    }

    public final RDSToggleIconButtonConfig copy(IconInterface toggleOffIcon, IconInterface toggleOnIcon, boolean isEnabled, boolean isToggleOn) {
        Intrinsics.checkNotNullParameter(toggleOffIcon, "toggleOffIcon");
        Intrinsics.checkNotNullParameter(toggleOnIcon, "toggleOnIcon");
        return new RDSToggleIconButtonConfig(toggleOffIcon, toggleOnIcon, isEnabled, isToggleOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RDSToggleIconButtonConfig)) {
            return false;
        }
        RDSToggleIconButtonConfig rDSToggleIconButtonConfig = (RDSToggleIconButtonConfig) other;
        return Intrinsics.areEqual(this.toggleOffIcon, rDSToggleIconButtonConfig.toggleOffIcon) && Intrinsics.areEqual(this.toggleOnIcon, rDSToggleIconButtonConfig.toggleOnIcon) && this.isEnabled == rDSToggleIconButtonConfig.isEnabled && this.isToggleOn == rDSToggleIconButtonConfig.isToggleOn;
    }

    public final IconInterface getToggleOffIcon() {
        return this.toggleOffIcon;
    }

    public final IconInterface getToggleOnIcon() {
        return this.toggleOnIcon;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isToggleOn) + J$$ExternalSyntheticOutline0.m((this.toggleOnIcon.hashCode() + (this.toggleOffIcon.hashCode() * 31)) * 31, 31, this.isEnabled);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final boolean isToggleOn() {
        return this.isToggleOn;
    }

    public final void setEnabled(boolean z2) {
        this.isEnabled = z2;
    }

    public final void setToggleOn(boolean z2) {
        this.isToggleOn = z2;
    }

    public String toString() {
        IconInterface iconInterface = this.toggleOffIcon;
        IconInterface iconInterface2 = this.toggleOnIcon;
        boolean z2 = this.isEnabled;
        boolean z3 = this.isToggleOn;
        StringBuilder sb = new StringBuilder("RDSToggleIconButtonConfig(toggleOffIcon=");
        sb.append(iconInterface);
        sb.append(", toggleOnIcon=");
        sb.append(iconInterface2);
        sb.append(", isEnabled=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sb, z2, ", isToggleOn=", z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
