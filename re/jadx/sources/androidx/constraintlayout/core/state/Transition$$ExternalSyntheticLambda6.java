package androidx.constraintlayout.core.state;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import aws.smithy.kotlin.runtime.serde.SdkFieldDescriptor;
import aws.smithy.kotlin.runtime.serde.SdkObjectDescriptor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Transition$$ExternalSyntheticLambda6 implements Interpolator {
    public static long m(Placeable.PlacementScope placementScope, Placeable placeable, Placeable placeable2, long j2) {
        placementScope.handleMotionFrameOfReferencePlacement(placeable);
        return IntOffset.m9637plusqkQi6aY(j2, placeable2.apparentToRealOffset);
    }

    public static SdkObjectDescriptor.Builder m(SdkFieldDescriptor sdkFieldDescriptor, SdkFieldDescriptor sdkFieldDescriptor2) {
        SdkObjectDescriptor.Builder builder = new SdkObjectDescriptor.Builder();
        builder.field(sdkFieldDescriptor);
        builder.field(sdkFieldDescriptor2);
        return builder;
    }

    public static String m(int i2, int i3, String str) {
        return i2 + str + i3;
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f2) {
        return Transition.lambda$getInterpolator$6(f2);
    }
}
