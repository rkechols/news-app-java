package ss.virovitica.factorynews3.dagger;

import javax.inject.Singleton;
import dagger.Component;

@Singleton
@Component(modules = {AppModule.class, NetModule.class}) //TODO: proučavaj Dagger Scopeovi
public interface AppComponent {

}
