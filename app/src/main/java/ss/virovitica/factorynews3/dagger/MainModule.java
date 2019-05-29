package ss.virovitica.factorynews3.dagger;

import dagger.Module;
import dagger.Provides;
import ss.virovitica.factorynews3.main.IMainInteractor;
import ss.virovitica.factorynews3.main.IMainModel;
import ss.virovitica.factorynews3.main.IMainPresenter;
import ss.virovitica.factorynews3.main.IMainView;

@Module
class MainModule {
    @Provides
    IMainView provideMainView(){
        return null; //TODO
    }
    @Provides
    IMainPresenter provideMainPresenter(){
        return null; //TODO
    }
    @Provides
    IMainInteractor provideMainInteractor(){
        return null; //TODO
    }
    @Provides
    IMainModel provideMainModel(){
        return null; //TODO
    }
}
