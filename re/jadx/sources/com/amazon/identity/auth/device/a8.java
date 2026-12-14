package com.amazon.identity.auth.device;

import android.content.Intent;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import java.util.Set;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface a8 {
    String a();

    void a(Bundle bundle, Bundle bundle2);

    void a(String str, Intent intent);

    void a(String str, Intent intent, String str2);

    void a(String str, Set<Integer> set, Intent intent, String str2);

    boolean a(String str);

    MultipleAccountManager.AccountMappingType[] a(int i2, String str);

    void b(String str, Intent intent);
}
