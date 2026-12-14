package com.amazon.rabbit.android.communication.tools;

import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConversationTextHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText;", "", "<init>", "()V", "Empty", "Unknown", "JustNow", "LessThanNTime", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TimeSinceText {

    /* JADX INFO: compiled from: ConversationTextHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$Empty;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends TimeSinceText {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
        }
    }

    /* JADX INFO: compiled from: ConversationTextHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$JustNow;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class JustNow extends TimeSinceText {
        public static final JustNow INSTANCE = new JustNow();

        private JustNow() {
        }
    }

    /* JADX INFO: compiled from: ConversationTextHelper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText;", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(I)V", "getTime", "()I", "LessThanNSeconds", "LessThanNMinutes", "LessThanNHours", "LessThanNDays", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class LessThanNTime extends TimeSinceText {
        private final int time;

        /* JADX INFO: compiled from: ConversationTextHelper.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime$LessThanNDays;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime;", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(I)V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class LessThanNDays extends LessThanNTime {
            public LessThanNDays(int i2) {
                super(i2);
            }
        }

        /* JADX INFO: compiled from: ConversationTextHelper.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime$LessThanNHours;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime;", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(I)V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class LessThanNHours extends LessThanNTime {
            public LessThanNHours(int i2) {
                super(i2);
            }
        }

        /* JADX INFO: compiled from: ConversationTextHelper.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime$LessThanNMinutes;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime;", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(I)V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class LessThanNMinutes extends LessThanNTime {
            public LessThanNMinutes(int i2) {
                super(i2);
            }
        }

        /* JADX INFO: compiled from: ConversationTextHelper.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime$LessThanNSeconds;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$LessThanNTime;", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "<init>", "(I)V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class LessThanNSeconds extends LessThanNTime {
            public LessThanNSeconds(int i2) {
                super(i2);
            }
        }

        public LessThanNTime(int i2) {
            this.time = i2;
        }

        public final int getTime() {
            return this.time;
        }
    }

    /* JADX INFO: compiled from: ConversationTextHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/tools/TimeSinceText$Unknown;", "Lcom/amazon/rabbit/android/communication/tools/TimeSinceText;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Unknown extends TimeSinceText {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }
    }
}
