package com.amazon.rabbit.android.compliance.driverslicense.enter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EnterDLBRIC.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState;", "", "<init>", "()V", "Reset", "DLNumberInvalidLength", "DLNumberInvalidCharacters", "Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState$DLNumberInvalidCharacters;", "Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState$DLNumberInvalidLength;", "Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState$Reset;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnterDLViewState {

    /* JADX INFO: compiled from: EnterDLBRIC.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState$DLNumberInvalidCharacters;", "Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DLNumberInvalidCharacters extends EnterDLViewState {
        public static final DLNumberInvalidCharacters INSTANCE = new DLNumberInvalidCharacters();

        private DLNumberInvalidCharacters() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterDLBRIC.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState$DLNumberInvalidLength;", "Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DLNumberInvalidLength extends EnterDLViewState {
        public static final DLNumberInvalidLength INSTANCE = new DLNumberInvalidLength();

        private DLNumberInvalidLength() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EnterDLBRIC.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState$Reset;", "Lcom/amazon/rabbit/android/compliance/driverslicense/enter/EnterDLViewState;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Reset extends EnterDLViewState {
        public static final Reset INSTANCE = new Reset();

        private Reset() {
            super(null);
        }
    }

    private EnterDLViewState() {
    }

    public /* synthetic */ EnterDLViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
