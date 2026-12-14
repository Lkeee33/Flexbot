package com.amazon.rabbit.android.payments.model;

import a.F$$ExternalSyntheticOutline0;
import android.app.Activity;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KYCWorkflowRequest.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/payments/model/KYCWorkflowRequest;", "", "parentActivity", "Landroid/app/Activity;", "fragmentContainerId", "", "requestCode", "<init>", "(Landroid/app/Activity;II)V", "getParentActivity", "()Landroid/app/Activity;", "setParentActivity", "(Landroid/app/Activity;)V", "getFragmentContainerId", "()I", "setFragmentContainerId", "(I)V", "getRequestCode", "setRequestCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class KYCWorkflowRequest {
    private int fragmentContainerId;
    private Activity parentActivity;
    private int requestCode;

    public KYCWorkflowRequest(Activity parentActivity, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parentActivity, "parentActivity");
        this.parentActivity = parentActivity;
        this.fragmentContainerId = i2;
        this.requestCode = i3;
    }

    public /* synthetic */ KYCWorkflowRequest(Activity activity, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public static /* synthetic */ KYCWorkflowRequest copy$default(KYCWorkflowRequest kYCWorkflowRequest, Activity activity, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            activity = kYCWorkflowRequest.parentActivity;
        }
        if ((i4 & 2) != 0) {
            i2 = kYCWorkflowRequest.fragmentContainerId;
        }
        if ((i4 & 4) != 0) {
            i3 = kYCWorkflowRequest.requestCode;
        }
        return kYCWorkflowRequest.copy(activity, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Activity getParentActivity() {
        return this.parentActivity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFragmentContainerId() {
        return this.fragmentContainerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRequestCode() {
        return this.requestCode;
    }

    public final KYCWorkflowRequest copy(Activity parentActivity, int fragmentContainerId, int requestCode) {
        Intrinsics.checkNotNullParameter(parentActivity, "parentActivity");
        return new KYCWorkflowRequest(parentActivity, fragmentContainerId, requestCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KYCWorkflowRequest)) {
            return false;
        }
        KYCWorkflowRequest kYCWorkflowRequest = (KYCWorkflowRequest) other;
        return Intrinsics.areEqual(this.parentActivity, kYCWorkflowRequest.parentActivity) && this.fragmentContainerId == kYCWorkflowRequest.fragmentContainerId && this.requestCode == kYCWorkflowRequest.requestCode;
    }

    public final int getFragmentContainerId() {
        return this.fragmentContainerId;
    }

    public final Activity getParentActivity() {
        return this.parentActivity;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public int hashCode() {
        return Integer.hashCode(this.requestCode) + F$$ExternalSyntheticOutline0.m(this.fragmentContainerId, this.parentActivity.hashCode() * 31, 31);
    }

    public final void setFragmentContainerId(int i2) {
        this.fragmentContainerId = i2;
    }

    public final void setParentActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.parentActivity = activity;
    }

    public final void setRequestCode(int i2) {
        this.requestCode = i2;
    }

    public String toString() {
        Activity activity = this.parentActivity;
        int i2 = this.fragmentContainerId;
        int i3 = this.requestCode;
        StringBuilder sb = new StringBuilder("KYCWorkflowRequest(parentActivity=");
        sb.append(activity);
        sb.append(", fragmentContainerId=");
        sb.append(i2);
        sb.append(", requestCode=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i3, sb);
    }
}
