package com.amazon.rabbit.android.raus;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda6;
import com.amazonaws.services.s3.model.InstructionFileId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssetReader.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSimpleString", "", "Lcom/amazon/rabbit/android/raus/CompleteVersion;", "RabbitAssetsUpdateService-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AssetReaderKt {
    public static final String toSimpleString(CompleteVersion completeVersion) {
        Intrinsics.checkNotNullParameter(completeVersion, "<this>");
        return Transition$$ExternalSyntheticLambda6.m(completeVersion.getMajor(), completeVersion.getMinor(), InstructionFileId.DOT);
    }
}
