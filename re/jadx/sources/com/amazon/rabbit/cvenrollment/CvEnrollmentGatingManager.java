package com.amazon.rabbit.cvenrollment;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: CvEnrollmentGatingManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/cvenrollment/CvEnrollmentGatingManager;", "", "isCvEnrollmentEnabled", "", "upcomingShiftServiceAreaIds", "", "", "isCvEnrollmentWeblabActive", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CvEnrollmentGatingManager {

    /* JADX INFO: compiled from: CvEnrollmentGatingManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean isCvEnrollmentEnabled$default(CvEnrollmentGatingManager cvEnrollmentGatingManager, Collection collection, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isCvEnrollmentEnabled");
        }
        if ((i2 & 1) != 0) {
            collection = CollectionsKt__CollectionsKt.emptyList();
        }
        return cvEnrollmentGatingManager.isCvEnrollmentEnabled(collection);
    }

    boolean isCvEnrollmentEnabled(Collection<String> upcomingShiftServiceAreaIds);

    boolean isCvEnrollmentWeblabActive();
}
