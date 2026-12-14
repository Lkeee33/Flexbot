package com.amazon.rabbit.android.payment.ezetap;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.eze.api.EzeAPIConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EzetapDataClass.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bF\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003Jå\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0003HÆ\u0001J\u0014\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010L\u001a\u00020MHÖ\u0081\u0004J\n\u0010N\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001c¨\u0006O"}, d2 = {"Lcom/amazon/rabbit/android/payment/ezetap/Txn;", "", EzeAPIConstants.KEY_TRANSACTION_ID, "", EzeAPIConstants.KEY_TXN_DATE, "amount", EzeAPIConstants.KEY_AMOUNT_ORIGINAL, EzeAPIConstants.KEY_AMOUNT_CASH_BACK, EzeAPIConstants.KEY_AMOUNT_ADDITIONAL, "currencyCode", EzeAPIConstants.KEY_PAYMENT_MODE, EzeAPIConstants.KEY_AUTH_CODE, EzeAPIConstants.KEY_DEVICE_SERIAL, EzeAPIConstants.KEY_MID, EzeAPIConstants.KEY_TID, EzeAPIConstants.KEY_EMI_ID, EzeAPIConstants.KEY_SIGN_REQD, "status", EzeAPIConstants.KEY_TXN_TYPE, EzeAPIConstants.KEY_SETTLEMENT_STATUS, EzeAPIConstants.KEY_POSTING_DATE, EzeAPIConstants.KEY_RR_NUMBER, EzeAPIConstants.KEY_INVOICE_NUMBER, EzeAPIConstants.KEY_PG_INVOICE_NUMBER, EzeAPIConstants.KEY_BATCH_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTxnId", "()Ljava/lang/String;", "getTxnDate", "getAmount", "getAmountOriginal", "getAmountCashBack", "getAmountAdditional", "getCurrencyCode", "getPaymentMode", "getAuthCode", "getDeviceSerial", "getMid", "getTid", "getEmiId", "getSignReqd", "getStatus", "getTxnType", "getSettlementStatus", "getPostingDate", "getRrNumber", "getInvoiceNumber", "getPgInvoiceNumber", "getBatchNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "", "other", "hashCode", "", "toString", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Txn {
    private final String amount;
    private final String amountAdditional;
    private final String amountCashBack;
    private final String amountOriginal;
    private final String authCode;
    private final String batchNumber;
    private final String currencyCode;
    private final String deviceSerial;
    private final String emiId;
    private final String invoiceNumber;
    private final String mid;
    private final String paymentMode;
    private final String pgInvoiceNumber;
    private final String postingDate;
    private final String rrNumber;
    private final String settlementStatus;
    private final String signReqd;
    private final String status;
    private final String tid;
    private final String txnDate;
    private final String txnId;
    private final String txnType;

    public Txn(String txnId, String txnDate, String amount, String amountOriginal, String amountCashBack, String amountAdditional, String currencyCode, String paymentMode, String authCode, String deviceSerial, String mid, String tid, String emiId, String signReqd, String status, String txnType, String settlementStatus, String postingDate, String rrNumber, String invoiceNumber, String pgInvoiceNumber, String batchNumber) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(txnDate, "txnDate");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(amountOriginal, "amountOriginal");
        Intrinsics.checkNotNullParameter(amountCashBack, "amountCashBack");
        Intrinsics.checkNotNullParameter(amountAdditional, "amountAdditional");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        Intrinsics.checkNotNullParameter(deviceSerial, "deviceSerial");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(tid, "tid");
        Intrinsics.checkNotNullParameter(emiId, "emiId");
        Intrinsics.checkNotNullParameter(signReqd, "signReqd");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(settlementStatus, "settlementStatus");
        Intrinsics.checkNotNullParameter(postingDate, "postingDate");
        Intrinsics.checkNotNullParameter(rrNumber, "rrNumber");
        Intrinsics.checkNotNullParameter(invoiceNumber, "invoiceNumber");
        Intrinsics.checkNotNullParameter(pgInvoiceNumber, "pgInvoiceNumber");
        Intrinsics.checkNotNullParameter(batchNumber, "batchNumber");
        this.txnId = txnId;
        this.txnDate = txnDate;
        this.amount = amount;
        this.amountOriginal = amountOriginal;
        this.amountCashBack = amountCashBack;
        this.amountAdditional = amountAdditional;
        this.currencyCode = currencyCode;
        this.paymentMode = paymentMode;
        this.authCode = authCode;
        this.deviceSerial = deviceSerial;
        this.mid = mid;
        this.tid = tid;
        this.emiId = emiId;
        this.signReqd = signReqd;
        this.status = status;
        this.txnType = txnType;
        this.settlementStatus = settlementStatus;
        this.postingDate = postingDate;
        this.rrNumber = rrNumber;
        this.invoiceNumber = invoiceNumber;
        this.pgInvoiceNumber = pgInvoiceNumber;
        this.batchNumber = batchNumber;
    }

    public static /* synthetic */ Txn copy$default(Txn txn, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, int i2, Object obj) {
        String str23;
        String str24;
        String str25 = (i2 & 1) != 0 ? txn.txnId : str;
        String str26 = (i2 & 2) != 0 ? txn.txnDate : str2;
        String str27 = (i2 & 4) != 0 ? txn.amount : str3;
        String str28 = (i2 & 8) != 0 ? txn.amountOriginal : str4;
        String str29 = (i2 & 16) != 0 ? txn.amountCashBack : str5;
        String str30 = (i2 & 32) != 0 ? txn.amountAdditional : str6;
        String str31 = (i2 & 64) != 0 ? txn.currencyCode : str7;
        String str32 = (i2 & 128) != 0 ? txn.paymentMode : str8;
        String str33 = (i2 & 256) != 0 ? txn.authCode : str9;
        String str34 = (i2 & 512) != 0 ? txn.deviceSerial : str10;
        String str35 = (i2 & 1024) != 0 ? txn.mid : str11;
        String str36 = (i2 & 2048) != 0 ? txn.tid : str12;
        String str37 = (i2 & 4096) != 0 ? txn.emiId : str13;
        String str38 = (i2 & 8192) != 0 ? txn.signReqd : str14;
        String str39 = str25;
        String str40 = (i2 & 16384) != 0 ? txn.status : str15;
        String str41 = (i2 & 32768) != 0 ? txn.txnType : str16;
        String str42 = (i2 & 65536) != 0 ? txn.settlementStatus : str17;
        String str43 = (i2 & 131072) != 0 ? txn.postingDate : str18;
        String str44 = (i2 & 262144) != 0 ? txn.rrNumber : str19;
        String str45 = (i2 & 524288) != 0 ? txn.invoiceNumber : str20;
        String str46 = (i2 & 1048576) != 0 ? txn.pgInvoiceNumber : str21;
        if ((i2 & 2097152) != 0) {
            str24 = str46;
            str23 = txn.batchNumber;
        } else {
            str23 = str22;
            str24 = str46;
        }
        return txn.copy(str39, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str40, str41, str42, str43, str44, str45, str24, str23);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeviceSerial() {
        return this.deviceSerial;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEmiId() {
        return this.emiId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSignReqd() {
        return this.signReqd;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSettlementStatus() {
        return this.settlementStatus;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPostingDate() {
        return this.postingDate;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRrNumber() {
        return this.rrNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTxnDate() {
        return this.txnDate;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPgInvoiceNumber() {
        return this.pgInvoiceNumber;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getBatchNumber() {
        return this.batchNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmountOriginal() {
        return this.amountOriginal;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmountCashBack() {
        return this.amountCashBack;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAmountAdditional() {
        return this.amountAdditional;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPaymentMode() {
        return this.paymentMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    public final Txn copy(String txnId, String txnDate, String amount, String amountOriginal, String amountCashBack, String amountAdditional, String currencyCode, String paymentMode, String authCode, String deviceSerial, String mid, String tid, String emiId, String signReqd, String status, String txnType, String settlementStatus, String postingDate, String rrNumber, String invoiceNumber, String pgInvoiceNumber, String batchNumber) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(txnDate, "txnDate");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(amountOriginal, "amountOriginal");
        Intrinsics.checkNotNullParameter(amountCashBack, "amountCashBack");
        Intrinsics.checkNotNullParameter(amountAdditional, "amountAdditional");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        Intrinsics.checkNotNullParameter(deviceSerial, "deviceSerial");
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(tid, "tid");
        Intrinsics.checkNotNullParameter(emiId, "emiId");
        Intrinsics.checkNotNullParameter(signReqd, "signReqd");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        Intrinsics.checkNotNullParameter(settlementStatus, "settlementStatus");
        Intrinsics.checkNotNullParameter(postingDate, "postingDate");
        Intrinsics.checkNotNullParameter(rrNumber, "rrNumber");
        Intrinsics.checkNotNullParameter(invoiceNumber, "invoiceNumber");
        Intrinsics.checkNotNullParameter(pgInvoiceNumber, "pgInvoiceNumber");
        Intrinsics.checkNotNullParameter(batchNumber, "batchNumber");
        return new Txn(txnId, txnDate, amount, amountOriginal, amountCashBack, amountAdditional, currencyCode, paymentMode, authCode, deviceSerial, mid, tid, emiId, signReqd, status, txnType, settlementStatus, postingDate, rrNumber, invoiceNumber, pgInvoiceNumber, batchNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Txn)) {
            return false;
        }
        Txn txn = (Txn) other;
        return Intrinsics.areEqual(this.txnId, txn.txnId) && Intrinsics.areEqual(this.txnDate, txn.txnDate) && Intrinsics.areEqual(this.amount, txn.amount) && Intrinsics.areEqual(this.amountOriginal, txn.amountOriginal) && Intrinsics.areEqual(this.amountCashBack, txn.amountCashBack) && Intrinsics.areEqual(this.amountAdditional, txn.amountAdditional) && Intrinsics.areEqual(this.currencyCode, txn.currencyCode) && Intrinsics.areEqual(this.paymentMode, txn.paymentMode) && Intrinsics.areEqual(this.authCode, txn.authCode) && Intrinsics.areEqual(this.deviceSerial, txn.deviceSerial) && Intrinsics.areEqual(this.mid, txn.mid) && Intrinsics.areEqual(this.tid, txn.tid) && Intrinsics.areEqual(this.emiId, txn.emiId) && Intrinsics.areEqual(this.signReqd, txn.signReqd) && Intrinsics.areEqual(this.status, txn.status) && Intrinsics.areEqual(this.txnType, txn.txnType) && Intrinsics.areEqual(this.settlementStatus, txn.settlementStatus) && Intrinsics.areEqual(this.postingDate, txn.postingDate) && Intrinsics.areEqual(this.rrNumber, txn.rrNumber) && Intrinsics.areEqual(this.invoiceNumber, txn.invoiceNumber) && Intrinsics.areEqual(this.pgInvoiceNumber, txn.pgInvoiceNumber) && Intrinsics.areEqual(this.batchNumber, txn.batchNumber);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAmountAdditional() {
        return this.amountAdditional;
    }

    public final String getAmountCashBack() {
        return this.amountCashBack;
    }

    public final String getAmountOriginal() {
        return this.amountOriginal;
    }

    public final String getAuthCode() {
        return this.authCode;
    }

    public final String getBatchNumber() {
        return this.batchNumber;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getDeviceSerial() {
        return this.deviceSerial;
    }

    public final String getEmiId() {
        return this.emiId;
    }

    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPgInvoiceNumber() {
        return this.pgInvoiceNumber;
    }

    public final String getPostingDate() {
        return this.postingDate;
    }

    public final String getRrNumber() {
        return this.rrNumber;
    }

    public final String getSettlementStatus() {
        return this.settlementStatus;
    }

    public final String getSignReqd() {
        return this.signReqd;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTid() {
        return this.tid;
    }

    public final String getTxnDate() {
        return this.txnDate;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getTxnType() {
        return this.txnType;
    }

    public int hashCode() {
        return this.batchNumber.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.txnId.hashCode() * 31, 31, this.txnDate), 31, this.amount), 31, this.amountOriginal), 31, this.amountCashBack), 31, this.amountAdditional), 31, this.currencyCode), 31, this.paymentMode), 31, this.authCode), 31, this.deviceSerial), 31, this.mid), 31, this.tid), 31, this.emiId), 31, this.signReqd), 31, this.status), 31, this.txnType), 31, this.settlementStatus), 31, this.postingDate), 31, this.rrNumber), 31, this.invoiceNumber), 31, this.pgInvoiceNumber);
    }

    public String toString() {
        String str = this.txnId;
        String str2 = this.txnDate;
        String str3 = this.amount;
        String str4 = this.amountOriginal;
        String str5 = this.amountCashBack;
        String str6 = this.amountAdditional;
        String str7 = this.currencyCode;
        String str8 = this.paymentMode;
        String str9 = this.authCode;
        String str10 = this.deviceSerial;
        String str11 = this.mid;
        String str12 = this.tid;
        String str13 = this.emiId;
        String str14 = this.signReqd;
        String str15 = this.status;
        String str16 = this.txnType;
        String str17 = this.settlementStatus;
        String str18 = this.postingDate;
        String str19 = this.rrNumber;
        String str20 = this.invoiceNumber;
        String str21 = this.pgInvoiceNumber;
        String str22 = this.batchNumber;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Txn(txnId=", str, ", txnDate=", str2, ", amount=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", amountOriginal=", str4, ", amountCashBack=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", amountAdditional=", str6, ", currencyCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", paymentMode=", str8, ", authCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str9, ", deviceSerial=", str10, ", mid=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str11, ", tid=", str12, ", emiId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str13, ", signReqd=", str14, ", status=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str15, ", txnType=", str16, ", settlementStatus=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str17, ", postingDate=", str18, ", rrNumber=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str19, ", invoiceNumber=", str20, ", pgInvoiceNumber=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str21, ", batchNumber=", str22, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
