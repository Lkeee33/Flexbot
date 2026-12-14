package com.amazon.rabbit.android.bunny;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: D2vVinProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/bunny/ScannedEncodedPublicKey;", "", "encodedKey", "", "<init>", "(Ljava/lang/String;)V", "getEncodedKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannedEncodedPublicKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String encodedKey;

    /* JADX INFO: compiled from: D2vVinProvider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/bunny/ScannedEncodedPublicKey$Companion;", "", "<init>", "()V", "fromScannedQRCodeItems", "Lcom/amazon/rabbit/android/bunny/ScannedEncodedPublicKey;", "items", "", "", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScannedEncodedPublicKey fromScannedQRCodeItems(List<String> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            if (items.size() <= 1 || items.get(1).length() <= 0) {
                return null;
            }
            return new ScannedEncodedPublicKey(items.get(1));
        }
    }

    public ScannedEncodedPublicKey(String encodedKey) {
        Intrinsics.checkNotNullParameter(encodedKey, "encodedKey");
        this.encodedKey = encodedKey;
        if (encodedKey.length() <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public static /* synthetic */ ScannedEncodedPublicKey copy$default(ScannedEncodedPublicKey scannedEncodedPublicKey, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scannedEncodedPublicKey.encodedKey;
        }
        return scannedEncodedPublicKey.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncodedKey() {
        return this.encodedKey;
    }

    public final ScannedEncodedPublicKey copy(String encodedKey) {
        Intrinsics.checkNotNullParameter(encodedKey, "encodedKey");
        return new ScannedEncodedPublicKey(encodedKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScannedEncodedPublicKey) && Intrinsics.areEqual(this.encodedKey, ((ScannedEncodedPublicKey) other).encodedKey);
    }

    public final String getEncodedKey() {
        return this.encodedKey;
    }

    public int hashCode() {
        return this.encodedKey.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ScannedEncodedPublicKey(encodedKey=", this.encodedKey, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
