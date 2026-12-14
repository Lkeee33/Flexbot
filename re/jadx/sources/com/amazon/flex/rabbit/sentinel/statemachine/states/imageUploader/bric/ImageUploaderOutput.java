package com.amazon.flex.rabbit.sentinel.statemachine.states.imageUploader.bric;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.logging.util.LogConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageUploaderContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/imageUploader/bric/ImageUploaderOutput;", "", "resultType", "Lcom/amazon/flex/rabbit/sentinel/statemachine/states/imageUploader/bric/ResultType;", "workflowType", "", LogConstants.UPLOAD_SUCCESS, "", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/statemachine/states/imageUploader/bric/ResultType;Ljava/lang/String;Z)V", "getResultType", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/states/imageUploader/bric/ResultType;", "getWorkflowType", "()Ljava/lang/String;", "getUploadSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ImageUploaderOutput {
    public static final int $stable = 0;
    private final ResultType resultType;
    private final boolean uploadSuccess;
    private final String workflowType;

    public ImageUploaderOutput(ResultType resultType, String workflowType, boolean z2) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.resultType = resultType;
        this.workflowType = workflowType;
        this.uploadSuccess = z2;
    }

    public static /* synthetic */ ImageUploaderOutput copy$default(ImageUploaderOutput imageUploaderOutput, ResultType resultType, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            resultType = imageUploaderOutput.resultType;
        }
        if ((i2 & 2) != 0) {
            str = imageUploaderOutput.workflowType;
        }
        if ((i2 & 4) != 0) {
            z2 = imageUploaderOutput.uploadSuccess;
        }
        return imageUploaderOutput.copy(resultType, str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultType getResultType() {
        return this.resultType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUploadSuccess() {
        return this.uploadSuccess;
    }

    public final ImageUploaderOutput copy(ResultType resultType, String workflowType, boolean uploadSuccess) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new ImageUploaderOutput(resultType, workflowType, uploadSuccess);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageUploaderOutput)) {
            return false;
        }
        ImageUploaderOutput imageUploaderOutput = (ImageUploaderOutput) other;
        return this.resultType == imageUploaderOutput.resultType && Intrinsics.areEqual(this.workflowType, imageUploaderOutput.workflowType) && this.uploadSuccess == imageUploaderOutput.uploadSuccess;
    }

    public final ResultType getResultType() {
        return this.resultType;
    }

    public final boolean getUploadSuccess() {
        return this.uploadSuccess;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.uploadSuccess) + c$$ExternalSyntheticOutline0.m(this.resultType.hashCode() * 31, 31, this.workflowType);
    }

    public String toString() {
        ResultType resultType = this.resultType;
        String str = this.workflowType;
        boolean z2 = this.uploadSuccess;
        StringBuilder sb = new StringBuilder("ImageUploaderOutput(resultType=");
        sb.append(resultType);
        sb.append(", workflowType=");
        sb.append(str);
        sb.append(", uploadSuccess=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
