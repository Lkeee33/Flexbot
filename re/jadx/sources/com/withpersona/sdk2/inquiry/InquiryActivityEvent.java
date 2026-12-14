package com.withpersona.sdk2.inquiry;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InquiryActivityBroadcastManager.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/InquiryActivityEvent;", "", "CancelInquiry", "Lcom/withpersona/sdk2/inquiry/InquiryActivityEvent$CancelInquiry;", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface InquiryActivityEvent {

    /* JADX INFO: compiled from: InquiryActivityBroadcastManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/withpersona/sdk2/inquiry/InquiryActivityEvent$CancelInquiry;", "Lcom/withpersona/sdk2/inquiry/InquiryActivityEvent;", "skipBackendCall", "", "<init>", "(Z)V", "getSkipBackendCall", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CancelInquiry implements InquiryActivityEvent {
        private final boolean skipBackendCall;

        public CancelInquiry() {
            this(false, 1, null);
        }

        public CancelInquiry(boolean z2) {
            this.skipBackendCall = z2;
        }

        public /* synthetic */ CancelInquiry(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z2);
        }

        public static /* synthetic */ CancelInquiry copy$default(CancelInquiry cancelInquiry, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = cancelInquiry.skipBackendCall;
            }
            return cancelInquiry.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSkipBackendCall() {
            return this.skipBackendCall;
        }

        public final CancelInquiry copy(boolean skipBackendCall) {
            return new CancelInquiry(skipBackendCall);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelInquiry) && this.skipBackendCall == ((CancelInquiry) other).skipBackendCall;
        }

        public final boolean getSkipBackendCall() {
            return this.skipBackendCall;
        }

        public int hashCode() {
            return Boolean.hashCode(this.skipBackendCall);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("CancelInquiry(skipBackendCall=", CrashDetailKeys.CLOSED_PARENTHESIS, this.skipBackendCall);
        }
    }
}
