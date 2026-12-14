package com.amazon.maps.engagement.utils;

import com.amazon.rabbit.android.presentation.debug.DebugOptionsActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ExpandableMapUtils$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ ExpandableMapUtils$$ExternalSyntheticLambda0(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                return ExpandableMapUtils.extractFeedbackPositionFromExpandableMapMetadata$lambda$0$0(str);
            default:
                return DebugOptionsActivity.onDumpHeap$lambda$0(str);
        }
    }
}
