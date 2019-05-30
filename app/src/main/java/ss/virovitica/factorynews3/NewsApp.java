package ss.virovitica.factorynews3;

import android.app.Activity;
import android.app.Application;
import javax.inject.Inject;
import javax.inject.Singleton;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasActivityInjector;
import ss.virovitica.factorynews3.dagger.AppComponent;
import ss.virovitica.factorynews3.dagger.AppModule;
import ss.virovitica.factorynews3.dagger.DaggerAppComponent;
import ss.virovitica.factorynews3.dagger.NetModule;
import static ss.virovitica.factorynews3.net.ApiClient.BASE_URL;
import static ss.virovitica.factorynews3.net.ApiClient.TIMEOUT_SECONDS;

@Singleton
public class NewsApp extends Application implements HasActivityInjector {
    //members
    private static AppComponent mAppComponent;
    private DispatchingAndroidInjector<Activity> mDispatchingAndroidInjector;

    @Inject
    void inject(DispatchingAndroidInjector<Activity> dispatchingAndroidInjector){
        mDispatchingAndroidInjector = dispatchingAndroidInjector;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        mAppComponent = buildComponent();
        mAppComponent.inject(this);
    }

    private AppComponent buildComponent(){
        return DaggerAppComponent.builder()
                .appModule(new AppModule(this)) //TODO: why is this deprecated?
                .netModule(new NetModule(TIMEOUT_SECONDS, BASE_URL))
                .build();
    }

    public static AppComponent getComponent(){
        return mAppComponent;
    }

    @Override
    public AndroidInjector<Activity> activityInjector() {
        return mDispatchingAndroidInjector;
    }
}
