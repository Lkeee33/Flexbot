package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import kotlin.Metadata;

/* JADX INFO: compiled from: InquiryPage.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface DocumentPage {

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage$Pending;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Pending implements DocumentPage {
        public static final Pending INSTANCE = new Pending();

        private Pending() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pending);
        }

        public final int hashCode() {
            return -1611120582;
        }

        public final String toString() {
            return "Pending";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage$Prompt;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Prompt implements DocumentPage {
        public static final Prompt INSTANCE = new Prompt();

        private Prompt() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Prompt);
        }

        public final int hashCode() {
            return -39927199;
        }

        public final String toString() {
            return "Prompt";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage$Review;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Review implements DocumentPage {
        public static final Review INSTANCE = new Review();

        private Review() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Review);
        }

        public final int hashCode() {
            return 5529685;
        }

        public final String toString() {
            return "Review";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage$TakePhoto;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/DocumentPage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TakePhoto implements DocumentPage {
        public static final TakePhoto INSTANCE = new TakePhoto();

        private TakePhoto() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TakePhoto);
        }

        public final int hashCode() {
            return -1776980018;
        }

        public final String toString() {
            return "TakePhoto";
        }
    }
}
