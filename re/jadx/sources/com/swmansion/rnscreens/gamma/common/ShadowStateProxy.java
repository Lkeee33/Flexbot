package com.swmansion.rnscreens.gamma.common;

import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShadowStateProxy.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/swmansion/rnscreens/gamma/common/ShadowStateProxy;", "", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShadowStateProxy {
    private static final float DELTA = 0.1f;
    public final boolean includesFrameSize;
    public float lastContentOffsetXInDp;
    public float lastContentOffsetYInDp;
    public float lastFrameHeightInDp;
    public float lastFrameWidthInDp;
    public StateWrapper stateWrapper;

    public ShadowStateProxy() {
        this(true);
    }

    public ShadowStateProxy(boolean z2) {
        this.includesFrameSize = z2;
    }

    public static /* synthetic */ void updateStateIfNeeded$default(ShadowStateProxy shadowStateProxy, Integer num, Integer num2, Integer num3, Integer num4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        if ((i2 & 2) != 0) {
            num2 = null;
        }
        if ((i2 & 4) != 0) {
            num3 = null;
        }
        if ((i2 & 8) != 0) {
            num4 = null;
        }
        shadowStateProxy.updateStateIfNeeded(num, num2, num3, num4);
    }

    public final void updateStateIfNeeded(Integer num, Integer num2, Integer num3, Integer num4) {
        float dIPFromPixel = num != null ? PixelUtil.toDIPFromPixel(num.intValue()) : this.lastFrameWidthInDp;
        float dIPFromPixel2 = num2 != null ? PixelUtil.toDIPFromPixel(num2.intValue()) : this.lastFrameHeightInDp;
        float dIPFromPixel3 = num3 != null ? PixelUtil.toDIPFromPixel(num3.intValue()) : this.lastContentOffsetXInDp;
        float dIPFromPixel4 = num4 != null ? PixelUtil.toDIPFromPixel(num4.intValue()) : this.lastContentOffsetYInDp;
        if (Math.abs(this.lastFrameWidthInDp - dIPFromPixel) >= 0.1f || Math.abs(this.lastFrameHeightInDp - dIPFromPixel2) >= 0.1f || Math.abs(this.lastContentOffsetXInDp - dIPFromPixel3) >= 0.1f || Math.abs(this.lastContentOffsetYInDp - dIPFromPixel4) >= 0.1f) {
            this.lastFrameWidthInDp = dIPFromPixel;
            this.lastFrameHeightInDp = dIPFromPixel2;
            this.lastContentOffsetXInDp = dIPFromPixel3;
            this.lastContentOffsetYInDp = dIPFromPixel4;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            if (this.includesFrameSize) {
                writableNativeMap.putDouble("frameWidth", dIPFromPixel);
                writableNativeMap.putDouble("frameHeight", dIPFromPixel2);
            }
            writableNativeMap.putDouble("contentOffsetX", dIPFromPixel3);
            writableNativeMap.putDouble("contentOffsetY", dIPFromPixel4);
            StateWrapper stateWrapper = this.stateWrapper;
            if (stateWrapper != null) {
                stateWrapper.updateState(writableNativeMap);
            }
        }
    }
}
