package com.amazon.accesspointdxcore.modules.odin.modulemanager.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class LockerContext {
    private boolean lockerBusy;

    public static class LockerContextBuilder {
        private boolean lockerBusy;

        public LockerContext build() {
            return new LockerContext(this.lockerBusy);
        }

        public LockerContextBuilder lockerBusy(boolean z2) {
            this.lockerBusy = z2;
            return this;
        }

        public String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(new StringBuilder("LockerContext.LockerContextBuilder(lockerBusy="), this.lockerBusy, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public LockerContext(boolean z2) {
        this.lockerBusy = z2;
    }

    public static LockerContextBuilder builder() {
        return new LockerContextBuilder();
    }

    public boolean isLockerBusy() {
        return this.lockerBusy;
    }

    public void reset() {
        this.lockerBusy = false;
    }

    public void setLockerBusy(boolean z2) {
        this.lockerBusy = z2;
    }
}
