package ss.virovitica.factorynews3.dagger;

import dagger.Module;
import dagger.Provides;
import ss.virovitica.factorynews3.NewsApp;

@Module
public class AppModule {
    //members
    private final NewsApp mNewsApp;

    //constructor
    public AppModule(NewsApp app){
        mNewsApp = app;
    }

    @Provides @PerActivity
    NewsApp provideNewsApp(){
        return mNewsApp;
    }
    @Provides @PerActivity
    MainModule provideMainModule(){
        return new MainModule();
    }
    @Provides @PerActivity
    PagerModule providePagerModule(){
        return new PagerModule();
    }
}
