package com.amazon.rabbit.android.presentation.biometrics.sentinel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelEvent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent;", "", "<init>", "()V", "Started", "RequestingPermission", "UIElementClicked", "PublishMetric", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$PublishMetric;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$RequestingPermission;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$Started;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$UIElementClicked;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SentinelEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$PublishMetric;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent;", "rabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;)V", "getRabbitMetric", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PublishMetric extends SentinelEvent {
        public static final int $stable = 8;
        private final RabbitMetric rabbitMetric;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PublishMetric(RabbitMetric rabbitMetric) {
            super(null);
            Intrinsics.checkNotNullParameter(rabbitMetric, "rabbitMetric");
            this.rabbitMetric = rabbitMetric;
        }

        public static /* synthetic */ PublishMetric copy$default(PublishMetric publishMetric, RabbitMetric rabbitMetric, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rabbitMetric = publishMetric.rabbitMetric;
            }
            return publishMetric.copy(rabbitMetric);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RabbitMetric getRabbitMetric() {
            return this.rabbitMetric;
        }

        public final PublishMetric copy(RabbitMetric rabbitMetric) {
            Intrinsics.checkNotNullParameter(rabbitMetric, "rabbitMetric");
            return new PublishMetric(rabbitMetric);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PublishMetric) && Intrinsics.areEqual(this.rabbitMetric, ((PublishMetric) other).rabbitMetric);
        }

        public final RabbitMetric getRabbitMetric() {
            return this.rabbitMetric;
        }

        public int hashCode() {
            return this.rabbitMetric.hashCode();
        }

        public String toString() {
            return "PublishMetric(rabbitMetric=" + this.rabbitMetric + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$RequestingPermission;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RequestingPermission extends SentinelEvent {
        public static final int $stable = 0;
        public static final RequestingPermission INSTANCE = new RequestingPermission();

        private RequestingPermission() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$Started;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Started extends SentinelEvent {
        public static final int $stable = 0;
        public static final Started INSTANCE = new Started();

        private Started() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$UIElementClicked;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent;", "uiElement", "", "count", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getUiElement", "()Ljava/lang/String;", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/SentinelEvent$UIElementClicked;", "equals", "", "other", "", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UIElementClicked extends SentinelEvent {
        public static final int $stable = 0;
        private final Integer count;
        private final String uiElement;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UIElementClicked(String uiElement, Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(uiElement, "uiElement");
            this.uiElement = uiElement;
            this.count = num;
        }

        public /* synthetic */ UIElementClicked(String str, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : num);
        }

        public static /* synthetic */ UIElementClicked copy$default(UIElementClicked uIElementClicked, String str, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = uIElementClicked.uiElement;
            }
            if ((i2 & 2) != 0) {
                num = uIElementClicked.count;
            }
            return uIElementClicked.copy(str, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUiElement() {
            return this.uiElement;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCount() {
            return this.count;
        }

        public final UIElementClicked copy(String uiElement, Integer count) {
            Intrinsics.checkNotNullParameter(uiElement, "uiElement");
            return new UIElementClicked(uiElement, count);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIElementClicked)) {
                return false;
            }
            UIElementClicked uIElementClicked = (UIElementClicked) other;
            return Intrinsics.areEqual(this.uiElement, uIElementClicked.uiElement) && Intrinsics.areEqual(this.count, uIElementClicked.count);
        }

        public final Integer getCount() {
            return this.count;
        }

        public final String getUiElement() {
            return this.uiElement;
        }

        public int hashCode() {
            int iHashCode = this.uiElement.hashCode() * 31;
            Integer num = this.count;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "UIElementClicked(uiElement=" + this.uiElement + ", count=" + this.count + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SentinelEvent() {
    }

    public /* synthetic */ SentinelEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
