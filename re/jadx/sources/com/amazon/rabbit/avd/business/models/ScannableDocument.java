package com.amazon.rabbit.avd.business.models;

import com.amazon.rabbit.avd.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScannableDocument.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/avd/business/models/ScannableDocument;", "Lcom/amazon/rabbit/avd/business/models/DocumentInfo;", "<init>", "()V", "DriversLicense", "Passport", "StateId", "MilitaryId", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument$DriversLicense;", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument$MilitaryId;", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument$Passport;", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument$StateId;", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScannableDocument implements DocumentInfo {

    /* JADX INFO: compiled from: ScannableDocument.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/avd/business/models/ScannableDocument$DriversLicense;", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument;", "<init>", "()V", "documentName", "", "getDocumentName", "()I", "scanHint", "getScanHint", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DriversLicense extends ScannableDocument {
        public static final DriversLicense INSTANCE = new DriversLicense();
        private static final int documentName = R.string.drivers_license;
        private static final int scanHint = R.string.message_id_scan_barcode_on_back;

        private DriversLicense() {
            super(null);
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getDocumentName() {
            return documentName;
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getScanHint() {
            return scanHint;
        }
    }

    /* JADX INFO: compiled from: ScannableDocument.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/avd/business/models/ScannableDocument$MilitaryId;", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument;", "<init>", "()V", "documentName", "", "getDocumentName", "()I", "scanHint", "getScanHint", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MilitaryId extends ScannableDocument {
        public static final MilitaryId INSTANCE = new MilitaryId();
        private static final int documentName = R.string.military_id;
        private static final int scanHint = R.string.message_id_scan_barcode_on_back;

        private MilitaryId() {
            super(null);
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getDocumentName() {
            return documentName;
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getScanHint() {
            return scanHint;
        }
    }

    /* JADX INFO: compiled from: ScannableDocument.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/avd/business/models/ScannableDocument$Passport;", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument;", "<init>", "()V", "documentName", "", "getDocumentName", "()I", "scanHint", "getScanHint", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Passport extends ScannableDocument {
        public static final Passport INSTANCE = new Passport();
        private static final int documentName = R.string.passport;
        private static final int scanHint = R.string.message_id_scan_center_page_with_photo;

        private Passport() {
            super(null);
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getDocumentName() {
            return documentName;
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getScanHint() {
            return scanHint;
        }
    }

    /* JADX INFO: compiled from: ScannableDocument.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/avd/business/models/ScannableDocument$StateId;", "Lcom/amazon/rabbit/avd/business/models/ScannableDocument;", "<init>", "()V", "documentName", "", "getDocumentName", "()I", "scanHint", "getScanHint", "RabbitAVDAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StateId extends ScannableDocument {
        public static final StateId INSTANCE = new StateId();
        private static final int documentName = R.string.state_id;
        private static final int scanHint = R.string.message_id_scan_barcode_on_back;

        private StateId() {
            super(null);
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getDocumentName() {
            return documentName;
        }

        @Override // com.amazon.rabbit.avd.business.models.DocumentInfo
        public int getScanHint() {
            return scanHint;
        }
    }

    private ScannableDocument() {
    }

    public /* synthetic */ ScannableDocument(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
