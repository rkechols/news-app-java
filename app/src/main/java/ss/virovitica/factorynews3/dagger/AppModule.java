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

    @Provides
    NewsApp provideNewsApp(){
        return mNewsApp;
    }
    @Provides
    MainModule provideMainModule(){
        return new MainModule();
    }
    @Provides
    PagerModule providePagerModule(){
        return new PagerModule();
    }
}
