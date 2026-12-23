package android.os;

import android.content.Context;
import android.util.ArrayMap;
import android.view.KeyEvent;

public class OplusKeyEventManager {

    private static OplusKeyEventManager sInstance;

    private OplusKeyEventManager() {}

    public static OplusKeyEventManager getInstance() {
        if (sInstance == null) {
            sInstance = new OplusKeyEventManager();
        }
        return sInstance;
    }

    public interface OnKeyEventObserver {
        void onKeyEvent(KeyEvent event);
    }

    public boolean registerKeyEventInterceptor(Context context, String name,
            OnKeyEventObserver observer, ArrayMap args) {
        return false;
    }

    public boolean unregisterKeyEventInterceptor(Context context, String name,
            OnKeyEventObserver observer) {
        return false;
    }
}
