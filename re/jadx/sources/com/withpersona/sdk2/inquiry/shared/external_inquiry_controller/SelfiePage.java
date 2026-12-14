package com.withpersona.sdk2.inquiry.shared.external_inquiry_controller;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryPage.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface SelfiePage {

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage$CheckUpload;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CheckUpload implements SelfiePage {
        public static final CheckUpload INSTANCE = new CheckUpload();

        private CheckUpload() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CheckUpload);
        }

        public final int hashCode() {
            return 1416782425;
        }

        public final String toString() {
            return "CheckUpload";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage$FinalizeVideo;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FinalizeVideo implements SelfiePage {
        public static final FinalizeVideo INSTANCE = new FinalizeVideo();

        private FinalizeVideo() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FinalizeVideo);
        }

        public final int hashCode() {
            return -576649171;
        }

        public final String toString() {
            return "FinalizeVideo";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class LeadInAnimation implements SelfiePage {
        public final String pose;

        public LeadInAnimation(String str) {
            this.pose = str;
        }

        public static LeadInAnimation copy$default(LeadInAnimation leadInAnimation, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = leadInAnimation.pose;
            }
            leadInAnimation.getClass();
            return new LeadInAnimation(str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LeadInAnimation) && Intrinsics.areEqual(this.pose, ((LeadInAnimation) obj).pose);
        }

        public final int hashCode() {
            String str = this.pose;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LeadInAnimation(pose=", this.pose, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage$Pending;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Pending implements SelfiePage {
        public static final Pending INSTANCE = new Pending();

        private Pending() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pending);
        }

        public final int hashCode() {
            return -238548281;
        }

        public final String toString() {
            return "Pending";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage$Prompt;", "Lcom/withpersona/sdk2/inquiry/shared/external_inquiry_controller/SelfiePage;", "<init>", "()V", "shared_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Prompt implements SelfiePage {
        public static final Prompt INSTANCE = new Prompt();

        private Prompt() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Prompt);
        }

        public final int hashCode() {
            return 1251275316;
        }

        public final String toString() {
            return "Prompt";
        }
    }

    /* JADX INFO: compiled from: InquiryPage.kt */
    public static final class TakePhoto implements SelfiePage {
        public final String pose;

        public TakePhoto(String str) {
            this.pose = str;
        }

        public static TakePhoto copy$default(TakePhoto takePhoto, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = takePhoto.pose;
            }
            takePhoto.getClass();
            return new TakePhoto(str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TakePhoto) && Intrinsics.areEqual(this.pose, ((TakePhoto) obj).pose);
        }

        public final int hashCode() {
            String str = this.pose;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TakePhoto(pose=", this.pose, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
