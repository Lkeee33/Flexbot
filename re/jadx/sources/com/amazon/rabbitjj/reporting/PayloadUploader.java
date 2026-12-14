package com.amazon.rabbitjj.reporting;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PayloadUploader.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\tJ\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploader;", "", "uploadPayload", "", "payload", "", "payloadType", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "(Ljava/lang/String;Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PayloadType", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PayloadUploader {

    /* JADX INFO: compiled from: PayloadUploader.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "", "RabbitAppMetrics", "JJAppMetrics", "PlatformMetrics", "EventNotification", "Logs", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$EventNotification;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$JJAppMetrics;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$Logs;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$PlatformMetrics;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$RabbitAppMetrics;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface PayloadType {

        /* JADX INFO: compiled from: PayloadUploader.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$EventNotification;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class EventNotification implements PayloadType {
            public static final EventNotification INSTANCE = new EventNotification();

            private EventNotification() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof EventNotification);
            }

            public int hashCode() {
                return 818053590;
            }

            public String toString() {
                return "EventNotification";
            }
        }

        /* JADX INFO: compiled from: PayloadUploader.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$JJAppMetrics;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class JJAppMetrics implements PayloadType {
            public static final JJAppMetrics INSTANCE = new JJAppMetrics();

            private JJAppMetrics() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof JJAppMetrics);
            }

            public int hashCode() {
                return 1644651729;
            }

            public String toString() {
                return "JJAppMetrics";
            }
        }

        /* JADX INFO: compiled from: PayloadUploader.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$Logs;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Logs implements PayloadType {
            public static final Logs INSTANCE = new Logs();

            private Logs() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Logs);
            }

            public int hashCode() {
                return -1719705378;
            }

            public String toString() {
                return "Logs";
            }
        }

        /* JADX INFO: compiled from: PayloadUploader.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$PlatformMetrics;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PlatformMetrics implements PayloadType {
            public static final PlatformMetrics INSTANCE = new PlatformMetrics();

            private PlatformMetrics() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PlatformMetrics);
            }

            public int hashCode() {
                return 1781004865;
            }

            public String toString() {
                return "PlatformMetrics";
            }
        }

        /* JADX INFO: compiled from: PayloadUploader.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType$RabbitAppMetrics;", "Lcom/amazon/rabbitjj/reporting/PayloadUploader$PayloadType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RabbitAppMetrics implements PayloadType {
            public static final RabbitAppMetrics INSTANCE = new RabbitAppMetrics();

            private RabbitAppMetrics() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RabbitAppMetrics);
            }

            public int hashCode() {
                return -46456885;
            }

            public String toString() {
                return "RabbitAppMetrics";
            }
        }
    }

    Object uploadPayload(String str, PayloadType payloadType, Continuation<? super Unit> continuation);
}
