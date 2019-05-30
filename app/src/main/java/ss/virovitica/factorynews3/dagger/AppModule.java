package ss.virovitica.factorynews3.dagger;

import javax.inject.Singleton;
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

    @Provides @Singleton
    NewsApp provideNewsApp(){
        return mNewsApp;
    }
    @Provides @Singleton
    MainModule provideMainModule(){
        return new MainModule();
    }
    @Provides @Singleton
    PagerModule providePagerModule(){
        return new PagerModule();
    }
}
