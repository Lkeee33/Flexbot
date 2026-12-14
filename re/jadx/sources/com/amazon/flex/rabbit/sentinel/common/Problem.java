package com.amazon.flex.rabbit.sentinel.common;

import com.amazon.flex.rabbit.sentinel.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Problem.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/common/Problem;", "", "problemMessage", "", "adjustmentMessage", "<init>", "(Ljava/lang/String;III)V", "getProblemMessage", "()I", "getAdjustmentMessage", "FACE_NOT_SHOWN", "EYES_NOT_SHOWN", "MOUTH_NOT_SHOWN", "MULTIPLE_FACES_SHOWN", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum Problem {
    FACE_NOT_SHOWN(R.string.take_selfie_face_visible, R.string.take_selfie_adjustment_face_visible),
    EYES_NOT_SHOWN(R.string.take_selfie_eyes_visible, R.string.take_selfie_adjustment_eyes_visible),
    MOUTH_NOT_SHOWN(R.string.take_selfie_mouth_visible, R.string.take_selfie_adjustment_mouth_visible),
    MULTIPLE_FACES_SHOWN(R.string.take_selfie_multiple_faces, R.string.take_selfie_adjustment_face_visible);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int adjustmentMessage;
    private final int problemMessage;

    Problem(int i2, int i3) {
        this.problemMessage = i2;
        this.adjustmentMessage = i3;
    }

    public static EnumEntries<Problem> getEntries() {
        return $ENTRIES;
    }

    public final int getAdjustmentMessage() {
        return this.adjustmentMessage;
    }

    public final int getProblemMessage() {
        return this.problemMessage;
    }
}
