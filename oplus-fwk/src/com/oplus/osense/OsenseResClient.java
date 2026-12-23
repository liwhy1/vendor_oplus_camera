package com.oplus.osense;

import com.oplus.osense.info.OsenseNotifyRequest;
import com.oplus.osense.info.OsenseSaRequest;

public class OsenseResClient {

    private static OsenseResClient sInstance;

    public static OsenseResClient get(Class clazz) {
        if (sInstance == null) {
            sInstance = new OsenseResClient();
        }
        return sInstance;
    }

    public void osenseClrSceneAction(long handle) {}

    public void osenseSetNotification(OsenseNotifyRequest request) {}

    public long osenseSetSceneAction(OsenseSaRequest request) {
        return -1L;
    }
}
