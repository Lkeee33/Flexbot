package com.withpersona.sdk2.inquiry.jpmynumber;

import kotlin.Metadata;

/* JADX INFO: compiled from: JpMyNumberNfcUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/withpersona/sdk2/inquiry/jpmynumber/JpMyNumberNfcUtils;", "", "<init>", "()V", "", "ACTIVITY_CLASS_NAME", "Ljava/lang/String;", "Ljava/lang/Class;", "cachedActivityClass", "Ljava/lang/Class;", "", "checkedActivityClass", "Z", "jp-my-number_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JpMyNumberNfcUtils {
    private static final String ACTIVITY_CLASS_NAME = "com.withpersona.sdk2.inquiry.jpmynumber.impl.JpMyNumberNfcReaderActivity";
    public static final JpMyNumberNfcUtils INSTANCE = new JpMyNumberNfcUtils();
    private static volatile Class<?> cachedActivityClass;
    private static volatile boolean checkedActivityClass;

    private JpMyNumberNfcUtils() {
    }

    public static Class getJpMyNumberNfcActivityClass$jp_my_number_release() {
        Class<?> cls;
        if (!checkedActivityClass) {
            try {
                cls = Class.forName(ACTIVITY_CLASS_NAME);
            } catch (ClassNotFoundException unused) {
                cls = null;
            }
            cachedActivityClass = cls;
            checkedActivityClass = true;
        }
        return cachedActivityClass;
    }
}
