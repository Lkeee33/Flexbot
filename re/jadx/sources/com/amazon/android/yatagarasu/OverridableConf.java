package com.amazon.android.yatagarasu;

import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: OverridableConf.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0005H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0000H&J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/android/yatagarasu/OverridableConf;", "", "setTimeouts", "", "read", "", "write", "connect", "getReadTimeout", "getWriteTimeout", "getConnectTimeout", "getParentConf", "getProperty", "", "key", "getPropertyKeySet", "", "hasParentConf", "", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OverridableConf {
    int getConnectTimeout();

    OverridableConf getParentConf();

    String getProperty(String key);

    Set<String> getPropertyKeySet();

    int getReadTimeout();

    int getWriteTimeout();

    boolean hasParentConf();

    void setTimeouts(int read, int write, int connect);
}
