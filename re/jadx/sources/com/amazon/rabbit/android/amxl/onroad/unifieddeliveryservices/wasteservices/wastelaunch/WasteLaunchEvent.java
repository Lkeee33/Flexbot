package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastelaunch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteLaunchInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent;", "", "<init>", "()V", "ScreenLaunched", "ContinuePressed", "CancelPressed", "HelpOptionClicked", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$CancelPressed;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$ContinuePressed;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$HelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$ScreenLaunched;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteLaunchEvent {

    /* JADX INFO: compiled from: WasteLaunchInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$CancelPressed;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CancelPressed extends WasteLaunchEvent {
        public static final CancelPressed INSTANCE = new CancelPressed();

        private CancelPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteLaunchInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$ContinuePressed;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinuePressed extends WasteLaunchEvent {
        public static final ContinuePressed INSTANCE = new ContinuePressed();

        private ContinuePressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WasteLaunchInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$HelpOptionClicked;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HelpOptionClicked extends WasteLaunchEvent {
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HelpOptionClicked(String tag) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
        }

        public static /* synthetic */ HelpOptionClicked copy$default(HelpOptionClicked helpOptionClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = helpOptionClicked.tag;
            }
            return helpOptionClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final HelpOptionClicked copy(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new HelpOptionClicked(tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HelpOptionClicked) && Intrinsics.areEqual(this.tag, ((HelpOptionClicked) other).tag);
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HelpOptionClicked(tag=", this.tag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteLaunchInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent$ScreenLaunched;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchEvent;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScreenLaunched extends WasteLaunchEvent {
        public static final ScreenLaunched INSTANCE = new ScreenLaunched();

        private ScreenLaunched() {
            super(null);
        }
    }

    private WasteLaunchEvent() {
    }

    public /* synthetic */ WasteLaunchEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
