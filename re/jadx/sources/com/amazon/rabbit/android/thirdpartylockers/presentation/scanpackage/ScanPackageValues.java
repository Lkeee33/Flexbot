package com.amazon.rabbit.android.thirdpartylockers.presentation.scanpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: ScanPackageContract.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/presentation/scanpackage/ScanPackageValues;", "", "<init>", "()V", "METHOD_TYPE_SCANNER", "", "METHOD_TYPE_MANUAL", "DUPLICATE_SCAN", "FAILURE_TYPE_PACKAGE_NOT_IN_ROUTE", "FAILURE_TYPE_PACKAGE_PREVIOUSLY_FAILED", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScanPackageValues {
    public static final String DUPLICATE_SCAN = "DUPLICATE_SCAN";
    public static final String FAILURE_TYPE_PACKAGE_NOT_IN_ROUTE = "PACKAGE_NOT_IN_ROUTE";
    public static final String FAILURE_TYPE_PACKAGE_PREVIOUSLY_FAILED = "PACKAGE_PREVIOUSLY_FAILED";
    public static final ScanPackageValues INSTANCE = new ScanPackageValues();
    public static final String METHOD_TYPE_MANUAL = "MANUAL";
    public static final String METHOD_TYPE_SCANNER = "SCANNER";

    private ScanPackageValues() {
    }
}
