package ss.virovitica.factorynews3.pager;

import ss.virovitica.factorynews3.general.Listener;
import ss.virovitica.factorynews3.model.IArticleDatabase;

public class PagerInteractor implements IPagerInteractor {
    //members
    private IArticleDatabase mDatabase; //TODO

    //functions

    //***IPagerInteractor***///

    @Override
    public void getArticles(final Listener listener) {
        listener.onSuccess(); //TODO
    }
}
