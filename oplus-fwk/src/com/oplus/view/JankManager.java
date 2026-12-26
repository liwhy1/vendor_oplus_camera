package com.oplus.view;

import android.content.Context;
import com.oplus.view.IJankManager.SceneInfo;
import java.util.ArrayList;

public class JankManager {
    private static final JankManager sInstance = new JankManager();

    private JankManager() {
    }

    public static JankManager getInstance() {
        return sInstance;
    }

    public void gfxSceneBegin(Context context, int scene, String tag, long time) {
    }

    public void gfxSceneEnd(Context context, int scene) {
    }

    public void latencySceneBegin(Context context, SceneInfo info) {
    }

    public void latencySceneEnd(Context context, int scene, ArrayList list) {
    }
}
