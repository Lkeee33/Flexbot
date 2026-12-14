package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class x9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f2989a = new HashMap();

    /* JADX INFO: compiled from: DCP */
    public class a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2990a;

        public a(String str) {
            this.f2990a = str;
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onError(Bundle bundle) {
            x9.b(x9.this, this.f2990a, bundle);
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onSuccess(Bundle bundle) {
            x9.a(x9.this, this.f2990a, bundle);
        }
    }

    private synchronized LinkedList a(String str) {
        LinkedList linkedList;
        linkedList = new LinkedList();
        this.f2989a.put(str, linkedList);
        return linkedList;
    }

    public static void a(x9 x9Var, String str, Bundle bundle) {
        List<Callback> listB;
        synchronized (x9Var) {
            listB = x9Var.b(str);
            if (listB.size() > 0) {
                x9Var.a(str);
            }
        }
        Iterator<Callback> it = listB.iterator();
        while (it.hasNext()) {
            it.next().onSuccess(bundle);
        }
        listB.clear();
    }

    private synchronized List<Callback> b(String str) {
        List<Callback> listA;
        listA = (List) this.f2989a.get(str);
        if (listA == null) {
            listA = a(str);
        }
        return listA;
    }

    public static void b(x9 x9Var, String str, Bundle bundle) {
        List<Callback> listB;
        synchronized (x9Var) {
            listB = x9Var.b(str);
            if (listB.size() > 0) {
                x9Var.a(str);
            }
        }
        Iterator<Callback> it = listB.iterator();
        while (it.hasNext()) {
            it.next().onError(bundle);
        }
        listB.clear();
    }

    public final synchronized Callback a(String str, x2 x2Var) {
        List<Callback> listB = b(str);
        listB.add(x2Var);
        if (listB.size() > 1) {
            return null;
        }
        return new a(str);
    }
}
