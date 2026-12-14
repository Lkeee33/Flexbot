package com.amazon.rabbit.android.presentation.capturesignature;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureViewState;", "", "<init>", "()V", "Signing", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureViewState$Signing;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CaptureSignatureViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CaptureSignatureInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureViewState$Signing;", "Lcom/amazon/rabbit/android/presentation/capturesignature/CaptureSignatureViewState;", "title", "", "recipientName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getRecipientName$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Signing extends CaptureSignatureViewState {
        public static final int $stable = 0;
        private final String recipientName;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Signing(String title, String recipientName) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(recipientName, "recipientName");
            this.title = title;
            this.recipientName = recipientName;
        }

        public static /* synthetic */ Signing copy$default(Signing signing, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = signing.title;
            }
            if ((i2 & 2) != 0) {
                str2 = signing.recipientName;
            }
            return signing.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getRecipientName() {
            return this.recipientName;
        }

        public final Signing copy(String title, String recipientName) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(recipientName, "recipientName");
            return new Signing(title, recipientName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signing)) {
                return false;
            }
            Signing signing = (Signing) other;
            return Intrinsics.areEqual(this.title, signing.title) && Intrinsics.areEqual(this.recipientName, signing.recipientName);
        }

        public final String getRecipientName$app_StandaloneDefaultPermProdRelease() {
            return this.recipientName;
        }

        public final String getTitle$app_StandaloneDefaultPermProdRelease() {
            return this.title;
        }

        public int hashCode() {
            return this.recipientName.hashCode() + (this.title.hashCode() * 31);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("Signing(title=", this.title, ", recipientName=", this.recipientName, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private CaptureSignatureViewState() {
    }

    public /* synthetic */ CaptureSignatureViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
