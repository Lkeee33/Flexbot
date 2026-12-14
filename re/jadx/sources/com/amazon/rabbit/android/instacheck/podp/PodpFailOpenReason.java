package com.amazon.rabbit.android.instacheck.podp;

import kotlin.Metadata;

/* JADX INFO: compiled from: PodpFailOpenReason.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpFailOpenReason;", "", "<init>", "()V", "NO_CLIENT", "", "TIMED_OUT", PodpFailOpenReason.TRANSPORT_FAILURE, "DEBUG_OVERRIDE", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PodpFailOpenReason {
    public static final String DEBUG_OVERRIDE = "DEBUG_OVERRIDE_FAILED_OPEN";
    public static final PodpFailOpenReason INSTANCE = new PodpFailOpenReason();
    public static final String NO_CLIENT = "NO_EVALUATION_CLIENT";
    public static final String TIMED_OUT = "EVALUATION_TIMED_OUT";
    public static final String TRANSPORT_FAILURE = "TRANSPORT_FAILURE";

    private PodpFailOpenReason() {
    }
}
