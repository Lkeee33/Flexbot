package com.amazon.rabbit.android.accessinformation.api.oneclickexit;

import com.amazon.rabbit.android.accessinformation.api.repository.SecureAccessPreferences;
import com.amazon.rabbit.blockextension.taskhandlers.CompareAgainstSntpTimeTask;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessOneClickExitTimerStore.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\u001d\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/oneclickexit/AccessOneClickExitTimerStore;", "Lcom/amazon/rabbit/android/accessinformation/api/repository/SecureAccessPreferences;", "getRemainingTimeString", "", "keys", "", "timerExists", "", CompareAgainstSntpTimeTask.IS_EXPIRED_OUTPUT_KEY, "getElapsedTimeInSeconds", "", "(Ljava/util/Set;)Ljava/lang/Long;", "startTimerIfDoesNotExist", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessOneClickExitTimerStore extends SecureAccessPreferences {
    Long getElapsedTimeInSeconds(Set<String> keys);

    String getRemainingTimeString(Set<String> keys);

    boolean isExpired(Set<String> keys);

    boolean startTimerIfDoesNotExist(Set<String> keys);

    boolean timerExists(Set<String> keys);
}
