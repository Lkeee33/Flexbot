package com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc;

import android.app.Application;
import android.nfc.NfcAdapter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import com.amazon.rabbit.android.bunny.D2vVinProvider$$ExternalSyntheticLambda0;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcAvailabilityCheckerImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAvailabilityCheckerImpl;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcAvailabilityChecker;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "getNfcAdapter", "()Landroid/nfc/NfcAdapter;", "nfcAdapter$delegate", "Lkotlin/Lazy;", "nfcSupported", "", "getNfcSupported", "()Z", "nfcSupported$delegate", "nfcEnabled", "getNfcEnabled", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NfcAvailabilityCheckerImpl implements NfcAvailabilityChecker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: nfcAdapter$delegate, reason: from kotlin metadata */
    private final Lazy nfcAdapter;

    /* JADX INFO: renamed from: nfcSupported$delegate, reason: from kotlin metadata */
    private final Lazy nfcSupported;

    @Inject
    public NfcAvailabilityCheckerImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.nfcAdapter = LazyKt.lazy(new NfcAvailabilityCheckerImpl$$ExternalSyntheticLambda0(application, 0));
        this.nfcSupported = LazyKt.lazy(new D2vVinProvider$$ExternalSyntheticLambda0(this, 4));
    }

    private final NfcAdapter getNfcAdapter() {
        return (NfcAdapter) this.nfcAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean nfcSupported_delegate$lambda$0(NfcAvailabilityCheckerImpl nfcAvailabilityCheckerImpl) {
        return nfcAvailabilityCheckerImpl.getNfcAdapter() != null;
    }

    @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAvailabilityChecker
    public boolean getNfcEnabled() {
        NfcAdapter nfcAdapter = getNfcAdapter();
        return nfcAdapter != null && nfcAdapter.isEnabled();
    }

    @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc.NfcAvailabilityChecker
    public boolean getNfcSupported() {
        return ((Boolean) this.nfcSupported.getValue()).booleanValue();
    }
}
