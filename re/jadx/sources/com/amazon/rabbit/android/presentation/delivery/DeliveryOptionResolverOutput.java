package com.amazon.rabbit.android.presentation.delivery;

import a.B$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.data.disposition.DeliveryOption;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryOptionResolverBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007HÆ\u0003JA\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/DeliveryOptionResolverOutput;", "", "deliveryOptions", "", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/DeliveryOption;", "preferredDeliveryOptions", "trToPreferredDeliveryMap", "", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "getDeliveryOptions", "()Ljava/util/List;", "getPreferredDeliveryOptions", "getTrToPreferredDeliveryMap", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryOptionResolverOutput {
    public static final int $stable = 8;
    private final List<DeliveryOption> deliveryOptions;
    private final List<DeliveryOption> preferredDeliveryOptions;
    private final Map<String, DeliveryOption> trToPreferredDeliveryMap;

    /* JADX WARN: Multi-variable type inference failed */
    public DeliveryOptionResolverOutput(List<? extends DeliveryOption> deliveryOptions, List<? extends DeliveryOption> preferredDeliveryOptions, Map<String, ? extends DeliveryOption> map) {
        Intrinsics.checkNotNullParameter(deliveryOptions, "deliveryOptions");
        Intrinsics.checkNotNullParameter(preferredDeliveryOptions, "preferredDeliveryOptions");
        this.deliveryOptions = deliveryOptions;
        this.preferredDeliveryOptions = preferredDeliveryOptions;
        this.trToPreferredDeliveryMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryOptionResolverOutput copy$default(DeliveryOptionResolverOutput deliveryOptionResolverOutput, List list, List list2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = deliveryOptionResolverOutput.deliveryOptions;
        }
        if ((i2 & 2) != 0) {
            list2 = deliveryOptionResolverOutput.preferredDeliveryOptions;
        }
        if ((i2 & 4) != 0) {
            map = deliveryOptionResolverOutput.trToPreferredDeliveryMap;
        }
        return deliveryOptionResolverOutput.copy(list, list2, map);
    }

    public final List<DeliveryOption> component1() {
        return this.deliveryOptions;
    }

    public final List<DeliveryOption> component2() {
        return this.preferredDeliveryOptions;
    }

    public final Map<String, DeliveryOption> component3() {
        return this.trToPreferredDeliveryMap;
    }

    public final DeliveryOptionResolverOutput copy(List<? extends DeliveryOption> deliveryOptions, List<? extends DeliveryOption> preferredDeliveryOptions, Map<String, ? extends DeliveryOption> trToPreferredDeliveryMap) {
        Intrinsics.checkNotNullParameter(deliveryOptions, "deliveryOptions");
        Intrinsics.checkNotNullParameter(preferredDeliveryOptions, "preferredDeliveryOptions");
        return new DeliveryOptionResolverOutput(deliveryOptions, preferredDeliveryOptions, trToPreferredDeliveryMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryOptionResolverOutput)) {
            return false;
        }
        DeliveryOptionResolverOutput deliveryOptionResolverOutput = (DeliveryOptionResolverOutput) other;
        return Intrinsics.areEqual(this.deliveryOptions, deliveryOptionResolverOutput.deliveryOptions) && Intrinsics.areEqual(this.preferredDeliveryOptions, deliveryOptionResolverOutput.preferredDeliveryOptions) && Intrinsics.areEqual(this.trToPreferredDeliveryMap, deliveryOptionResolverOutput.trToPreferredDeliveryMap);
    }

    public final List<DeliveryOption> getDeliveryOptions() {
        return this.deliveryOptions;
    }

    public final List<DeliveryOption> getPreferredDeliveryOptions() {
        return this.preferredDeliveryOptions;
    }

    public final Map<String, DeliveryOption> getTrToPreferredDeliveryMap() {
        return this.trToPreferredDeliveryMap;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m(this.deliveryOptions.hashCode() * 31, 31, this.preferredDeliveryOptions);
        Map<String, DeliveryOption> map = this.trToPreferredDeliveryMap;
        return iM + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.trToPreferredDeliveryMap, CompositionImpl$$ExternalSyntheticOutline0.m("DeliveryOptionResolverOutput(deliveryOptions=", ", preferredDeliveryOptions=", ", trToPreferredDeliveryMap=", this.deliveryOptions, this.preferredDeliveryOptions));
    }
}
