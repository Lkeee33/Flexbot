package com.amazon.rabbitjj.featureconfigs.whatsnew;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhatsNewConfigManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult;", "", "Content", "NoContent", "Failed", "Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult$Content;", "Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult$Failed;", "Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult$NoContent;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WhatsNewConfigResult {

    /* JADX INFO: compiled from: WhatsNewConfigManager.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult$Content;", "Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult;", "descriptor", "Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewDescriptor;", "<init>", "(Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewDescriptor;)V", "getDescriptor", "()Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewDescriptor;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Content implements WhatsNewConfigResult {
        private final WhatsNewDescriptor descriptor;

        public Content(WhatsNewDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            this.descriptor = descriptor;
        }

        public static /* synthetic */ Content copy$default(Content content, WhatsNewDescriptor whatsNewDescriptor, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                whatsNewDescriptor = content.descriptor;
            }
            return content.copy(whatsNewDescriptor);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WhatsNewDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final Content copy(WhatsNewDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return new Content(descriptor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Content) && Intrinsics.areEqual(this.descriptor, ((Content) other).descriptor);
        }

        public final WhatsNewDescriptor getDescriptor() {
            return this.descriptor;
        }

        public int hashCode() {
            return this.descriptor.hashCode();
        }

        public String toString() {
            return "Content(descriptor=" + this.descriptor + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: WhatsNewConfigManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult$Failed;", "Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed implements WhatsNewConfigResult {
        public static final Failed INSTANCE = new Failed();

        private Failed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Failed);
        }

        public int hashCode() {
            return 505833466;
        }

        public String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: WhatsNewConfigManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult$NoContent;", "Lcom/amazon/rabbitjj/featureconfigs/whatsnew/WhatsNewConfigResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoContent implements WhatsNewConfigResult {
        public static final NoContent INSTANCE = new NoContent();

        private NoContent() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoContent);
        }

        public int hashCode() {
            return 323693211;
        }

        public String toString() {
            return "NoContent";
        }
    }
}
