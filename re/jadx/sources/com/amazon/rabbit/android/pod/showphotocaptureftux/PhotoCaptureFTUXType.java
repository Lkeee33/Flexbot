package com.amazon.rabbit.android.pod.showphotocaptureftux;

import android.content.res.Resources;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.ServicePhotoGate;
import com.amazon.rabbit.android.delivery.R;
import com.amazon.rabbit.android.presentation.displayactionablecontent.DisplayActionableContentContract;
import com.amazon.rds.bulletlist.RDSBulletListItem;
import com.amazon.transportstops.model.TransportVectorReasonCode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowPhotoCaptureFTUXContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXType;", "", "config", "Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXConfig;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXConfig;)V", "getConfig", "()Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXConfig;", "ADAPTIVE_GUARDRAILS", "SIMULTANEOUS", "MAIL_SLOT", TransportVectorReasonCode.BUSINESS_CLOSED, TransportVectorReasonCode.CUSTOMER_UNAVAILABLE, "INACCESSIBLE_LOCATION", TransportVectorReasonCode.NO_SECURE_LOCATION, "DAMAGED_PACKAGE", "BAD_WEATHER", "PHOTO_ON_NON_PICKUP_PICKUP_LOCATION", "PHOTO_ON_NON_PICKUP_ACCESS", "PHOTO_ON_NON_PICKUP_BUSINESS_CLOSED", "PHOTO_ON_NON_PICKUP_LABEL", ServicePhotoGate.WORKFLOW_TYPE_SERVICE_PHOTO, "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PhotoCaptureFTUXType {
    ADAPTIVE_GUARDRAILS(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.AdaptiveGuardrailsPODFTUXConfig
        private static final String dialogType = "first_time_photo_on_adaptive_guardrails_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_adaptive_guardrails_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.pod_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pod_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pod_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_simultaneous_delivery_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, new RDSBulletListItem(string4, 0, objArr, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    SIMULTANEOUS(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.SimultaneousPODFTUXConfig
        private static final String dialogType = "first_time_photo_on_simultaneous_delivery_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_simultaneous_delivery_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.pod_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pod_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pod_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_simultaneous_delivery_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, new RDSBulletListItem(string4, 0, objArr, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    MAIL_SLOT(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.MailSlotPODFTUXConfig
        private static final String dialogType = "first_time_photo_on_mail_slot_delivery_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_mail_slot_delivery_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.pod_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pod_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pod_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_mail_slot_delivery_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, new RDSBulletListItem(string4, 0, objArr, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    BUSINESS_CLOSED(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.BusinessClosedPODFTUXConfig
        private static final String dialogType = "first_time_photo_on_business_closed_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_business_closed_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.deliveryTitle);
            String string2 = resources.getString(R.string.pond_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pond_business_closed_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            RDSBulletListItem rDSBulletListItem2 = new RDSBulletListItem(string4, 0, objArr, null, 14, null);
            String string5 = resources.getString(R.string.pond_first_time_user_experience_body_three);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return new DisplayActionableContentContract("photo_on_business_closed_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, rDSBulletListItem2, new RDSBulletListItem(string5, 0, null, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    CUSTOMER_UNAVAILABLE(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.CustomerUnavailablePODFTUXConfig
        private static final String dialogType = "first_time_photo_on_customer_unavailable_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_customer_unavailable_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.deliveryTitle);
            String string2 = resources.getString(R.string.pond_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pond_customer_unavailable_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            RDSBulletListItem rDSBulletListItem2 = new RDSBulletListItem(string4, 0, objArr, null, 14, null);
            String string5 = resources.getString(R.string.pond_first_time_user_experience_body_three);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return new DisplayActionableContentContract("photo_on_customer_unavailable_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, rDSBulletListItem2, new RDSBulletListItem(string5, 0, null, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    INACCESSIBLE_LOCATION(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.InaccessibleLocationPODFTUXConfig
        private static final String dialogType = "first_time_photo_on_inaccessible_location_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_inaccessible_location_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.deliveryTitle);
            String string2 = resources.getString(R.string.pond_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pond_inaccessible_location_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            RDSBulletListItem rDSBulletListItem2 = new RDSBulletListItem(string4, 0, objArr, null, 14, null);
            String string5 = resources.getString(R.string.pond_first_time_user_experience_body_three);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return new DisplayActionableContentContract("photo_on_inaccessible_location_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, rDSBulletListItem2, new RDSBulletListItem(string5, 0, null, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    NO_SECURE_LOCATION(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.NoSecureLocationPODFTUXConfig
        private static final String dialogType = "first_time_photo_on_no_secure_location_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_no_secure_location_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.deliveryTitle);
            String string2 = resources.getString(R.string.pond_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pond_no_secure_location_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            RDSBulletListItem rDSBulletListItem2 = new RDSBulletListItem(string4, 0, objArr, null, 14, null);
            String string5 = resources.getString(R.string.pond_first_time_user_experience_body_three);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return new DisplayActionableContentContract("photo_on_no_secure_location_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, rDSBulletListItem2, new RDSBulletListItem(string5, 0, null, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    DAMAGED_PACKAGE(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.DamagedPackagePODFTUXConfig
        private static final String dialogType = "first_time_photo_on_damaged_package_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_damaged_package_tag";

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.deliveryTitle);
            String string2 = resources.getString(R.string.pond_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pond_damaged_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return new DisplayActionableContentContract("photo_on_damaged_package_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsJVMKt.listOf(new RDSBulletListItem(string3, 0, null, null, 14, null)), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    BAD_WEATHER(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.BadWeatherPODFTUXConfig
        private static final String dialogType = "first_time_photo_on_bad_weather_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_bad_weather_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.deliveryTitle);
            String string2 = resources.getString(R.string.pond_bad_weather_first_time_user_experience_header);
            String string3 = resources.getString(R.string.pond_bad_weather_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            RDSBulletListItem rDSBulletListItem2 = new RDSBulletListItem(string4, 0, objArr, null, 14, null);
            String string5 = resources.getString(R.string.pond_first_time_user_experience_body_three);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return new DisplayActionableContentContract("photo_on_bad_weather_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, rDSBulletListItem2, new RDSBulletListItem(string5, 0, null, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    PHOTO_ON_NON_PICKUP_PICKUP_LOCATION(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoOnNonPickupPickupLocationFTUXConfig
        private static final String dialogType = "first_time_photo_on_non_pickup_pickup_location_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_non_pickup_pickup_location_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.photo_on_non_pickup_first_time_user_experience_header);
            String string3 = resources.getString(R.string.photo_on_non_pickup_pickup_location_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_business_closed_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, new RDSBulletListItem(string4, 0, objArr, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    PHOTO_ON_NON_PICKUP_ACCESS(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoOnNonPickupAccessFTUXConfig
        private static final String dialogType = "first_time_photo_on_non_pickup_access_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_non_pickup_access_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.photo_on_non_pickup_first_time_user_experience_header);
            String string3 = resources.getString(R.string.photo_on_non_pickup_access_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_non_pickup_access_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, new RDSBulletListItem(string4, 0, objArr, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    PHOTO_ON_NON_PICKUP_BUSINESS_CLOSED(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoOnNonPickupBusinessClosedFTUXConfig
        private static final String dialogType = "first_time_photo_on_non_pickup_business_closed_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_non_pickup_business_closed_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.photo_on_non_pickup_first_time_user_experience_header);
            String string3 = resources.getString(R.string.photo_on_non_pickup_business_closed_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_business_closed_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, new RDSBulletListItem(string4, 0, objArr, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    PHOTO_ON_NON_PICKUP_LABEL(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoOnNonPickupLabelFTUXConfig
        private static final String dialogType = "first_time_photo_on_non_pickup_label_dialog";
        private static final String sharedPrefKey = "first_time_photo_on_non_pickup_label_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.photo_on_non_pickup_first_time_user_experience_header);
            String string3 = resources.getString(R.string.photo_on_non_pickup_label_first_time_user_experience_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.pond_first_time_user_experience_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_non_pickup_label_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, new RDSBulletListItem(string4, 0, objArr, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public /* bridge */ boolean getAlwaysShow() {
            return super.getAlwaysShow();
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    }),
    SERVICE_PHOTO(new PhotoCaptureFTUXConfig() { // from class: com.amazon.rabbit.android.pod.showphotocaptureftux.ServicePhotoPODFTUXConfig
        private static final boolean alwaysShow = true;
        private static final String dialogType = "first_time_service_photo_dialog";
        private static final String sharedPrefKey = "first_time_service_photo_tag";

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public DisplayActionableContentContract contract(Resources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            String string = resources.getString(R.string.photoTitle);
            String string2 = resources.getString(R.string.service_photo_ftux_title);
            String string3 = resources.getString(R.string.service_photo_ftux_body_one);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            RDSBulletListItem rDSBulletListItem = new RDSBulletListItem(string3, 0, null, null, 14, null);
            String string4 = resources.getString(R.string.service_photo_ftux_body_two);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr = 0 == true ? 1 : 0;
            RDSBulletListItem rDSBulletListItem2 = new RDSBulletListItem(string4, 0, objArr, null, 14, null);
            String string5 = resources.getString(R.string.service_photo_ftux_body_three);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            RDSBulletListItem rDSBulletListItem3 = new RDSBulletListItem(string5, 0, null, null, 14, null);
            String string6 = resources.getString(R.string.service_photo_ftux_body_four);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            Object[] objArr2 = 0 == true ? 1 : 0;
            return new DisplayActionableContentContract("photo_on_service_completion_ftux", string2, null, null, null, true, resources.getString(R.string.first_time_dialog_got_it), null, null, false, string, CollectionsKt__CollectionsKt.listOf((Object[]) new RDSBulletListItem[]{rDSBulletListItem, rDSBulletListItem2, rDSBulletListItem3, new RDSBulletListItem(string6, 0, objArr2, null, 14, null)}), 920, null);
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public boolean getAlwaysShow() {
            return alwaysShow;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getDialogType() {
            return dialogType;
        }

        @Override // com.amazon.rabbit.android.pod.showphotocaptureftux.PhotoCaptureFTUXConfig
        public String getSharedPrefKey() {
            return sharedPrefKey;
        }
    });

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final PhotoCaptureFTUXConfig config;

    PhotoCaptureFTUXType(PhotoCaptureFTUXConfig photoCaptureFTUXConfig) {
        this.config = photoCaptureFTUXConfig;
    }

    public static EnumEntries<PhotoCaptureFTUXType> getEntries() {
        return $ENTRIES;
    }

    public final PhotoCaptureFTUXConfig getConfig() {
        return this.config;
    }
}
