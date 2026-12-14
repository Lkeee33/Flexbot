package com.amazon.rabbit.android.payments.mposprovider.mpos.ezetap;

import com.amazon.rabbit.android.payments.mposprovider.metrics.EzePayMetricHelper;
import kotlin.Metadata;

/* JADX INFO: compiled from: EzeTapApiConfigConstants.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/payments/mposprovider/mpos/ezetap/EzeTapApiConfigConstants;", "", "<init>", "()V", "CURRENCY_CODE", "", "CAPTURE_SIGNATURE", "", EzePayMetricHelper.SUBOP_PREPARE_DEVICE, "SUCCESS_STRING", "KEYS_TIMEOUT_DURATION_MS", "", "RETRY_INITIALIZATION_TIMEOUT_MS", "SUCCESSFUL_INITIALISATION_CODE", "PLAY_STORE_HOSTING", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EzeTapApiConfigConstants {
    public static final boolean CAPTURE_SIGNATURE = false;
    public static final String CURRENCY_CODE = "INR";
    public static final EzeTapApiConfigConstants INSTANCE = new EzeTapApiConfigConstants();
    public static final long KEYS_TIMEOUT_DURATION_MS = 43200000;
    public static final boolean PLAY_STORE_HOSTING = true;
    public static final boolean PREPARE_DEVICE = false;
    public static final long RETRY_INITIALIZATION_TIMEOUT_MS = 43200000;
    public static final long SUCCESSFUL_INITIALISATION_CODE = -1;
    public static final String SUCCESS_STRING = "AUTHORIZED";

    private EzeTapApiConfigConstants() {
    }
}
