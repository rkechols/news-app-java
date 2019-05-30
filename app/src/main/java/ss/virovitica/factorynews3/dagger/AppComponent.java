package ss.virovitica.factorynews3.dagger;

import dagger.Component;
import dagger.android.AndroidInjectionModule;
import ss.virovitica.factorynews3.NewsApp;
import ss.virovitica.factorynews3.main.MainActivity;
import ss.virovitica.factorynews3.pager.PagerActivity;

@Component(modules = {AppModule.class, NetModule.class, AndroidInjectionModule.class})
@PerActivity
public interface AppComponent {
    void inject(NewsApp app);
    void inject(MainActivity mainActivity);
    void inject(PagerActivity pagerActivity);
}
