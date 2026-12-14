package com.amazon.rabbit.dvic.kmp.impl.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.metrics.UiElementValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: UIElement.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement;", "", "key", "", "getKey", "()Ljava/lang/String;", "VsaGrounding", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UIElement {

    /* JADX INFO: compiled from: UIElement.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement;", "CancelButton", "SwitchVehicleButton", "ReturnToStationButton", "GoOffDutyButton", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$CancelButton;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$GoOffDutyButton;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$ReturnToStationButton;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$SwitchVehicleButton;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface VsaGrounding extends UIElement {

        /* JADX INFO: compiled from: UIElement.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$CancelButton;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding;", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class CancelButton implements VsaGrounding {
            public static final int $stable = 0;
            public static final CancelButton INSTANCE = new CancelButton();
            private static final String key = UiElementValues.VSA_GROUNDING_CANCEL_BUTTON;

            private CancelButton() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof CancelButton);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.UIElement
            public String getKey() {
                return key;
            }

            public int hashCode() {
                return 3211311;
            }

            public String toString() {
                return "CancelButton";
            }
        }

        /* JADX INFO: compiled from: UIElement.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$GoOffDutyButton;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding;", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class GoOffDutyButton implements VsaGrounding {
            public static final int $stable = 0;
            public static final GoOffDutyButton INSTANCE = new GoOffDutyButton();
            private static final String key = UiElementValues.VSA_GROUNDING_GO_OFF_DUTY_BUTTON;

            private GoOffDutyButton() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof GoOffDutyButton);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.UIElement
            public String getKey() {
                return key;
            }

            public int hashCode() {
                return 2075921324;
            }

            public String toString() {
                return "GoOffDutyButton";
            }
        }

        /* JADX INFO: compiled from: UIElement.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$ReturnToStationButton;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding;", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ReturnToStationButton implements VsaGrounding {
            public static final int $stable = 0;
            public static final ReturnToStationButton INSTANCE = new ReturnToStationButton();
            private static final String key = UiElementValues.VSA_GROUNDING_RETURN_TO_STATION_BUTTON;

            private ReturnToStationButton() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ReturnToStationButton);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.UIElement
            public String getKey() {
                return key;
            }

            public int hashCode() {
                return 1164116216;
            }

            public String toString() {
                return "ReturnToStationButton";
            }
        }

        /* JADX INFO: compiled from: UIElement.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding$SwitchVehicleButton;", "Lcom/amazon/rabbit/dvic/kmp/impl/metrics/UIElement$VsaGrounding;", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SwitchVehicleButton implements VsaGrounding {
            public static final int $stable = 0;
            public static final SwitchVehicleButton INSTANCE = new SwitchVehicleButton();
            private static final String key = UiElementValues.VSA_GROUNDING_SWITCH_VEHICLE_BUTTON;

            private SwitchVehicleButton() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SwitchVehicleButton);
            }

            @Override // com.amazon.rabbit.dvic.kmp.impl.metrics.UIElement
            public String getKey() {
                return key;
            }

            public int hashCode() {
                return -724760729;
            }

            public String toString() {
                return "SwitchVehicleButton";
            }
        }
    }

    String getKey();
}
