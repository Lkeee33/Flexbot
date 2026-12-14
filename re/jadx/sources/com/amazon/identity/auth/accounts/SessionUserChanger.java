package com.amazon.identity.auth.accounts;

import com.amazon.identity.auth.device.o7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class SessionUserChanger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AmazonAccountManager f621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f622b = new ArrayList();

    /* JADX INFO: compiled from: DCP */
    public interface OnSessionUsersChangedListener {
        void onChanged(Collection<String> collection, Collection<String> collection2);
    }

    public SessionUserChanger(AmazonAccountManager amazonAccountManager) {
        this.f621a = amazonAccountManager;
    }

    private HashSet a(HashSet hashSet, HashSet hashSet2) {
        if (hashSet.size() > 0 || hashSet2.size() > 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.f621a.j((String) it.next());
            }
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                this.f621a.i((String) it2.next());
            }
            Iterator it3 = this.f622b.iterator();
            while (it3.hasNext()) {
                ((OnSessionUsersChangedListener) it3.next()).onChanged(hashSet, hashSet2);
            }
        } else {
            o7.b("SessionUserChanger", "No New Session Users to add");
        }
        return this.f621a.d();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    public final void a(String str) {
        String strB;
        if (!this.f621a.g(str)) {
            o7.b("SessionUserChanger");
            this.f621a.d();
            return;
        }
        HashSet hashSet = new HashSet();
        if (this.f621a.f(str) && this.f621a.d().size() == 1) {
            strB = this.f621a.b();
            if (!(!this.f621a.a(strB) ? false : true ^ this.f621a.d(strB))) {
                strB = null;
            }
        } else {
            strB = null;
        }
        if (strB != null) {
            hashSet.add(strB);
        }
        HashSet hashSet2 = new HashSet();
        hashSet2.addAll(Arrays.asList(str));
        a(hashSet, hashSet2);
    }

    public final void a(HashSet hashSet) {
        this.f621a.d();
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!this.f621a.a(str) ? false : !this.f621a.d(str)) {
                hashSet2.add(str);
            }
        }
        if (hashSet2.size() == 0) {
            o7.a("SessionUserChanger", "Cannot remove all session users. Change aborted");
            return;
        }
        HashSet hashSetD = this.f621a.d();
        HashSet hashSet3 = new HashSet();
        hashSet3.addAll(hashSet2);
        hashSet3.removeAll(hashSetD);
        HashSet hashSet4 = new HashSet();
        hashSet4.addAll(hashSetD);
        hashSet4.removeAll(hashSet2);
        a(hashSet3, hashSet4);
    }
}
