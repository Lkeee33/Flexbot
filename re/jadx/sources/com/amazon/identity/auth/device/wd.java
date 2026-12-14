package com.amazon.identity.auth.device;

import java.util.Map;
import org.w3c.dom.Element;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class wd extends yd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, ac> f2970a;

    public wd(Map<String, ac> map) {
        this.f2970a = map;
    }

    @Override // com.amazon.identity.auth.device.yd
    public final void a(Element element) {
        Map<String, ac> map = this.f2970a;
        if (map == null || map.size() == 0) {
            return;
        }
        xd xdVar = new xd("deviceTypeSoftwareVersionMap", new yd[0]);
        for (Map.Entry<String, ac> entry : this.f2970a.entrySet()) {
            ac value = entry.getValue();
            if (value == null || value.b() == null || value.a() == null || entry.getKey() == null) {
                o7.c("XMLDeviceTypeSoftwareVersionMap", "Skipping version for entry %s - version not present", entry.getKey());
            } else {
                xdVar.a(new xd("entry", new ud("deviceType", entry.getKey()), new ud("version", entry.getValue().b().toString()), new ud("softwareComponentId", entry.getValue().a())));
            }
        }
        xdVar.a(element);
    }
}
