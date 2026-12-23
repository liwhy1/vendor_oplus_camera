package android.view;

public class OplusBaseLayoutParams extends ViewGroup.LayoutParams {

    public int oplusFlags;

    public OplusBaseLayoutParams() {
        super(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    public OplusBaseLayoutParams(int width, int height) {
        super(width, height);
    }
}
