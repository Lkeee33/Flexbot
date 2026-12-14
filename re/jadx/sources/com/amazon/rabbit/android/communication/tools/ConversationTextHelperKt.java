package com.amazon.rabbit.android.communication.tools;

import kotlin.Metadata;

/* JADX INFO: compiled from: ConversationTextHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"VALID_STARTING_TIME", "", "MILLISECONDS_IN_SECOND", "SECONDS_IN_MINUTE", "MINUTES_IN_HOUR", "HOURS_IN_DAY", "MILLISECONDS_IN_MINUTE", "MILLISECONDS_IN_HOUR", "MILLISECONDS_IN_DAY", "JUST_NOW_IN_MILLISECONDS", "getTimeSinceText", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText;", "timeInMillis", "(Ljava/lang/Long;)Lcom/amazon/rabbit/android/communication/tools/TimeSinceText;", "RabbitCommunication-android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ConversationTextHelperKt {
    public static final long HOURS_IN_DAY = 24;
    public static final long JUST_NOW_IN_MILLISECONDS = 60000;
    public static final long MILLISECONDS_IN_DAY = 86400000;
    public static final long MILLISECONDS_IN_HOUR = 3600000;
    public static final long MILLISECONDS_IN_MINUTE = 60000;
    public static final long MILLISECONDS_IN_SECOND = 1000;
    public static final long MINUTES_IN_HOUR = 60;
    public static final long SECONDS_IN_MINUTE = 60;
    public static final long VALID_STARTING_TIME = 1590969600000L;

    public static final TimeSinceText getTimeSinceText(Long l2) {
        if (l2 == null || l2.longValue() <= VALID_STARTING_TIME) {
            return TimeSinceText.Unknown.INSTANCE;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l2.longValue();
        if (jCurrentTimeMillis < 60000) {
            return TimeSinceText.JustNow.INSTANCE;
        }
        if (jCurrentTimeMillis < 60000) {
            return new TimeSinceText.LessThanNTime.LessThanNSeconds((int) (jCurrentTimeMillis / 1000));
        }
        if (jCurrentTimeMillis < 3600000) {
            return new TimeSinceText.LessThanNTime.LessThanNMinutes((int) (jCurrentTimeMillis / 60000));
        }
        return jCurrentTimeMillis < 86400000 ? new TimeSinceText.LessThanNTime.LessThanNHours((int) (jCurrentTimeMillis / 3600000)) : new TimeSinceText.LessThanNTime.LessThanNDays((int) (jCurrentTimeMillis / 86400000));
    }
}
