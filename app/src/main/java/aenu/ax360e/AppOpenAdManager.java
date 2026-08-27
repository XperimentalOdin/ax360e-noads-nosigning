package aenu.ax360e;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;

public class AppOpenAdManager {

    public interface OnLoadAdCompleteListener {
        void onLoadAdComplete();
    }
    public interface OnShowAdCompleteListener {
        void onShowAdComplete();
    }

    private static AppOpenAdManager instance;
    public static AppOpenAdManager getInstance(Context ctx) {
        if (instance == null) {
            instance = new AppOpenAdManager(ctx);
        }
        return instance;
    }

    private AppOpenAdManager(Context ctx) {}

    public void loadAd(Activity activity) {}
    
    public void loadAd(Activity activity, OnLoadAdCompleteListener listener) {
        if (listener != null) listener.onLoadAdComplete();
    }

    private boolean isAdAvailable() {
        return false;
    }

    public void showAdIfAvailable(@NonNull final Activity activity) {}

    public void showAdIfAvailable(
            @NonNull final Activity activity,
            @NonNull OnShowAdCompleteListener onShowAdCompleteListener) {
        if (onShowAdCompleteListener != null) {
            onShowAdCompleteListener.onShowAdComplete();
        }
    }
}