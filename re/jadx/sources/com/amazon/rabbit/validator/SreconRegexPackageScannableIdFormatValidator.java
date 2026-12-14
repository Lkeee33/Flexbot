package com.amazon.rabbit.validator;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: SreconRegexPackageScannableIdFormatValidator.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/validator/SreconRegexPackageScannableIdFormatValidator;", "Lcom/amazon/rabbit/validator/PackageScannableIdFormatValidator;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "getRemoteConfigFacade", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "isValidPackageFormat", "", "scannableId", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SreconRegexPackageScannableIdFormatValidator implements PackageScannableIdFormatValidator {
    public static final int $stable = 8;
    private final RemoteConfigFacade remoteConfigFacade;

    @Inject
    public SreconRegexPackageScannableIdFormatValidator(RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.remoteConfigFacade = remoteConfigFacade;
    }

    public final RemoteConfigFacade getRemoteConfigFacade() {
        return this.remoteConfigFacade;
    }

    @Override // com.amazon.rabbit.validator.PackageScannableIdFormatValidator
    public boolean isValidPackageFormat(String scannableId) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        String string = this.remoteConfigFacade.getString(RemoteFeature.PACKAGE_SCANNABLE_ID_REGEX);
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            return new Regex(string).matches(scannableId);
        }
        return false;
    }
}
