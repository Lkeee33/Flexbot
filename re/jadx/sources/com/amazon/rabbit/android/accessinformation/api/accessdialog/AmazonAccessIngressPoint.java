package com.amazon.rabbit.android.accessinformation.api.accessdialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.lasthundredyards.overview.taskhandlers.DetermineFulfillmentStateMachineOutcomeTask;
import com.amazon.rabbit.android.lasthundredyards.shared.notes.NotesConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmazonAccessConfig.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u000f\u001c\u001d\u001e\u001f !\"#$%&'()*¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "Landroid/os/Parcelable;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue", "()Ljava/lang/String;", "oneClickExit", "", "getOneClickExit$annotations", "getOneClickExit", "()Z", "DrawerNotes", "NotesScreen", "NotesDeliverScreen", "NotesPickupScreen", "Notes", "FtuxButton", "FtuxNaviButton", "UtaGuardrail", "DeliverySummaryScreen", "HelpMenu", "DeliveredScreen", "ToastAlertType", "Ignored", "DrawerKey", "OneClickAccessAwareness", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DeliveredScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DeliverySummaryScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerNotes;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$FtuxButton;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$FtuxNaviButton;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$HelpMenu;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$Ignored;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$Notes;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$NotesDeliverScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$NotesPickupScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$NotesScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$UtaGuardrail;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AmazonAccessIngressPoint implements Parcelable {
    private final boolean oneClickExit;

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DeliveredScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "oneClickExit", "", "getOneClickExit$annotations", "getOneClickExit", "()Z", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DeliveredScreen extends AmazonAccessIngressPoint {
        public static final DeliveredScreen INSTANCE = new DeliveredScreen();
        private static final String metricAttributeValue = "delivered_screen";
        private static final boolean oneClickExit = true;
        public static final Parcelable.Creator<DeliveredScreen> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DeliveredScreen> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DeliveredScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return DeliveredScreen.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DeliveredScreen[] newArray(int i2) {
                return new DeliveredScreen[i2];
            }
        }

        private DeliveredScreen() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        public static /* synthetic */ void getOneClickExit$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeliveredScreen);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public boolean getOneClickExit() {
            return oneClickExit;
        }

        public int hashCode() {
            return -243910441;
        }

        public String toString() {
            return "DeliveredScreen";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DeliverySummaryScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "oneClickExit", "", "getOneClickExit$annotations", "getOneClickExit", "()Z", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DeliverySummaryScreen extends AmazonAccessIngressPoint {
        public static final DeliverySummaryScreen INSTANCE = new DeliverySummaryScreen();
        private static final String metricAttributeValue = "delivery_summary_screen";
        private static final boolean oneClickExit = true;
        public static final Parcelable.Creator<DeliverySummaryScreen> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DeliverySummaryScreen> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DeliverySummaryScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return DeliverySummaryScreen.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DeliverySummaryScreen[] newArray(int i2) {
                return new DeliverySummaryScreen[i2];
            }
        }

        private DeliverySummaryScreen() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        public static /* synthetic */ void getOneClickExit$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DeliverySummaryScreen);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public boolean getOneClickExit() {
            return oneClickExit;
        }

        public int hashCode() {
            return -108212827;
        }

        public String toString() {
            return "DeliverySummaryScreen";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0005\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "Landroid/os/Parcelable;", "<init>", "()V", DetermineFulfillmentStateMachineOutcomeTask.DEFAULT, "Travel", DetermineFulfillmentStateMachineOutcomeTask.OVERVIEW_SCREEN, "Deliver", "ItineraryMap", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Default;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Deliver;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$ItineraryMap;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Overview;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Travel;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class DrawerKey extends AmazonAccessIngressPoint implements Parcelable {

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Default;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Default extends DrawerKey {
            public static final Default INSTANCE = new Default();
            private static final String metricAttributeValue = "drawer_key";
            public static final Parcelable.Creator<Default> CREATOR = new Creator();

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Default> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Default createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Default.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Default[] newArray(int i2) {
                    return new Default[i2];
                }
            }

            private Default() {
                super(null);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Default);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return metricAttributeValue;
            }

            public int hashCode() {
                return -445664024;
            }

            public String toString() {
                return DetermineFulfillmentStateMachineOutcomeTask.DEFAULT;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Deliver;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Deliver extends DrawerKey {
            public static final Deliver INSTANCE = new Deliver();
            private static final String metricAttributeValue = "drawer_key_deliver";
            public static final Parcelable.Creator<Deliver> CREATOR = new Creator();

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Deliver> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Deliver createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Deliver.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Deliver[] newArray(int i2) {
                    return new Deliver[i2];
                }
            }

            private Deliver() {
                super(null);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Deliver);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return metricAttributeValue;
            }

            public int hashCode() {
                return -439883828;
            }

            public String toString() {
                return "Deliver";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$ItineraryMap;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ItineraryMap extends DrawerKey {
            public static final ItineraryMap INSTANCE = new ItineraryMap();
            private static final String metricAttributeValue = "drawer_key_map";
            public static final Parcelable.Creator<ItineraryMap> CREATOR = new Creator();

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ItineraryMap> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ItineraryMap createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return ItineraryMap.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ItineraryMap[] newArray(int i2) {
                    return new ItineraryMap[i2];
                }
            }

            private ItineraryMap() {
                super(null);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ItineraryMap);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return metricAttributeValue;
            }

            public int hashCode() {
                return -977342966;
            }

            public String toString() {
                return "ItineraryMap";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Overview;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Overview extends DrawerKey {
            public static final Overview INSTANCE = new Overview();
            private static final String metricAttributeValue = "drawer_key_overview";
            public static final Parcelable.Creator<Overview> CREATOR = new Creator();

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Overview> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Overview createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Overview.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Overview[] newArray(int i2) {
                    return new Overview[i2];
                }
            }

            private Overview() {
                super(null);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Overview);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return metricAttributeValue;
            }

            public int hashCode() {
                return -1044847694;
            }

            public String toString() {
                return DetermineFulfillmentStateMachineOutcomeTask.OVERVIEW_SCREEN;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey$Travel;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerKey;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Travel extends DrawerKey {
            public static final Travel INSTANCE = new Travel();
            private static final String metricAttributeValue = "drawer_key_travel";
            public static final Parcelable.Creator<Travel> CREATOR = new Creator();

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Travel> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Travel createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Travel.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Travel[] newArray(int i2) {
                    return new Travel[i2];
                }
            }

            private Travel() {
                super(null);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Travel);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return metricAttributeValue;
            }

            public int hashCode() {
                return -1068453997;
            }

            public String toString() {
                return "Travel";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        private DrawerKey() {
            super(null);
        }

        public /* synthetic */ DrawerKey(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$DrawerNotes;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DrawerNotes extends AmazonAccessIngressPoint {
        public static final DrawerNotes INSTANCE = new DrawerNotes();
        private static final String metricAttributeValue = "drawer_notes";
        public static final Parcelable.Creator<DrawerNotes> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DrawerNotes> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DrawerNotes createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return DrawerNotes.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DrawerNotes[] newArray(int i2) {
                return new DrawerNotes[i2];
            }
        }

        private DrawerNotes() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DrawerNotes);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return -1192989033;
        }

        public String toString() {
            return "DrawerNotes";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$FtuxButton;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FtuxButton extends AmazonAccessIngressPoint {
        public static final FtuxButton INSTANCE = new FtuxButton();
        private static final String metricAttributeValue = "ftux_button";
        public static final Parcelable.Creator<FtuxButton> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FtuxButton> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FtuxButton createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return FtuxButton.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FtuxButton[] newArray(int i2) {
                return new FtuxButton[i2];
            }
        }

        private FtuxButton() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FtuxButton);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return 1604238172;
        }

        public String toString() {
            return "FtuxButton";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$FtuxNaviButton;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FtuxNaviButton extends AmazonAccessIngressPoint {
        public static final FtuxNaviButton INSTANCE = new FtuxNaviButton();
        private static final String metricAttributeValue = "ftux_navi_button";
        public static final Parcelable.Creator<FtuxNaviButton> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FtuxNaviButton> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FtuxNaviButton createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return FtuxNaviButton.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FtuxNaviButton[] newArray(int i2) {
                return new FtuxNaviButton[i2];
            }
        }

        private FtuxNaviButton() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FtuxNaviButton);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return -861984350;
        }

        public String toString() {
            return "FtuxNaviButton";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$HelpMenu;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "oneClickExit", "", "getOneClickExit$annotations", "getOneClickExit", "()Z", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HelpMenu extends AmazonAccessIngressPoint {
        public static final HelpMenu INSTANCE = new HelpMenu();
        private static final String metricAttributeValue = "help_menu";
        private static final boolean oneClickExit = true;
        public static final Parcelable.Creator<HelpMenu> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<HelpMenu> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HelpMenu createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return HelpMenu.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final HelpMenu[] newArray(int i2) {
                return new HelpMenu[i2];
            }
        }

        private HelpMenu() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        public static /* synthetic */ void getOneClickExit$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof HelpMenu);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public boolean getOneClickExit() {
            return oneClickExit;
        }

        public int hashCode() {
            return -1946995879;
        }

        public String toString() {
            return "HelpMenu";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$Ignored;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Ignored extends AmazonAccessIngressPoint {
        private static final String metricAttributeValue = null;
        public static final Ignored INSTANCE = new Ignored();
        public static final Parcelable.Creator<Ignored> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Ignored> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Ignored createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Ignored.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Ignored[] newArray(int i2) {
                return new Ignored[i2];
            }
        }

        private Ignored() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Ignored);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return -778759527;
        }

        public String toString() {
            return "Ignored";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$Notes;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Notes extends AmazonAccessIngressPoint {
        public static final Notes INSTANCE = new Notes();
        private static final String metricAttributeValue = PlaceEnrichmentDaoImpl.COL_PLACE_NOTES;
        public static final Parcelable.Creator<Notes> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Notes> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Notes createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Notes.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Notes[] newArray(int i2) {
                return new Notes[i2];
            }
        }

        private Notes() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Notes);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return 1434217032;
        }

        public String toString() {
            return "Notes";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$NotesDeliverScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotesDeliverScreen extends AmazonAccessIngressPoint {
        public static final NotesDeliverScreen INSTANCE = new NotesDeliverScreen();
        private static final String metricAttributeValue = "notes_delivery_screen";
        public static final Parcelable.Creator<NotesDeliverScreen> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NotesDeliverScreen> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotesDeliverScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return NotesDeliverScreen.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotesDeliverScreen[] newArray(int i2) {
                return new NotesDeliverScreen[i2];
            }
        }

        private NotesDeliverScreen() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotesDeliverScreen);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return -1416478583;
        }

        public String toString() {
            return "NotesDeliverScreen";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$NotesPickupScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotesPickupScreen extends AmazonAccessIngressPoint {
        public static final NotesPickupScreen INSTANCE = new NotesPickupScreen();
        private static final String metricAttributeValue = "notes_pickup_screen";
        public static final Parcelable.Creator<NotesPickupScreen> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NotesPickupScreen> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotesPickupScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return NotesPickupScreen.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotesPickupScreen[] newArray(int i2) {
                return new NotesPickupScreen[i2];
            }
        }

        private NotesPickupScreen() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotesPickupScreen);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return 1833401456;
        }

        public String toString() {
            return "NotesPickupScreen";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$NotesScreen;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotesScreen extends AmazonAccessIngressPoint {
        public static final NotesScreen INSTANCE = new NotesScreen();
        private static final String metricAttributeValue = NotesConstants.NOTES_SCREEN_TAG;
        public static final Parcelable.Creator<NotesScreen> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NotesScreen> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotesScreen createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return NotesScreen.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotesScreen[] newArray(int i2) {
                return new NotesScreen[i2];
            }
        }

        private NotesScreen() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotesScreen);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return 286277844;
        }

        public String toString() {
            return "NotesScreen";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "Landroid/os/Parcelable;", "<init>", "()V", "PreScan", "PostScan", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness$PostScan;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness$PreScan;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class OneClickAccessAwareness extends AmazonAccessIngressPoint implements Parcelable {

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness$PostScan;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PostScan extends OneClickAccessAwareness {
            public static final PostScan INSTANCE = new PostScan();
            private static final String metricAttributeValue = "secure_access_information_awareness_post_scan";
            public static final Parcelable.Creator<PostScan> CREATOR = new Creator();

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PostScan> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PostScan createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PostScan.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PostScan[] newArray(int i2) {
                    return new PostScan[i2];
                }
            }

            private PostScan() {
                super(null);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PostScan);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return metricAttributeValue;
            }

            public int hashCode() {
                return 1290456309;
            }

            public String toString() {
                return "PostScan";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness$PreScan;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$OneClickAccessAwareness;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PreScan extends OneClickAccessAwareness {
            public static final PreScan INSTANCE = new PreScan();
            private static final String metricAttributeValue = "secure_access_information_awareness_pre_scan";
            public static final Parcelable.Creator<PreScan> CREATOR = new Creator();

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<PreScan> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreScan createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreScan.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreScan[] newArray(int i2) {
                    return new PreScan[i2];
                }
            }

            private PreScan() {
                super(null);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PreScan);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return metricAttributeValue;
            }

            public int hashCode() {
                return 1914733320;
            }

            public String toString() {
                return "PreScan";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        private OneClickAccessAwareness() {
            super(null);
        }

        public /* synthetic */ OneClickAccessAwareness(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "getAccessPointId", "()Ljava/lang/String;", DetermineFulfillmentStateMachineOutcomeTask.OVERVIEW_SCREEN, "Deliver", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType$Deliver;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType$Overview;", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class ToastAlertType extends AmazonAccessIngressPoint {

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType$Deliver;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "<init>", "(Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", "metricAttributeValue", "getMetricAttributeValue$annotations", "()V", "getMetricAttributeValue", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Deliver extends ToastAlertType {
            public static final Parcelable.Creator<Deliver> CREATOR = new Creator();
            private final String accessPointId;
            private final String metricAttributeValue;

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Deliver> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Deliver createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Deliver(parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Deliver[] newArray(int i2) {
                    return new Deliver[i2];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Deliver(String accessPointId) {
                super(null);
                Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
                this.accessPointId = accessPointId;
                this.metricAttributeValue = "secure_access_toast_alert_deliver";
            }

            public static /* synthetic */ Deliver copy$default(Deliver deliver, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = deliver.accessPointId;
                }
                return deliver.copy(str);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessPointId() {
                return this.accessPointId;
            }

            public final Deliver copy(String accessPointId) {
                Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
                return new Deliver(accessPointId);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Deliver) && Intrinsics.areEqual(this.accessPointId, ((Deliver) other).accessPointId);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint.ToastAlertType
            public String getAccessPointId() {
                return this.accessPointId;
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return this.metricAttributeValue;
            }

            public int hashCode() {
                return this.accessPointId.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Deliver(accessPointId=", this.accessPointId, CrashDetailKeys.CLOSED_PARENTHESIS);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.accessPointId);
            }
        }

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType$Overview;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$ToastAlertType;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "<init>", "(Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", "metricAttributeValue", "getMetricAttributeValue$annotations", "()V", "getMetricAttributeValue", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Overview extends ToastAlertType {
            public static final Parcelable.Creator<Overview> CREATOR = new Creator();
            private final String accessPointId;
            private final String metricAttributeValue;

            /* JADX INFO: compiled from: AmazonAccessConfig.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Overview> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Overview createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Overview(parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Overview[] newArray(int i2) {
                    return new Overview[i2];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Overview(String accessPointId) {
                super(null);
                Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
                this.accessPointId = accessPointId;
                this.metricAttributeValue = "secure_access_toast_alert_overview";
            }

            public static /* synthetic */ Overview copy$default(Overview overview, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = overview.accessPointId;
                }
                return overview.copy(str);
            }

            public static /* synthetic */ void getMetricAttributeValue$annotations() {
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessPointId() {
                return this.accessPointId;
            }

            public final Overview copy(String accessPointId) {
                Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
                return new Overview(accessPointId);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Overview) && Intrinsics.areEqual(this.accessPointId, ((Overview) other).accessPointId);
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint.ToastAlertType
            public String getAccessPointId() {
                return this.accessPointId;
            }

            @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
            public String getMetricAttributeValue() {
                return this.metricAttributeValue;
            }

            public int hashCode() {
                return this.accessPointId.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Overview(accessPointId=", this.accessPointId, CrashDetailKeys.CLOSED_PARENTHESIS);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.accessPointId);
            }
        }

        private ToastAlertType() {
            super(null);
        }

        public /* synthetic */ ToastAlertType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract String getAccessPointId();
    }

    /* JADX INFO: compiled from: AmazonAccessConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint$UtaGuardrail;", "Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/AmazonAccessIngressPoint;", "<init>", "()V", "metricAttributeValue", "", "getMetricAttributeValue$annotations", "getMetricAttributeValue", "()Ljava/lang/String;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UtaGuardrail extends AmazonAccessIngressPoint {
        public static final UtaGuardrail INSTANCE = new UtaGuardrail();
        private static final String metricAttributeValue = "uta_guardrail";
        public static final Parcelable.Creator<UtaGuardrail> CREATOR = new Creator();

        /* JADX INFO: compiled from: AmazonAccessConfig.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<UtaGuardrail> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UtaGuardrail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return UtaGuardrail.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final UtaGuardrail[] newArray(int i2) {
                return new UtaGuardrail[i2];
            }
        }

        private UtaGuardrail() {
            super(null);
        }

        public static /* synthetic */ void getMetricAttributeValue$annotations() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UtaGuardrail);
        }

        @Override // com.amazon.rabbit.android.accessinformation.api.accessdialog.AmazonAccessIngressPoint
        public String getMetricAttributeValue() {
            return metricAttributeValue;
        }

        public int hashCode() {
            return 2063945422;
        }

        public String toString() {
            return "UtaGuardrail";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    private AmazonAccessIngressPoint() {
    }

    public /* synthetic */ AmazonAccessIngressPoint(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void getOneClickExit$annotations() {
    }

    public abstract String getMetricAttributeValue();

    public boolean getOneClickExit() {
        return this.oneClickExit;
    }
}
