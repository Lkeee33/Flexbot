package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.MotionReferencePlacementDelegate;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda6;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J5\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nH$¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\r\u0010\u0012R$\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R*\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001b8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010#\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\"8\u0004@DX\u0084\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R$\u0010&\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001fR\u0014\u0010)\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0018R\u0014\u0010+\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0018¨\u0006-"}, d2 = {"Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measured;", "<init>", "()V", "", "onMeasuredSizeChanged", "Landroidx/compose/ui/unit/IntOffset;", ViewProps.POSITION, "", ViewProps.Z_INDEX, "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "layerBlock", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "placeAt", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", SandboxScenarioBroadcastReceiver.EXTRA_LAYER, "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "", "value", "width", "I", "getWidth", "()I", "height", "getHeight", "Landroidx/compose/ui/unit/IntSize;", "measuredSize", "J", "getMeasuredSize-YbymL2g", "()J", "setMeasuredSize-ozmzZPI", "(J)V", "Landroidx/compose/ui/unit/Constraints;", "measurementConstraints", "getMeasurementConstraints-msEJaDk", "setMeasurementConstraints-BRTryo0", "apparentToRealOffset", "getApparentToRealOffset-nOcc-ac", "getMeasuredWidth", "measuredWidth", "getMeasuredHeight", "measuredHeight", "PlacementScope", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Placeable implements Measured {
    public static final int $stable = 8;
    private int height;
    private long measuredSize;
    private int width;
    private long measurementConstraints = PlaceableKt.DefaultConstraints;
    private long apparentToRealOffset = IntOffset.INSTANCE.m9644getZeronOccac();

    /* JADX INFO: compiled from: Placeable.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0010\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\u00020\r*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0014J+\u0010\u0015\u001a\u00020\r*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0015\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u000fJ9\u0010\u001c\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\r*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010\u001e\u001a\u00020\r*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b\u001e\u0010\u001dJ9\u0010\u001e\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b\u001f\u0010\u001bJ3\u0010\u001e\u001a\u00020\r*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\"J+\u0010\u001e\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010#J3\u0010\u001c\u001a\u00020\r*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\"J+\u0010\u001c\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010#J<\u0010%\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0016\b\b\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0017H\u0080\b¢\u0006\u0004\b$\u0010\u001bJ,\u0010%\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0080\b¢\u0006\u0004\b$\u0010&J<\u0010(\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0016\b\b\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0017H\u0080\b¢\u0006\u0004\b'\u0010\u001bJ,\u0010(\u001a\u00020\r*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0080\b¢\u0006\u0004\b'\u0010&J!\u0010*\u001a\u00020\r2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\u0017¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\u00020\r*\u00020\tH\u0002¢\u0006\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00103\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00102R\u0014\u00108\u001a\u00020\u00118$X¤\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098$X¤\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0016\u0010@\u001a\u0004\u0018\u00010=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/unit/Density;", "<init>", "()V", "Landroidx/compose/ui/layout/Ruler;", "", "defaultValue", "current", "(Landroidx/compose/ui/layout/Ruler;F)F", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/unit/IntOffset;", ViewProps.POSITION, ViewProps.Z_INDEX, "", "placeRelative-70tqf50", "(Landroidx/compose/ui/layout/Placeable;JF)V", "placeRelative", "", "x", "y", "(Landroidx/compose/ui/layout/Placeable;IIF)V", "place", "place-70tqf50", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "layerBlock", "placeRelativeWithLayer-aW-9-wM", "(Landroidx/compose/ui/layout/Placeable;JFLkotlin/jvm/functions/Function1;)V", "placeRelativeWithLayer", "(Landroidx/compose/ui/layout/Placeable;IIFLkotlin/jvm/functions/Function1;)V", "placeWithLayer", "placeWithLayer-aW-9-wM", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", SandboxScenarioBroadcastReceiver.EXTRA_LAYER, "(Landroidx/compose/ui/layout/Placeable;IILandroidx/compose/ui/graphics/layer/GraphicsLayer;F)V", "(Landroidx/compose/ui/layout/Placeable;JLandroidx/compose/ui/graphics/layer/GraphicsLayer;F)V", "placeAutoMirrored-aW-9-wM$ui", "placeAutoMirrored", "(Landroidx/compose/ui/layout/Placeable;JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "placeApparentToRealOffset-aW-9-wM$ui", "placeApparentToRealOffset", "block", "withMotionFrameOfReferencePlacement", "(Lkotlin/jvm/functions/Function1;)V", "handleMotionFrameOfReferencePlacement", "(Landroidx/compose/ui/layout/Placeable;)V", "", "motionFrameOfReferencePlacement", "Z", "getDensity", "()F", "density", "getFontScale", "fontScale", "getParentWidth", "()I", "parentWidth", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "parentLayoutDirection", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "coordinates", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PlacementScopeMarker
    public static abstract class PlacementScope implements Density {
        public static final int $stable = 0;
        private boolean motionFrameOfReferencePlacement;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public final void handleMotionFrameOfReferencePlacement(Placeable placeable) {
            if (placeable instanceof MotionReferencePlacementDelegate) {
                ((MotionReferencePlacementDelegate) placeable).updatePlacedUnderMotionFrameOfReference(this.motionFrameOfReferencePlacement);
            }
        }

        public static /* synthetic */ void place$default(PlacementScope placementScope, Placeable placeable, int i2, int i3, float f2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
            }
            if ((i4 & 4) != 0) {
                f2 = 0.0f;
            }
            placementScope.place(placeable, i2, i3, f2);
        }

        /* JADX INFO: renamed from: place-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m8147place70tqf50$default(PlacementScope placementScope, Placeable placeable, long j2, float f2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
            }
            if ((i2 & 2) != 0) {
                f2 = 0.0f;
            }
            placementScope.m8153place70tqf50(placeable, j2, f2);
        }

        public static /* synthetic */ void placeRelative$default(PlacementScope placementScope, Placeable placeable, int i2, int i3, float f2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
            }
            if ((i4 & 4) != 0) {
                f2 = 0.0f;
            }
            placementScope.placeRelative(placeable, i2, i3, f2);
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m8148placeRelative70tqf50$default(PlacementScope placementScope, Placeable placeable, long j2, float f2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative-70tqf50");
            }
            if ((i2 & 2) != 0) {
                f2 = 0.0f;
            }
            placementScope.m8158placeRelative70tqf50(placeable, j2, f2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i2, int i3, float f2, Function1 function1, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i4 & 4) != 0) {
                f2 = 0.0f;
            }
            float f3 = f2;
            if ((i4 & 8) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeRelativeWithLayer(placeable, i2, i3, f3, (Function1<? super GraphicsLayerScope, Unit>) function1);
        }

        public static /* synthetic */ void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i2, int i3, GraphicsLayer graphicsLayer, float f2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
            }
            if ((i4 & 8) != 0) {
                f2 = 0.0f;
            }
            placementScope.placeRelativeWithLayer(placeable, i2, i3, graphicsLayer, f2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m8149placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j2, float f2, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i2 & 2) != 0) {
                f2 = 0.0f;
            }
            float f3 = f2;
            if ((i2 & 4) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m8159placeRelativeWithLayeraW9wM(placeable, j2, f3, (Function1<? super GraphicsLayerScope, Unit>) function1);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m8150placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j2, GraphicsLayer graphicsLayer, float f2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
            }
            if ((i2 & 4) != 0) {
                f2 = 0.0f;
            }
            placementScope.m8160placeRelativeWithLayeraW9wM(placeable, j2, graphicsLayer, f2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i2, int i3, float f2, Function1 function1, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i4 & 4) != 0) {
                f2 = 0.0f;
            }
            float f3 = f2;
            if ((i4 & 8) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.placeWithLayer(placeable, i2, i3, f3, (Function1<? super GraphicsLayerScope, Unit>) function1);
        }

        public static /* synthetic */ void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i2, int i3, GraphicsLayer graphicsLayer, float f2, int i4, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
            }
            if ((i4 & 8) != 0) {
                f2 = 0.0f;
            }
            placementScope.placeWithLayer(placeable, i2, i3, graphicsLayer, f2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m8151placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j2, float f2, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i2 & 2) != 0) {
                f2 = 0.0f;
            }
            float f3 = f2;
            if ((i2 & 4) != 0) {
                function1 = PlaceableKt.DefaultLayerBlock;
            }
            placementScope.m8161placeWithLayeraW9wM(placeable, j2, f3, (Function1<? super GraphicsLayerScope, Unit>) function1);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m8152placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j2, GraphicsLayer graphicsLayer, float f2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
            }
            if ((i2 & 4) != 0) {
                f2 = 0.0f;
            }
            placementScope.m8162placeWithLayeraW9wM(placeable, j2, graphicsLayer, f2);
        }

        public float current(Ruler ruler, float f2) {
            return f2;
        }

        public LayoutCoordinates getCoordinates() {
            return null;
        }

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
            return 1.0f;
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
            return 1.0f;
        }

        public abstract LayoutDirection getParentLayoutDirection();

        public abstract int getParentWidth();

        public final void place(Placeable placeable, int i2, int i3, float f2) {
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) i3) & 4294967295L) | (((long) i2) << 32))), f2, (Function1<? super GraphicsLayerScope, Unit>) null);
        }

        /* JADX INFO: renamed from: place-70tqf50, reason: not valid java name */
        public final void m8153place70tqf50(Placeable placeable, long j2, float f2) {
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, (Function1<? super GraphicsLayerScope, Unit>) null);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui, reason: not valid java name */
        public final void m8154placeApparentToRealOffsetaW9wM$ui(Placeable placeable, long j2, float f2, GraphicsLayer graphicsLayer) {
            placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, graphicsLayer);
        }

        /* JADX INFO: renamed from: placeApparentToRealOffset-aW-9-wM$ui, reason: not valid java name */
        public final void m8155placeApparentToRealOffsetaW9wM$ui(Placeable placeable, long j2, float f2, Function1<? super GraphicsLayerScope, Unit> function1) {
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, function1);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui, reason: not valid java name */
        public final void m8156placeAutoMirroredaW9wM$ui(Placeable placeable, long j2, float f2, GraphicsLayer graphicsLayer) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, graphicsLayer);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(j2);
            placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) IntOffset.m9634getYimpl(j2)) & 4294967295L) | (((long) parentWidth) << 32))), f2, graphicsLayer);
        }

        /* JADX INFO: renamed from: placeAutoMirrored-aW-9-wM$ui, reason: not valid java name */
        public final void m8157placeAutoMirroredaW9wM$ui(Placeable placeable, long j2, float f2, Function1<? super GraphicsLayerScope, Unit> function1) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, function1);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(j2);
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) IntOffset.m9634getYimpl(j2)) & 4294967295L) | (((long) parentWidth) << 32))), f2, function1);
        }

        public final void placeRelative(Placeable placeable, int i2, int i3, float f2) {
            long jM9627constructorimpl = IntOffset.m9627constructorimpl((((long) i2) << 32) | (((long) i3) & 4294967295L));
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, jM9627constructorimpl), f2, (Function1<? super GraphicsLayerScope, Unit>) null);
            } else {
                placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) ((getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(jM9627constructorimpl))) << 32) | (((long) IntOffset.m9634getYimpl(jM9627constructorimpl)) & 4294967295L))), f2, (Function1<? super GraphicsLayerScope, Unit>) null);
            }
        }

        /* JADX INFO: renamed from: placeRelative-70tqf50, reason: not valid java name */
        public final void m8158placeRelative70tqf50(Placeable placeable, long j2, float f2) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, (Function1<? super GraphicsLayerScope, Unit>) null);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(j2);
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) IntOffset.m9634getYimpl(j2)) & 4294967295L) | (((long) parentWidth) << 32))), f2, (Function1<? super GraphicsLayerScope, Unit>) null);
        }

        public final void placeRelativeWithLayer(Placeable placeable, int i2, int i3, float f2, Function1<? super GraphicsLayerScope, Unit> function1) {
            long jM9627constructorimpl = IntOffset.m9627constructorimpl((((long) i2) << 32) | (((long) i3) & 4294967295L));
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, jM9627constructorimpl), f2, function1);
            } else {
                placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) ((getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(jM9627constructorimpl))) << 32) | (((long) IntOffset.m9634getYimpl(jM9627constructorimpl)) & 4294967295L))), f2, function1);
            }
        }

        public final void placeRelativeWithLayer(Placeable placeable, int i2, int i3, GraphicsLayer graphicsLayer, float f2) {
            long jM9627constructorimpl = IntOffset.m9627constructorimpl((((long) i2) << 32) | (((long) i3) & 4294967295L));
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, jM9627constructorimpl), f2, graphicsLayer);
            } else {
                placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) ((getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(jM9627constructorimpl))) << 32) | (((long) IntOffset.m9634getYimpl(jM9627constructorimpl)) & 4294967295L))), f2, graphicsLayer);
            }
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m8159placeRelativeWithLayeraW9wM(Placeable placeable, long j2, float f2, Function1<? super GraphicsLayerScope, Unit> function1) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, function1);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(j2);
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) IntOffset.m9634getYimpl(j2)) & 4294967295L) | (((long) parentWidth) << 32))), f2, function1);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m8160placeRelativeWithLayeraW9wM(Placeable placeable, long j2, GraphicsLayer graphicsLayer, float f2) {
            if (getParentLayoutDirection() == LayoutDirection.Ltr || getParentWidth() == 0) {
                placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, graphicsLayer);
                return;
            }
            int parentWidth = (getParentWidth() - placeable.getWidth()) - IntOffset.m9633getXimpl(j2);
            placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) IntOffset.m9634getYimpl(j2)) & 4294967295L) | (((long) parentWidth) << 32))), f2, graphicsLayer);
        }

        public final void placeWithLayer(Placeable placeable, int i2, int i3, float f2, Function1<? super GraphicsLayerScope, Unit> function1) {
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) i3) & 4294967295L) | (((long) i2) << 32))), f2, function1);
        }

        public final void placeWithLayer(Placeable placeable, int i2, int i3, GraphicsLayer graphicsLayer, float f2) {
            placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, IntOffset.m9627constructorimpl((((long) i3) & 4294967295L) | (((long) i2) << 32))), f2, graphicsLayer);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m8161placeWithLayeraW9wM(Placeable placeable, long j2, float f2, Function1<? super GraphicsLayerScope, Unit> function1) {
            placeable.mo8082placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, function1);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public final void m8162placeWithLayeraW9wM(Placeable placeable, long j2, GraphicsLayer graphicsLayer, float f2) {
            placeable.mo8144placeAtf8xVGno(Transition$$ExternalSyntheticLambda6.m(this, placeable, placeable, j2), f2, graphicsLayer);
        }

        public final void withMotionFrameOfReferencePlacement(Function1<? super PlacementScope, Unit> block) {
            this.motionFrameOfReferencePlacement = true;
            block.invoke(this);
            this.motionFrameOfReferencePlacement = false;
        }
    }

    public Placeable() {
        long j2 = 0;
        this.measuredSize = IntSize.m9671constructorimpl((j2 & 4294967295L) | (j2 << 32));
    }

    private final void onMeasuredSizeChanged() {
        this.width = RangesKt___RangesKt.coerceIn((int) (this.measuredSize >> 32), Constraints.m9460getMinWidthimpl(this.measurementConstraints), Constraints.m9458getMaxWidthimpl(this.measurementConstraints));
        int iCoerceIn = RangesKt___RangesKt.coerceIn((int) (this.measuredSize & 4294967295L), Constraints.m9459getMinHeightimpl(this.measurementConstraints), Constraints.m9457getMaxHeightimpl(this.measurementConstraints));
        this.height = iCoerceIn;
        int i2 = this.width;
        long j2 = this.measuredSize;
        this.apparentToRealOffset = IntOffset.m9627constructorimpl((((long) ((i2 - ((int) (j2 >> 32))) / 2)) << 32) | (4294967295L & ((long) ((iCoerceIn - ((int) (j2 & 4294967295L))) / 2))));
    }

    /* JADX INFO: renamed from: getApparentToRealOffset-nOcc-ac, reason: not valid java name and from getter */
    public final long getApparentToRealOffset() {
        return this.apparentToRealOffset;
    }

    public final int getHeight() {
        return this.height;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredHeight() {
        return (int) (this.measuredSize & 4294967295L);
    }

    /* JADX INFO: renamed from: getMeasuredSize-YbymL2g, reason: not valid java name and from getter */
    public final long getMeasuredSize() {
        return this.measuredSize;
    }

    @Override // androidx.compose.ui.layout.Measured
    public int getMeasuredWidth() {
        return (int) (this.measuredSize >> 32);
    }

    /* JADX INFO: renamed from: getMeasurementConstraints-msEJaDk, reason: not valid java name and from getter */
    public final long getMeasurementConstraints() {
        return this.measurementConstraints;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno, reason: not valid java name */
    public void mo8144placeAtf8xVGno(long position, float zIndex, GraphicsLayer layer) {
        mo8082placeAtf8xVGno(position, zIndex, (Function1<? super GraphicsLayerScope, Unit>) null);
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public abstract void mo8082placeAtf8xVGno(long position, float zIndex, Function1<? super GraphicsLayerScope, Unit> layerBlock);

    /* JADX INFO: renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    public final void m8145setMeasuredSizeozmzZPI(long j2) {
        if (IntSize.m9674equalsimpl0(this.measuredSize, j2)) {
            return;
        }
        this.measuredSize = j2;
        onMeasuredSizeChanged();
    }

    /* JADX INFO: renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    public final void m8146setMeasurementConstraintsBRTryo0(long j2) {
        if (Constraints.m9451equalsimpl0(this.measurementConstraints, j2)) {
            return;
        }
        this.measurementConstraints = j2;
        onMeasuredSizeChanged();
    }
}
