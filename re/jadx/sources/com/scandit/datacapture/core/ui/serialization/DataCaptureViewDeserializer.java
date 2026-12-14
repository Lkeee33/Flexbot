package com.scandit.datacapture.core.ui.serialization;

import androidx.annotation.Keep;
import com.scandit.datacapture.core.capture.serialization.DataCaptureModeDeserializer;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/scandit/datacapture/core/ui/serialization/DataCaptureViewDeserializer;", "", "", "Lcom/scandit/datacapture/core/capture/serialization/DataCaptureModeDeserializer;", "modeDeserializers", "Ljava/util/List;", "com/scandit/datacapture/core/ui/serialization/a", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class DataCaptureViewDeserializer {

    @Keep
    private final List<DataCaptureModeDeserializer> modeDeserializers;
}
