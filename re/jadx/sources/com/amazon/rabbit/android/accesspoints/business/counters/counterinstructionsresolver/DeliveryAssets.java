package com.amazon.rabbit.android.accesspoints.business.counters.counterinstructionsresolver;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CounterInstructionsResolverTask.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/counters/counterinstructionsresolver/DeliveryAssets;", "", "image", "", "instructions", "", "Lcom/amazon/rabbit/android/accesspoints/business/counters/counterinstructionsresolver/InstructionLine;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getImage", "()Ljava/lang/String;", "getInstructions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryAssets {
    private final String image;
    private final List<InstructionLine> instructions;

    public DeliveryAssets(String image, List<InstructionLine> instructions) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        this.image = image;
        this.instructions = instructions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryAssets copy$default(DeliveryAssets deliveryAssets, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryAssets.image;
        }
        if ((i2 & 2) != 0) {
            list = deliveryAssets.instructions;
        }
        return deliveryAssets.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    public final List<InstructionLine> component2() {
        return this.instructions;
    }

    public final DeliveryAssets copy(String image, List<InstructionLine> instructions) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        return new DeliveryAssets(image, instructions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryAssets)) {
            return false;
        }
        DeliveryAssets deliveryAssets = (DeliveryAssets) other;
        return Intrinsics.areEqual(this.image, deliveryAssets.image) && Intrinsics.areEqual(this.instructions, deliveryAssets.instructions);
    }

    public final String getImage() {
        return this.image;
    }

    public final List<InstructionLine> getInstructions() {
        return this.instructions;
    }

    public int hashCode() {
        return this.instructions.hashCode() + (this.image.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("DeliveryAssets(image=", this.image, ", instructions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.instructions);
    }
}
