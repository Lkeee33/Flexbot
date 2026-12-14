package com.scandit.datacapture.core.internal.module.serialization;

import com.scandit.datacapture.core.internal.sdk.area.NativeNoLocationSelection;
import com.scandit.datacapture.core.internal.sdk.area.NativeRadiusLocationSelection;
import com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeLocationSelectionDeserializerHelper {
    public abstract NativeNoLocationSelection createNoLocationSelection();

    public abstract NativeRadiusLocationSelection createRadiusLocationSelection();

    public abstract NativeRectangularLocationSelection createRectangularLocationSelection();
}
