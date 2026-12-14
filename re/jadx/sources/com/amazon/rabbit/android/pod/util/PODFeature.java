package com.amazon.rabbit.android.pod.util;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.data.featuregating.SingleFeatureGate;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PhotoOnDeliveryGate.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b0\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODFeature;", "", "<init>", "()V", "PODCaptureSMFlow", "SWAAttendedPod", "SWAHouseholdMemberPod", "SWAAttendedPodExcludingNeighbor", "CameraXMigration", "AttendedPodDialog", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PODFeature {

    /* JADX INFO: compiled from: PhotoOnDeliveryGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODFeature$AttendedPodDialog;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttendedPodDialog extends SingleFeatureGate {
        public static final AttendedPodDialog INSTANCE = new AttendedPodDialog();

        private AttendedPodDialog() {
            super(null, Weblab.RABBIT_ANDROID_ATTENDED_POD_DIALOG, "", "T1");
        }
    }

    /* JADX INFO: compiled from: PhotoOnDeliveryGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODFeature$CameraXMigration;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CameraXMigration extends SingleFeatureGate {
        public static final CameraXMigration INSTANCE = new CameraXMigration();

        private CameraXMigration() {
            super(null, Weblab.RABBIT_ANDROID_CAMERAX_MIGRATION, "", "T1");
        }
    }

    /* JADX INFO: compiled from: PhotoOnDeliveryGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODFeature$PODCaptureSMFlow;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PODCaptureSMFlow extends SingleFeatureGate {
        public static final PODCaptureSMFlow INSTANCE = new PODCaptureSMFlow();

        private PODCaptureSMFlow() {
            super(RemoteFeature.POD_SM_MIGRATION, Weblab.RABBIT_ANDROID_DQ_SM_POD, null, null, 12, null);
        }
    }

    /* JADX INFO: compiled from: PhotoOnDeliveryGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODFeature$SWAAttendedPod;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SWAAttendedPod extends SingleFeatureGate {
        public static final SWAAttendedPod INSTANCE = new SWAAttendedPod();

        private SWAAttendedPod() {
            super(RemoteFeature.SWA_ATTENDED_POD, Weblab.RABBIT_ANDROID_SWA_ATTENDED_POD, null, null, 12, null);
        }
    }

    /* JADX INFO: compiled from: PhotoOnDeliveryGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODFeature$SWAAttendedPodExcludingNeighbor;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SWAAttendedPodExcludingNeighbor extends SingleFeatureGate {
        public static final SWAAttendedPodExcludingNeighbor INSTANCE = new SWAAttendedPodExcludingNeighbor();

        private SWAAttendedPodExcludingNeighbor() {
            super(RemoteFeature.SWA_ATTENDED_POD_EXCLUDING_NEIGHBOR, Weblab.RABBIT_ANDROID_SWA_ATTENDED_POD, "T5", WeblabId.TREATMENT_SIXTH_VARIATION);
        }
    }

    /* JADX INFO: compiled from: PhotoOnDeliveryGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODFeature$SWAHouseholdMemberPod;", "Lcom/amazon/rabbit/android/data/featuregating/SingleFeatureGate;", "<init>", "()V", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SWAHouseholdMemberPod extends SingleFeatureGate {
        public static final SWAHouseholdMemberPod INSTANCE = new SWAHouseholdMemberPod();

        private SWAHouseholdMemberPod() {
            super(RemoteFeature.SWA_HOUSEHOLD_MEMBER_POD, Weblab.RABBIT_ANDROID_SWA_ATTENDED_POD, "T3", "T4");
        }
    }

    private PODFeature() {
    }

    public /* synthetic */ PODFeature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
