package com.amazon.rabbit.android.onroad.data.shipperpickup;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupDifferentiator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupDifferentiator;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "Differentiator", "Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupDifferentiator$Differentiator;", "Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupDifferentiator$None;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GroupDifferentiator {

    /* JADX INFO: compiled from: GroupDifferentiator.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupDifferentiator$Differentiator;", "Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupDifferentiator;", "groupType", "Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupType;", "displayText", "", "<init>", "(Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupType;Ljava/lang/String;)V", "getGroupType", "()Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupType;", "getDisplayText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Differentiator extends GroupDifferentiator {
        private final String displayText;
        private final GroupType groupType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Differentiator(GroupType groupType, String displayText) {
            super(null);
            Intrinsics.checkNotNullParameter(groupType, "groupType");
            Intrinsics.checkNotNullParameter(displayText, "displayText");
            this.groupType = groupType;
            this.displayText = displayText;
        }

        public static /* synthetic */ Differentiator copy$default(Differentiator differentiator, GroupType groupType, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                groupType = differentiator.groupType;
            }
            if ((i2 & 2) != 0) {
                str = differentiator.displayText;
            }
            return differentiator.copy(groupType, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GroupType getGroupType() {
            return this.groupType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayText() {
            return this.displayText;
        }

        public final Differentiator copy(GroupType groupType, String displayText) {
            Intrinsics.checkNotNullParameter(groupType, "groupType");
            Intrinsics.checkNotNullParameter(displayText, "displayText");
            return new Differentiator(groupType, displayText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Differentiator)) {
                return false;
            }
            Differentiator differentiator = (Differentiator) other;
            return this.groupType == differentiator.groupType && Intrinsics.areEqual(this.displayText, differentiator.displayText);
        }

        public final String getDisplayText() {
            return this.displayText;
        }

        public final GroupType getGroupType() {
            return this.groupType;
        }

        public int hashCode() {
            return this.displayText.hashCode() + (this.groupType.hashCode() * 31);
        }

        public String toString() {
            return "Differentiator(groupType=" + this.groupType + ", displayText=" + this.displayText + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: GroupDifferentiator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupDifferentiator$None;", "Lcom/amazon/rabbit/android/onroad/data/shipperpickup/GroupDifferentiator;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class None extends GroupDifferentiator {
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    private GroupDifferentiator() {
    }

    public /* synthetic */ GroupDifferentiator(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
