package ss.virovitica.factorynews3.dagger;

import dagger.Module;
import dagger.Provides;

@Module
class AppModule {
    @Provides
    MainModule provideMainModule(){
        return null; //TODO
    }
    @Provides
    PagerModule providePagerModule(){
        return null; //TODO
    }

    //appModule providea MainModule, PagerModule
        //MainModule providea MainPresenter, IMainView, MainInteractor (koji poziva api, stavlja u Realm/Model)
        //PagerModule providea PagerPresenter, IPagerView, PagerInteractor (koji dobije podatke/članke iz Realma/Modela)

   //provideamo model za svaki activity
}
