package com.amazon.rabbit.android.instacheck.datamodels;

import com.amazon.rabbit.android.instacheck.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PhotoFeedback.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedback;", "", "alertText", "", "guidanceText", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;)V", "getAlertText", "()I", "getGuidanceText", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "DARK", "BLURRY", "TOTE", "TOO_CLOSE", "IN_VEHICLE", "NO_PACKAGE_VISIBLE", "IN_MAILBOX", "HUMAN_IN_PHOTO", "EGREGIOUS", "LOCATION_MAILROOM_MISMATCH", "PACKAGE_NOT_DAMAGED", "expectedResolution", "Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedbackResolution;", "getExpectedResolution", "()Lcom/amazon/rabbit/android/instacheck/datamodels/PhotoFeedbackResolution;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PhotoFeedback {
    DARK(R.string.photo_feedback_dark_alert, Integer.valueOf(R.string.photo_feedback_dark_guidance)),
    BLURRY(R.string.photo_feedback_blurry_alert, Integer.valueOf(R.string.photo_feedback_blurry_guidance)),
    TOTE(R.string.photo_feedback_tote_alert, Integer.valueOf(R.string.photo_feedback_tote_guidance)),
    TOO_CLOSE(R.string.photo_feedback_too_close_alert, Integer.valueOf(R.string.photo_feedback_too_close_guidance)),
    IN_VEHICLE(R.string.photo_feedback_vehicle_alert, Integer.valueOf(R.string.photo_feedback_vehicle_guidance)),
    NO_PACKAGE_VISIBLE(R.string.photo_feedback_no_package_alert, Integer.valueOf(R.string.photo_feedback_no_package_guidance)),
    IN_MAILBOX(R.string.photo_feedback_mailbox_alert, Integer.valueOf(R.string.photo_feedback_mailbox_guidance)),
    HUMAN_IN_PHOTO(R.string.photo_feedback_human_alert, Integer.valueOf(R.string.photo_feedback_human_guidance)),
    EGREGIOUS(R.string.detect_egregious_softblock_guidance_title, Integer.valueOf(R.string.detect_egregious_softblock_no_notes_guidance)),
    LOCATION_MAILROOM_MISMATCH(R.string.photo_feedback_cdp_location_mismatch_alert, Integer.valueOf(R.string.photo_feedback_cdp_location_mismatch_guidance)),
    PACKAGE_NOT_DAMAGED(R.string.photo_feedback_package_not_damaged_alert, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int alertText;
    private final Integer guidanceText;

    PhotoFeedback(int i2, Integer num) {
        this.alertText = i2;
        this.guidanceText = num;
    }

    public static EnumEntries<PhotoFeedback> getEntries() {
        return $ENTRIES;
    }

    public final int getAlertText() {
        return this.alertText;
    }

    public final PhotoFeedbackResolution getExpectedResolution() {
        return this == PACKAGE_NOT_DAMAGED ? PhotoFeedbackResolution.CONTINUE : PhotoFeedbackResolution.RETAKE;
    }

    public final Integer getGuidanceText() {
        return this.guidanceText;
    }
}
