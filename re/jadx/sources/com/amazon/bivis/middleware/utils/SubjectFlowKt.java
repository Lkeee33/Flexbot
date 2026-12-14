package com.amazon.bivis.middleware.utils;

import androidx.exifinterface.media.ExifInterface;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubjectFlow.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001a#\u0010\u0005\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0007\u001a\u0002H\u0002¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"SubjectFlow", "Lcom/amazon/bivis/middleware/utils/SubjectFlow;", ExifInterface.GPS_DIRECTION_TRUE, "initialValue", "(Ljava/lang/Object;)Lcom/amazon/bivis/middleware/utils/SubjectFlow;", "offerOrThrow", "", "value", "(Lcom/amazon/bivis/middleware/utils/SubjectFlow;Ljava/lang/Object;)V", "BivisAndroidMiddleware_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SubjectFlowKt {
    public static final <T> SubjectFlow<T> SubjectFlow() {
        return new BufferedSubjectFlow();
    }

    public static final <T> SubjectFlow<T> SubjectFlow(T t2) {
        return new BufferedSubjectFlow(t2);
    }

    public static final <T> void offerOrThrow(SubjectFlow<T> subjectFlow, T t2) {
        Intrinsics.checkNotNullParameter(subjectFlow, "<this>");
        if (!subjectFlow.offer(t2)) {
            throw new IllegalStateException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(t2, "offer failed for ", InstructionFileId.DOT).toString());
        }
    }
}
