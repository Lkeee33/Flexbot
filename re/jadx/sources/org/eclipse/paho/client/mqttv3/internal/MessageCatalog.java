package org.eclipse.paho.client.mqttv3.internal;

/* JADX INFO: loaded from: classes21.dex */
public abstract class MessageCatalog {
    private static MessageCatalog INSTANCE;

    public static final String getMessage(int i2) {
        if (INSTANCE == null) {
            try {
                if (ExceptionHelper.isClassAvailable("java.util.ResourceBundle")) {
                    INSTANCE = (MessageCatalog) ResourceBundleCatalog.class.newInstance();
                } else if (ExceptionHelper.isClassAvailable("org.eclipse.paho.client.mqttv3.internal.MIDPCatalog")) {
                    INSTANCE = (MessageCatalog) Class.forName("org.eclipse.paho.client.mqttv3.internal.MIDPCatalog").newInstance();
                }
            } catch (Exception unused) {
                return "";
            }
        }
        return INSTANCE.getLocalizedMessage(i2);
    }

    public abstract String getLocalizedMessage(int i2);
}
