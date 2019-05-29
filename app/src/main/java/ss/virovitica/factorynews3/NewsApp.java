package ss.virovitica.factorynews3;

import android.app.Activity;
import android.app.Application;
import javax.inject.Inject;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasActivityInjector;
import ss.virovitica.factorynews3.dagger.AppComponent;
import ss.virovitica.factorynews3.dagger.AppModule;

public class NewsApp extends Application implements HasActivityInjector {
    //members
    public static AppComponent mAppComponent;
    private DispatchingAndroidInjector<Activity> mDispatchingAndroidInjector;

    @Inject
    void inject(DispatchingAndroidInjector<Activity> dispatchingAndroidInjector){
        mDispatchingAndroidInjector = dispatchingAndroidInjector;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        mAppComponent = DaggerAppComponent.builder()
                .appModule(new AppModule(this))
                .build();
        mAppComponent.inject(this);
    }

    @Override
    public AndroidInjector<Activity> activityInjector() {
        return mDispatchingAndroidInjector;
    }
}
